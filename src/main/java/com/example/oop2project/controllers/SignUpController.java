package com.example.oop2project.controllers;

import com.example.oop2project.HelloApplication;
import com.example.oop2project.model.Client;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class SignUpController {

    @FXML
    private TextField aEmailTextField;

    @FXML
    private TextField aPasswordTextField;

    Path filePath = Path.of("src/main/java/com/example/oop2project/account-credentials");


    @FXML
    protected void onCreateAccountButton(ActionEvent event) throws IOException {
        try {
            Files.writeString(filePath, getEmail() + " " + getPassword() + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        new Client(getEmail(), getId(), getEmail(), getPassword());

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle("log in");
        stage.setScene(scene);
        stage.show();
    }



    private String getEmail() {
        String email = aEmailTextField.getText();
        if (email.isEmpty()) {
            throw new IllegalArgumentException("email cannot be empty");
        } else if (email.contains(" ")) {
            throw new IllegalArgumentException("email can not contain a space");
        } else if (doesAccountExist(email)) {
            throw new IllegalArgumentException("email exists, this is to be changed later for legal reasons");
        }
        else {
            return email;
        }
    }

    private String getPassword() {
        String password = aPasswordTextField.getText();
        if (password.isEmpty()) {
            throw new IllegalArgumentException("email cannot be empty");
        } else if (password.contains(" ")) {
            throw new IllegalArgumentException("email can not contain a space");
        }
        else {
            return password;
        }
    }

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

    private int getId() {
        int count = 0;
        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                count++;
            }
        }
        catch (IOException e) {
            // change later
            throw new IllegalArgumentException("file does not exist");
        }
        return count;
    }
}
