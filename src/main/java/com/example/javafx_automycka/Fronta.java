package com.example.javafx_automycka;

public class Fronta {
    private static final int KAPACITA = 5;
    private Node head;
    private Node tail;
    private int size;

    public Fronta() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public boolean jePrazdna() {
        return size == 0;
    }

    public boolean jePlna() {
        return size >= KAPACITA;
    }

    public void vloz(Automobil automobil) {
        if (jePlna()) {
            throw new FullFrontaException("Fronta je plná (max. " + KAPACITA + " aut).");
        }
        Node novyUzel = new Node(automobil);
        if (jePrazdna()) {
            head = novyUzel;
            tail = novyUzel;
        } else {
            tail.setNext(novyUzel);
            tail = novyUzel;
        }
        size++;
    }

    public Automobil odeber() {
        if (jePrazdna()) {
            throw new FullFrontaException("Fronta je prázdná.");
        }
        Automobil auto = head.getData();
        head = head.getNext();
        size--;
        if (jePrazdna()) {
            tail = null;
        }
        return auto;
    }

    public Automobil prvni() {
        if (jePrazdna()) {
            throw new FullFrontaException("Fronta je prázdná.");
        }
        return head.getData();
    }

    public int velikost() {
        return size;
    }

    public void vymaz() {
        head = null;
        tail = null;
        size = 0;
    }
}