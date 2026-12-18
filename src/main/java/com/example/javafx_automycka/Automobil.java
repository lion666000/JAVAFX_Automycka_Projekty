package com.example.javafx_automycka;

public class Automobil {
    private String SPZ;
    private String nazevMycihoProgramu;
    private boolean voskovani;
    private int cena;

    public Automobil(String SPZ, String nazevMycihoProgramu, boolean voskovani, int cena) {
        this.SPZ = SPZ;
        this.nazevMycihoProgramu = nazevMycihoProgramu;
        this.voskovani = voskovani;
        this.cena = cena;
    }

    public String getSPZ() {
        return SPZ;
    }

    public void setSPZ(String SPZ) {
        this.SPZ = SPZ;
    }

    public String getNazevMycihoProgramu() {
        return nazevMycihoProgramu;
    }

    public void setNazevMycihoProgramu(String nazevMycihoProgramu) {
        this.nazevMycihoProgramu = nazevMycihoProgramu;
    }

    public boolean isVoskovani() {
        return voskovani;
    }

    public void setVoskovani(boolean voskovani) {
        this.voskovani = voskovani;
    }

    public int getCena() {
        return cena;
    }

    public void setCena(int cena) {
        this.cena = cena;
    }

    @Override
    public String toString() {
        String voskText = voskovani ? "Ano" : "Ne";
        return SPZ + " [Program: " + nazevMycihoProgramu
                + ", Voskování: " + voskText
                + ", Celková cena: " + cena + " Kč]";
    }
}