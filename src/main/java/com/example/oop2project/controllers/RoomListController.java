package com.example.oop2project.controllers;

import com.example.oop2project.model.ScreeningRoom;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.util.Callback;

import java.io.IOException;

public class RoomListController {

    private static final ObservableList<ScreeningRoom> ROOMS = FXCollections.observableArrayList();

    @FXML
    private ListView<ScreeningRoom> roomListView;
    @FXML
    private TextField aIDField;
    @FXML
    private TextField aRoomTextField;
    @FXML
    private TextField aRoomCapacityField;

    @FXML
    private Button addButton;
    @FXML
    private Button updateButton;
    @FXML
    private Button deleteButton;
    @FXML
    private Button clearButton;
    @FXML
    private Button backButton;

    @FXML
    public void initialize() {
        roomListView.setItems(ROOMS);

        roomListView.setCellFactory(new Callback<ListView<ScreeningRoom>, ListCell<ScreeningRoom>>() {
            @Override
            public ListCell<ScreeningRoom> call(ListView<ScreeningRoom> pListView) {
                return new RoomCell();
            }
        });

        roomListView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<ScreeningRoom>() {
            @Override
            public void changed(ObservableValue<? extends ScreeningRoom> pObservable,
                                ScreeningRoom pOldRoom, ScreeningRoom pSelectedRoom) {
                if (pSelectedRoom != null) {
                    populateFields(pSelectedRoom);
                }
            }
        });
    }

    private static class RoomCell extends ListCell<ScreeningRoom> {
        @Override
        protected void updateItem(ScreeningRoom pRoom, boolean pEmpty) {
            super.updateItem(pRoom, pEmpty);
            if (pEmpty || pRoom == null) {
                setText(null);
            } else {
                setText("Room #" + pRoom.getRoomID() + " — " + pRoom.getRoomName()
                        + " (Capacity: " + pRoom.getCapacity() + ")");
            }
        }
    }

    @FXML
    private void addRoom() {
        try {
            int roomID = validInt(aIDField.getText(), "RoomID");
            int capacity = validInt(aRoomCapacityField.getText(), "Room Capacity");
            String name = validString(String.valueOf(aRoomTextField), "Room name");

            if (validID(roomID, null)) {
                showAlert(Alert.AlertType.WARNING, "Duplicate Room ID", "Please select a room to update.");
                return;
            }

            ScreeningRoom newRoom = new ScreeningRoom(roomID, capacity, name);
            ROOMS.add(newRoom);
            roomListView.getSelectionModel().select(newRoom);
            clearFields();
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Please select a room to update.");
        }
    }

    @FXML
    private void updateRoom() {
        ScreeningRoom selectedRoom = roomListView.getSelectionModel().getSelectedItem();
        if (selectedRoom == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a room to update.");
            return;
        }

        try {
            int roomId = validInt(aIDField.getText(), "Room ID");
            int capacity = validInt(aRoomCapacityField.getText(), "Capacity");
            String name = validString(aRoomTextField.getText(), "Room Name");

            if (validID(roomId, selectedRoom)) {
                showAlert(Alert.AlertType.WARNING, "Duplicate Room ID",
                        "Another screening room already uses ID " + roomId + ".");
                return;
            }

            selectedRoom.setRoomID(roomId);
            selectedRoom.setCapacity(capacity);
            selectedRoom.setRoomName(name);
            roomListView.refresh();
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", e.getMessage());
        }
    }

    @FXML
    void deleteRoom() {
        ScreeningRoom selectedRoom = roomListView.getSelectionModel().getSelectedItem();
        if (selectedRoom == null) {
            showAlert(Alert.AlertType.WARNING, "No selection", "Please select a room to update.");
        }

        ROOMS.remove(selectedRoom);
        clearFields();
    }

    @FXML
    private void handleClear() {
        roomListView.getSelectionModel().clearSelection();
        clearFields();
    }

    @FXML
    private void handleBack(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Navigation Error", "Please select a room to update.");
        }
    }

    public static ObservableList<ScreeningRoom> getRooms() {
        return ROOMS;
    }

    private void clearFields() {
        this.aIDField.clear();
        this.aRoomTextField.clear();
        this.aRoomCapacityField.clear();
    }

    private boolean validID(int roomId, ScreeningRoom roomBeingEdited) {
        for (ScreeningRoom room : ROOMS) {
            if (room != roomBeingEdited && room.getRoomID() == roomId) {
                return true;
            }
        }
        return false;
    }


    private void populateFields(ScreeningRoom room) {
        this.aIDField.setText(String.valueOf(room.getRoomID()));
        this.aRoomTextField.setText(room.getRoomName());
        this.aRoomCapacityField.setText(String.valueOf(room.getCapacity()));
    }

    private int validInt(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " cannot be empty.");
        }
        try {
            int newValue = Integer.parseInt(value.trim());
            if (newValue <= 0) {
                throw new IllegalArgumentException(name + " must be greater than 0.");
            }
            return newValue;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + " must be a valid whole number.");
        }
    }

    private String validString(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + "cannot be empty");
        }
        return value.trim();
    }

    private void showAlert(Alert.AlertType type, String title, String s) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

}







