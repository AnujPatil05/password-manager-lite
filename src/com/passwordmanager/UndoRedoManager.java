
package com.passwordmanager;
import java.util.Stack;

public class UndoRedoManager {
    // For simplicity, we'll store the affected node and its state (added/deleted)
    private record Action(Node node, String type) {
    }

    private final Stack<Action> undoStack = new Stack<>();
    private final Stack<Action> redoStack = new Stack<>();
    private final PasswordManager passwordManager;

    public UndoRedoManager(PasswordManager pm) {
        this.passwordManager = pm;
    }

    // Call this after adding a node
    public void actionAdd(Node addedNode) {
        undoStack.push(new Action(addedNode, "ADD"));
        redoStack.clear(); // A new action clears the redo history
    }

    // Call this after deleting a node
    public void actionDelete(Node deletedNode) {
        undoStack.push(new Action(deletedNode, "DELETE"));
        redoStack.clear();
    }

    // Perform undo
    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        Action lastAction = undoStack.pop();
        if (lastAction.type().equals("ADD")) {
            // To undo an "ADD", we "DELETE"
            passwordManager.delete(lastAction.node());
            System.out.println("Undo: Deleted the last added credential.");
        } else { // It's a "DELETE"
            // To undo a "DELETE", we "ADD" it back.
            // Note: This simplified version adds it to the end. A full implementation would
            // restore its original position.
            passwordManager.add(lastAction.node().data);
            System.out.println("Undo: Restored the last deleted credential.");
        }
        redoStack.push(lastAction);
    }

    // Perform redo
    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }
        Action undoneAction = redoStack.pop();
        if (undoneAction.type().equals("ADD")) {
            // To redo an "ADD", we "ADD" it back
            passwordManager.add(undoneAction.node().data);
            System.out.println("Redo: Re-added the credential.");
        } else { // It's a "DELETE"
            // To redo a "DELETE", we "DELETE" it again
            passwordManager.delete(undoneAction.node());
            System.out.println("Redo: Re-deleted the credential.");
        }
        undoStack.push(undoneAction);
    }
}