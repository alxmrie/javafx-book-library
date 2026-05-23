package com.example.oopworkshop.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import com.example.oopworkshop.model.Book;
import com.example.oopworkshop.repository.BookRepository;
import javafx.collections.ObservableList;

import java.io.IOException;

public class LibraryController {
    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> titleColumn;
    @FXML private TableColumn<Book, String> authorColumn;
    @FXML private TableColumn<Book, Integer> yearColumn;

    @FXML
    public void initialize() {
        titleColumn.setCellValueFactory(data -> data.getValue().titleProperty());
        authorColumn.setCellValueFactory(data -> data.getValue().authorProperty());
        yearColumn.setCellValueFactory(data -> data.getValue().yearProperty().asObject());

        bookTable.setItems(BookRepository.getAllBooks());
    }

    @FXML
    private void openAddBookWindow() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/oopworkshop/add-book-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Add New Book");

        stage.setOnHidden(event -> bookTable.setItems(BookRepository.getAllBooks()));
        stage.show();
    }

    @FXML
    private void editLibrary() throws IOException {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a book to edit.");
            alert.showAndWait();
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/oopworkshop/edit-book-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Edit Book");

        EditBookController controller = loader.getController();
        controller.setBook(selected);

        stage.setOnHidden(event -> bookTable.setItems(BookRepository.getAllBooks()));
        stage.show();
    }

    @FXML
    private void deleteBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a book to delete.");
            alert.showAndWait();
            return;
        }

        BookRepository.deleteBook(selected);
        bookTable.setItems(BookRepository.getAllBooks());

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Book Deleted");
        alert.setHeaderText(null);
        alert.setContentText("Book deleted successfully!");
        alert.showAndWait();
    }
}
