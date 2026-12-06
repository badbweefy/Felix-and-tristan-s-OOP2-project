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
            Files.writeString(filePath, aEmailTextField.getText() + " " + aPasswordTextField.getText() + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private String getEmail() {
        String email = aEmailTextField.getText();
        if (email.isEmpty()) {
            throw new IllegalArgumentException("email cannot be empty");
        } else
            email.trim();
        return email;
    }

    private void doesAccountExist(String email) {

    }
}
