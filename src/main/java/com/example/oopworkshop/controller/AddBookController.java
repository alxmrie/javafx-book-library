package com.example.oopworkshop.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import com.example.oopworkshop.model.Book;
import com.example.oopworkshop.repository.BookRepository;

public class AddBookController {
    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField yearField;

    @FXML
    private void saveBook() {
        String title = titleField.getText();
        String author = authorField.getText();
        String yearText = yearField.getText();

        if (title.isEmpty() || author.isEmpty() || yearText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Missing Information");
            alert.setHeaderText(null);
            alert.setContentText("Please fill in all fields before saving.");
            alert.showAndWait();
            return;
        }

        try {
            int year = Integer.parseInt(yearText);
            Book newBook = new Book(title, author, year);
            BookRepository.insertBook(newBook);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Book Added");
            alert.setHeaderText(null);
            alert.setContentText("Book saved successfully!");
            alert.showAndWait();

            ((Stage) titleField.getScene().getWindow()).close();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText(null);
            alert.setContentText("Year must be a number.");
            alert.showAndWait();
        }
    }
}
