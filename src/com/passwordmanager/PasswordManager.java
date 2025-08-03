package com.passwordmanager;

import java.util.ArrayList;
import java.util.List;
import javax.swing.tree.AbstractLayoutCache.NodeDimensions;

public class PasswordManager {
    private Node head;
    private Node tail;

    public Node add(Credential credential) {
        Node newnNode = new Node(credential);
        if (head == null) {
            head = newnNode;
            tail = newnNode;
        } else {
            tail.next = newnNode;
            newnNode.prev = tail;
            tail = newnNode;
        }
        return newnNode;
    }

    public void delete(Node notetodelete) {
        if (notetodelete == null)
            return;
        if (notetodelete.prev != null) {
            notetodelete.prev.next = notetodelete.next;
        } else {
            head = notetodelete.next;
        }
        if (notetodelete.next != null) {
            notetodelete.next.prev = notetodelete.prev;
        } else {
            tail = notetodelete.prev;
        }
    }

    public Node find(String website) {
        Node curr = head;
        while (curr != null) {
            if (curr.data.website().equalsIgnoreCase(website)) {
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }

    public void displayall() {
        Node curr = head;
        System.out.println("Credentials");
        while (curr != null) {
            System.out.println("Website: " + curr.data.website() + ", Username: " + curr.data.username());
            curr = curr.next;
        }
        System.out.println("----------------------");

    }

    public List<Credential> getAllCredentialsAsList() {
        List<Credential> list = new ArrayList<>();
        Node current = head;
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }
        return list;
    }

}