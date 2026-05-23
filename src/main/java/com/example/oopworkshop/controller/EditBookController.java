package com.example.oopworkshop.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import com.example.oopworkshop.model.Book;
import com.example.oopworkshop.repository.BookRepository;

public class EditBookController {
    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField yearField;

    private Book originalBook;

    public void setBook(Book book) {
        this.originalBook = book;
        titleField.setText(book.getTitle());
        authorField.setText(book.getAuthor());
        yearField.setText(String.valueOf(book.getYear()));
    }

    @FXML
    private void saveChanges() {
        try {
            String newTitle = titleField.getText();
            String newAuthor = authorField.getText();
            int newYear = Integer.parseInt(yearField.getText());

            Book updatedBook = new Book(newTitle, newAuthor, newYear);
            BookRepository.updateBook(originalBook, updatedBook);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Book Updated");
            alert.setHeaderText(null);
            alert.setContentText("Book updated successfully!");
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
