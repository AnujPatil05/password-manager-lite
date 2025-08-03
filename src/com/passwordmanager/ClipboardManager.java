package com.passwordmanager;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.util.Timer;
import java.util.TimerTask;

public class ClipboardManager {

    public static void copyToClipboard(String text, int expirySeconds) {
        StringSelection stringSelection = new StringSelection(text);
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(stringSelection, null);

        System.out.println("Password copied to clipboard. It will be cleared in " + expirySeconds + " seconds.");

        new Timer(true).schedule(new TimerTask() {
            @Override
            public void run() {
                if (clipboard.isDataFlavorAvailable(java.awt.datatransfer.DataFlavor.stringFlavor)) {
                    try {
                        String currentClipboard = (String) clipboard
                                .getData(java.awt.datatransfer.DataFlavor.stringFlavor);
                        if (currentClipboard.equals(text)) {
                            clipboard.setContents(new StringSelection(""), null);
                            System.out.println("\nClipboard has been cleared for security.");
                        }
                    } catch (Exception e) {
                    }
                }
            }
        }, expirySeconds * 1000L);
    }
}