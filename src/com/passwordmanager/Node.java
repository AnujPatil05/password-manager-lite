package com.passwordmanager;
public class Node {
    Credential data;
    Node prev, next;

    public Node(Credential data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}