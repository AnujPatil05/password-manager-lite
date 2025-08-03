package com.passwordmanager;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final Gson gson = new Gson();

    /**
     * Saves the list of credentials to an encrypted file.
     *
     * @param credentials The list of credentials to save.
     * @param filePath    The path to the file where data will be stored.
     * @param key         The secret key for encryption.
     */
    // Inside FileManager.java
    public static void saveToFile(List<Credential> credentials, String filePath, SecretKey key) {
        System.out.println("DEBUG: Entered saveToFile method.");
        try {
            String jsonCredentials = gson.toJson(credentials);
            System.out.println("DEBUG: Step 1/3 - Converted to JSON successfully.");

            String encryptedData = EncryptionService.encrypt(jsonCredentials, key);
            System.out.println("DEBUG: Step 2/3 - Encrypted data successfully.");

            Files.writeString(Paths.get(filePath), encryptedData);
            System.out.println("DEBUG: Step 3/3 - Wrote to file successfully.");
        } catch (Exception e) {
            System.err.println("CRITICAL ERROR in saveToFile: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Loads the list of credentials from an encrypted file.
     *
     * @param filePath The path to the file from which to load data.
     * @param key      The secret key for decryption.
     * @return A list of credentials. Returns an empty list if the file doesn't
     *         exist or on error.
     */
    public static List<Credential> loadFromFile(String filePath, SecretKey key) {
        // If the file doesn't exist (e.g., first time running), return an empty list
        if (!Files.exists(Paths.get(filePath))) {
            return new ArrayList<>();
        }

        try {
            // 1. Read the encrypted string from the file
            String encryptedData = Files.readString(Paths.get(filePath));
            if (encryptedData.isEmpty()) {
                return new ArrayList<>();
            }

            // 2. Decrypt the data to get the JSON string
            String jsonCredentials = EncryptionService.decrypt(encryptedData, key);

            // 3. Define the type for deserialization (a List of Credentials)
            Type credentialListType = new TypeToken<ArrayList<Credential>>() {
            }.getType();

            // 4. Convert the JSON string back to a List of Credential objects
            return gson.fromJson(jsonCredentials, credentialListType);

        } catch (Exception e) {
            // This often happens if the master password is wrong
            System.err
                    .println("Error: Could not load data from file. Is the master password correct? " + e.getMessage());
            return new ArrayList<>(); // Return empty list on failure
        }
    }

}