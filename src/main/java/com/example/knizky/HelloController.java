package com.example.knizky;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField vyhledavanyText;

    @FXML
    private Button najit;

    @FXML
    private ListView <Kniha> seznamKnih;
    private ObservableList<Kniha> knihy = FXCollections.observableArrayList();

    @FXML
    private Label hledanyTitul;
    @FXML
    private Label hledanyAutor;
    @FXML
    private Label hledanyRok;

    @FXML
    private Label pridatTitul;
    @FXML
    private Label pridatAutor;
    @FXML
    private Label pridatRok;

    @FXML
    private Label upravitTitul;
    @FXML
    private Label upravitAutor;
    @FXML
    private Label upravitRok;

    @FXML
    private Button pridatKnihu;

    @FXML
    private Button ulozitZmeny;

    @FXML
    private Button smazat;

    @FXML
    public void initialize() {
        seznamKnih.setItems(knihy);
        knihy.add(new Kniha("1984", "George Orwell", 1949));
        knihy.add(new Kniha("Maly princ", "Antoine de Saint-Exupery", 1943));
    }

    @FXML
    public void pridatKnihu() {
        String titul = pridatTitul.getText();
        String autor = pridatAutor.getText();
        String rok = pridatRok.getText();
        int upravenyRok = Integer.parseInt(pridatRok.getText());

        if(titul.isEmpty() || autor.isEmpty() || rok.isEmpty()) {
            System.out.println("Něco ti chybí joudo");
            return;
        }else{
            knihy.add(new Kniha(titul, autor, upravenyRok));
        }
    }

}
