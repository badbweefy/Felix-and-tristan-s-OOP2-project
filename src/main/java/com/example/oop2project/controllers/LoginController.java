package com.example.oop2project.controllers;

import com.example.oop2project.HelloApplication;
import com.example.oop2project.model.Client;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class LoginController {

    Path filePath = Path.of("src/main/java/com/example/oop2project/account-credentials");

    @FXML
    private TextField emailTextField;

    @FXML
    private TextField passwordTextField;

    private Client aClient;
    private int finalID;

    private HashMap<Integer, Client> clientMap = new HashMap<>();

    @FXML
    protected void initialize() {
        int count = 0;

        // MAKE SURE THERE IS AN EMPTY LINE AT THE BOTTOM OF THE TEXT FILE
        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                count++;
                String[] credential = line.split(" ", 2);
                clientMap.put(count, new Client(credential[0], count, credential[0], credential[1]));
            }
        } catch (IOException e) {
            // change later
            throw new IllegalArgumentException("file does not exist");
        }
        finalID = count;
    }

    @FXML
    protected void onSignUpButton(ActionEvent event) throws IOException {
        openSignUpView(event, clientMap);
    }

    @FXML
    protected void onContinueButton(ActionEvent event) throws IOException {
        if (managerLogin()) {
            openManagerView(event);
        } else {

            setaClient();
            if (doesAccountExist(aClient) && isPasswordCorrect(aClient)) {
                openClientView(event, getClient());
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Warning!");
                alert.setHeaderText("Invalid Login credentials");
                alert.setContentText("Invalid Username or password");
                alert.showAndWait();
            }
        }
    }

    private boolean doesAccountExist(Client pClient) {
        Client exists = null;
        for (int i = 1; i <= finalID; i++) {
            if (pClient == clientMap.get(i)) {
                exists = clientMap.get(i);
            }
        }

        if (exists == null) {
            return false;
        } else {
            return true;
        }
    }

    private boolean isPasswordCorrect(Client pClient) {
        return pClient.getPassword().equals(passwordTextField.getText());
    }

    // idk what to name it since setClient is already a method for the client controller
    private void setaClient() {
        for (int i = 1; i <= finalID; i++) {
            if (clientMap.get(i).getName().equals(emailTextField.getText())) {
                aClient = clientMap.get(i);
            }
        }
    }


    private Client getClient() {
        return this.aClient;
    }

    private boolean managerLogin() {
        // can be changed to anything its just manager is easier to remember
        return emailTextField.getText().equals("manager") && passwordTextField.getText().equals("manager");
    }

    private void openClientView(ActionEvent event, Client pClient) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("client-movies-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        ClientController newClientViewController = fxmlLoader.getController();
        newClientViewController.setClient(pClient);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Client view");
        stage.setScene(scene);
        stage.show();
    }

    private void openSignUpView(ActionEvent event, HashMap pHashMap) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Sign-Up-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        SignUpController newSignUpController = fxmlLoader.getController();
        newSignUpController.getMap(pHashMap);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("sign up");
        stage.setScene(scene);
        stage.show();
    }

    private void openManagerView(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("manager-rooms-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Client view");
        stage.setScene(scene);
        stage.show();
    }
}
