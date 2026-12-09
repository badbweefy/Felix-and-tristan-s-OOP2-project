package com.example.oop2project.controllers;

import com.example.oop2project.HelloApplication;
import com.example.oop2project.model.Client;
import com.example.oop2project.model.ImportHelper;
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

/**
 *controls the logging in view, can let users choose if they want to sign in as a customer or manager
 * and customers can sign up new accounts
 *
 * @author felix malboeuf
 */
public class LoginController {
    /**
     * the path file to the textfile holding the credentials
     */
    Path filePath = Path.of("src/main/java/com/example/oop2project/account-credentials");

    /**
     * text field to enter the email/username, also used for managers logging in
     */
    @FXML
    private TextField emailTextField;

    /**
     * text field for inputting the passwords
     */
    @FXML
    private TextField passwordTextField;

    /**
     * keeps the client trying to log in's information
     */
    private Client aClient;

    /**
     * keeps the final ID in the client map
     * used to stop the for loops
     */
    private int finalID;

    /**
     * stores all the clients that are in the textfile, the key being their ID
     * ID is basically their location in the text file, like which line they are placed on
     */
    private HashMap<Integer, Client> clientMap = new HashMap<>();


    /**
     * initializes the login and importing movies and filling the HashMap with the clietnts credentials
     * that is from the textfile
     */
    @FXML
    protected void initialize() {
        ImportHelper.importMovies();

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

    /**
     * opens the signup view when its button is pressed
     *
     * @param event the button click
     * @throws IOException if the signup view cannot be loaded
     */
    @FXML
    protected void onSignUpButton(ActionEvent event) throws IOException {
        openSignUpView(event, clientMap);
    }

    /**
     * checks the credentials and signs in with the client username and password if its a client
     * logs in if it is the managers credentials
     *
     * @param event of the button click
     * @throws IOException if the manager view or client view cannot be loaded
     */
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

    /**
     * checks if the account that is trying to be logged into exists
     *
     * @param pClient compares the account that is currently trying to be signed into and compares it to the Map of credentials
     * @return true if account exists, otherwise return false
     */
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

    /**
     * checks if the password entered is correct and matches the password of the account
     *
     * @param pClient account that is trying to be logged into and compares the password of that accounts password to what is typed in the textfield
     * @return true if passwords match, otherwise return false
     */
    private boolean isPasswordCorrect(Client pClient) {
        return pClient.getPassword().equals(passwordTextField.getText());
    }

    // idk what to name it since setClient is already a method for the client controller

    /**
     * finds the clients email that matches with the email entered and
     * assigns it to aClient
     */
    private void setaClient() {
        for (int i = 1; i <= finalID; i++) {
            if (clientMap.get(i).getName().equals(emailTextField.getText())) {
                aClient = clientMap.get(i);
            }
        }
    }

    /**
     * returns aClient
     * @return aClient
     */
    private Client getClient() {
        return this.aClient;
    }

    /**
     * returns whether the entered username and password are the managers username and password
     * @return true if login entered is the same as the managers login credentials
     */
    private boolean managerLogin() {
        // can be changed to anything its just manager is easier to remember
        return emailTextField.getText().equals("manager") && passwordTextField.getText().equals("manager");
    }

    /**
     * opens the clients view that shows the movies and enters it with the clients credentials
     *
     * @param event of the button click event
     * @param pClient the client logging in
     * @throws IOException if the vlient view cannot be loaded
     */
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

    /**
     * opens the sign-up view and passes the client map to the SignUpController
     * @param event the button click event
     * @param pHashMap the map containing the clients credentials
     * @throws IOException if the sign-up view cannot be loaded
     */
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

    /**
     * opens manager view
     * @param event the button click event
     * @throws IOException if the manager view cannnot be loaded
     */
    private void openManagerView(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("manager-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        ManagerController newManagerController = fxmlLoader.getController();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("Client view");
        stage.setScene(scene);
        stage.show();
    }
}
