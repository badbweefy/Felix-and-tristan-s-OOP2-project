package com.example.oop2project.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class SignUpController {

    @FXML
    private TextField aEmailTextField;

    @FXML
    private TextField aPasswordTextField;

    @FXML
    protected void onCreateAccountButton() {
        // com/example/oop2project/account-credentials
        Path filePath = Path.of("src/main/java/com/example/oop2project/account-credentials");
        try {
            Files.writeString(filePath, getEmail() + " " + getPassword() + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private String getEmail() {
        String email = aEmailTextField.getText();
        if (email.isEmpty()) {
            throw new IllegalArgumentException("email cannot be empty");
        } else if (email.contains(" ")) {
            throw new IllegalArgumentException("email can not contain a space");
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

    private void doesAccountExist(String email) {

    }
}
