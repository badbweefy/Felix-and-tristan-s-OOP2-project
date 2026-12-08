package com.example.oop2project.controllers;

import com.example.oop2project.model.Client;
import javafx.fxml.FXML;
import javafx.scene.text.Text;

import javafx.scene.control.ListView;
import java.util.List;

public class ClientController {

    @FXML
    private ListView MovieListView;

    @FXML
    private ListView ShowtimeListView;

    @FXML
    private Text idText;

    @FXML
    private Text usernameText;

    private Client aClient;

    @FXML
    protected void initialize() {

    }

    @FXML
    protected void onBuyButton() {

    }

    @FXML
    protected void onBackButton() {

    }

    public void setClient(Client pClient) {
        this.aClient = pClient;
        idText.setText(String.valueOf(aClient.getClientId()));
        usernameText.setText(aClient.getName());
    }
}
