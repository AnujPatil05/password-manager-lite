package com.passwordmanager;

import java.io.File;
import java.util.List;
import java.util.Scanner;
import javax.crypto.SecretKey;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        final String FILE_PATH = "credentials.dat";
        System.out.print("Enter your master password: ");
        String masterPassword = scanner.nextLine();

        // Generate the secret key from the master password
        SecretKey secretKey = EncryptionService.getKeyFromPassword(masterPassword);

        PasswordManager pm = new PasswordManager();
        UndoRedoManager undoRedoManager = new UndoRedoManager(pm);

        // --- Main Application Loop ---
        while (true) {
            System.out
                    .println("\n(1) Add Credential (2) Find & Copy (3) Delete (4) List All (5) Undo (6) Redo (7) Exit");
            System.out.print("> ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": // Add Credential
                    System.out.print("Enter website: ");
                    String website = scanner.nextLine();
                    System.out.print("Enter username: ");
                    String username = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();

                    String encryptedPass = EncryptionService.encrypt(password, secretKey);
                    Credential cred = new Credential(website, username, encryptedPass);
                    Node addedNode = pm.add(cred);
                    undoRedoManager.actionAdd(addedNode);
                    System.out.println("Credential added successfully!");
                    break;

                case "2": // Find and Copy Password
                    System.out.print("Enter website to find: ");
                    website = scanner.nextLine();
                    Node foundNode = pm.find(website);
                    if (foundNode != null) {
                        String decryptedPass = EncryptionService.decrypt(foundNode.data.encryptedpassword(), secretKey);
                        ClipboardManager.copyToClipboard(decryptedPass, 15); // Expires in 15 seconds
                    } else {
                        System.out.println("Credential not found.");
                    }
                    break;

                case "3": // Delete
                    System.out.print("Enter website to delete: ");
                    website = scanner.nextLine();
                    Node nodeToDelete = pm.find(website);
                    if (nodeToDelete != null) {
                        pm.delete(nodeToDelete);
                        undoRedoManager.actionDelete(nodeToDelete); // Store the action for undo
                        System.out.println("Credential for '" + website + "' deleted.");
                    } else {
                        System.out.println("Credential not found.");
                    }
                    break;

                case "4": // List all
                    pm.displayall();
                    ;
                    break;

                case "5": // Undo
                    undoRedoManager.undo();
                    break;

                case "6": // Redo
                    undoRedoManager.redo();
                    break;

                case "7": // Exit
                    System.out.println("DEBUG: Preparing to save...");
                    List<Credential> credentialsToSave = pm.getAllCredentialsAsList();
                    System.out.println("Saving to: " + new File(FILE_PATH).getAbsolutePath());
                    FileManager.saveToFile(credentialsToSave, FILE_PATH, secretKey);
                    System.out.println("DEBUG: Save method finished.");
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
            }
        }
    }
}