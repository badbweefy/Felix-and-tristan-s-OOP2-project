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
import java.nio.file.StandardOpenOption;
import java.util.HashMap;

/**
 *controls the sign-up screen
 * allows new clients to create an account and saves their credentials to the text file
 *
 * @author felix malboeuf
 */
public class SignUpController {

    /**
     * text field used to enter the clients email
     */
    @FXML
    private TextField aEmailTextField;

    /**
     * text field used to enter the clients password
     */
    @FXML
    private TextField aPasswordTextField;

    /**
     * store registered clients using the id as keys
     */
    private HashMap<Integer, Client> clientMap = new HashMap<>();

    /**
     * path to the file that has the text file with the credentials
     */
    Path filePath = Path.of("src/main/java/com/example/oop2project/account-credentials");

    /**
     * creates a new account by saving the entered credentials to the account file
     * and returning to the login screen
     *
     * @param event  the button click event
     * @throws IOException if the login view cannot be loaded
     */
    @FXML
    protected void onCreateAccountButton(ActionEvent event) throws IOException {
        // MAKE SURE THERE IS AN EMPTY LINE AT THE BOTTOM OF THE TEXT FILE
        try {
            Files.writeString(filePath, getEmail() + " " + getPassword() + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("log in");
        stage.setScene(scene);
        stage.show();
    }


    /**
     * gets and validates the email entered by the client
     * checks that the email is not empty and has no spaces since that would ruin the way credentials are kept
     * checks for the email format and if the email exists or not
     * @return the email
     */
    private String getEmail() {
        String email = aEmailTextField.getText();
        if (email.isEmpty() || email.contains(" ") || email.equals("manager")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning!");
            alert.setHeaderText("Invalid Email");
            alert.setContentText("Email cannot be empty or contain spaces");
            alert.showAndWait();
            throw new IllegalArgumentException("Email is empty");
        } else if (!email.contains("@") || !email.contains(".")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning!");
            alert.setHeaderText("Invalid Email");
            alert.setContentText("Email should contain a @ symbol and a .");
            alert.showAndWait();
            throw new IllegalArgumentException("email exists, this is to be changed later for legal reasons");
        }else if (doesAccountExist(email)) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning!");
            alert.setHeaderText("Invalid Email");
            alert.setContentText("Email cannot be empty or contain spaces");
            alert.showAndWait();
            throw new IllegalArgumentException("email exists, this is to be changed later for legal reasons");
        }
        else {
            return email;
        }
    }

    /**
     * gets and validates the password entered by the client
     * checks that the password is not empty and contains no spaces
     *
     * @return the validated password
     */
    private String getPassword() {
        String password = aPasswordTextField.getText();
        if (password.isEmpty() || password.contains(" ")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning!");
            alert.setHeaderText("Invalid Password");
            alert.setContentText("Password cannot be empty or contain spaces");
            alert.showAndWait();
            throw new IllegalArgumentException("Password cannot be empty or contain spaces");
        } else {
            return password;
        }
    }

    /**
     * checks if the email already exists
     *
     * @param email the email that is being checked
     * @return true if the account exists, false otherwise
     */
    private boolean doesAccountExist(String email) {
        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] credential = line.split(" ", 2);
                if (email.equals(credential[0])) {
                    return true;
                }
            }
        }
        catch (IOException e) {
            // change later
            throw new IllegalArgumentException("file does not exist");
        }

        return false;
    }

    /**
     * recieves and stores the client map from the login controller
     *
     * @param pHashMap the map containing registered clients
     */
    public void getMap(HashMap pHashMap) {
        this.clientMap = pHashMap;
    }
}
