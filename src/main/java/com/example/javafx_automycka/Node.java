package com.example.javafx_automycka;

public class Node {
    Node next;
    Automobil data;

    public Node(Automobil data) {
        this.data = data;
        this.next = null;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public Automobil getData() {
        return data;
    }

    public void setData(Automobil data) {
        this.data = data;
    }
}