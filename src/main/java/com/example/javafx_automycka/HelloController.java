package com.example.javafx_automycka;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    private static final int CENA_VOSKOVANI = 50;

    @FXML
    private TextField spzTextField;
    @FXML
    private ChoiceBox<String> programChoiceBox;
    @FXML
    private CheckBox voskovaniCheckBox;
    @FXML
    private Label alertLabel;
    @FXML
    private Label posledniLabel;
    @FXML
    private Label nasledujiciLabel;
    @FXML
    private Label cekajiciLabel;
    @FXML
    private Label pocetUmytychLabel;
    @FXML
    private Label trzbaLabel;
    @FXML
    private Label celkovaCenaLabel;

    private final Fronta fronta = new Fronta();
    private Automobil posledniUmiteAuto = null;
    private int pocetUmytych = 0;
    private int trzba = 0;

    @FXML
    public void initialize() {
        programChoiceBox.getItems().addAll(
                "Základní (100 Kč)",
                "Standard (200 Kč)",
                "Premium (300 Kč)"
        );
        programChoiceBox.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> aktualizujCenuZadavanehoAuta());
        voskovaniCheckBox.selectedProperty()
                .addListener((obs, oldVal, newVal) -> aktualizujCenuZadavanehoAuta());

        aktualizujCenuZadavanehoAuta();
        aktualizujPrehled();
    }

    private int ziskejCenuProgramu(String program) {
        if (program == null) {
            return 0;
        }
        if (program.startsWith("Základní")) {
            return 100;
        }
        if (program.startsWith("Standard")) {
            return 200;
        }
        if (program.startsWith("Premium")) {
            return 300;
        }
        return 0;
    }

    private void aktualizujCenuZadavanehoAuta() {
        int cena = ziskejCenuProgramu(programChoiceBox.getValue());
        if (voskovaniCheckBox.isSelected()) {
            cena += CENA_VOSKOVANI;
        }
        celkovaCenaLabel.setText("Celková cena mytí: " + cena + " Kč");
    }

    @FXML
    protected void zaraditAuto() {
        String spz = spzTextField.getText() == null ? "" : spzTextField.getText().trim();
        String program = programChoiceBox.getValue();

        if (spz.isEmpty()) {
            alertLabel.setText("Chyba: Zadejte SPZ automobilu.");
            return;
        }
        if (program == null) {
            alertLabel.setText("Chyba: Vyberte mycí program.");
            return;
        }
        if (fronta.jePlna()) {
            alertLabel.setText("Chyba: Fronta je plná (max. 5 aut).");
            return;
        }

        boolean voskovani = voskovaniCheckBox.isSelected();
        int cena = ziskejCenuProgramu(program) + (voskovani ? CENA_VOSKOVANI : 0);

        Automobil auto = new Automobil(spz, program, voskovani, cena);
        fronta.vloz(auto);

        spzTextField.clear();
        voskovaniCheckBox.setSelected(false);
        programChoiceBox.getSelectionModel().clearSelection();

        aktualizujPrehled();
        alertLabel.setText("Auto zařazeno do fronty: " + auto.getSPZ());
    }

    @FXML
    protected void umytAuto() {
        if (fronta.jePrazdna()) {
            alertLabel.setText("Chyba: Fronta je prázdná, není co umýt.");
            return;
        }

        Automobil umyteAuto = fronta.odeber();
        posledniUmiteAuto = umyteAuto;
        pocetUmytych++;
        trzba += umyteAuto.getCena();

        aktualizujPrehled();
        alertLabel.setText("Umyto auto: " + umyteAuto.getSPZ() + " (" + umyteAuto.getCena() + " Kč)");
    }

    @FXML
    protected void vyprazdnitFrontu() {
        fronta.vymaz();
        aktualizujPrehled();
        alertLabel.setText("Fronta byla vyprázdněna (statistiky zachovány).");
    }

    @FXML
    protected void resetAplikace() {
        fronta.vymaz();
        posledniUmiteAuto = null;
        pocetUmytych = 0;
        trzba = 0;
        spzTextField.clear();
        voskovaniCheckBox.setSelected(false);
        programChoiceBox.getSelectionModel().clearSelection();

        aktualizujPrehled();
        alertLabel.setText("Aplikace byla resetována.");
    }

    @FXML
    protected void zobrazitInformace() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Informace o aplikaci");
        alert.setHeaderText("Simulátor automyčky");
        alert.setContentText("FIFO fronta přes Node s limitem 5 automobilů (bez VIP).");
        alert.showAndWait();
    }


    @FXML
    protected void ukoncitAplikaci() {
        Platform.exit();
    }

    private void aktualizujPrehled() {
        cekajiciLabel.setText("Počet čekajících: " + fronta.velikost());
        pocetUmytychLabel.setText("Počet umytých: " + pocetUmytych);
        trzbaLabel.setText("Tržba: " + trzba + " Kč");

        if (posledniUmiteAuto != null) {
            posledniLabel.setText("Posledně umyté auto: " + posledniUmiteAuto);
        } else {
            posledniLabel.setText("Posledně umyté auto: -");
        }

        if (!fronta.jePrazdna()) {
            nasledujiciLabel.setText("Následující auto: " + fronta.prvni());
        } else {
            nasledujiciLabel.setText("Následující auto: -");
        }
    }
}