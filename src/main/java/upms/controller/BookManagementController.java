package upms.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import upms.db.BookDAO;
import upms.model.Book;
import java.sql.SQLException;

public class BookManagementController {
    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> titleCol;
    @FXML private TableColumn<Book, String> authorCol;
    @FXML private TableColumn<Book, String> isbnCol;
    @FXML private TableColumn<Book, Integer> totalCol;
    @FXML private TableColumn<Book, Integer> availCol;
    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField isbnField;
    @FXML private TextField totalField;

    private ObservableList<Book> books = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        titleCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));
        authorCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getAuthor()));
        isbnCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getIsbn()));
        totalCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getTotalCopies()).asObject());
        availCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getAvailableCopies()).asObject());
        refreshBooks();
    }

    private void refreshBooks() {
        try {
            books.setAll(BookDAO.getAllBooks());
            bookTable.setItems(books);
        } catch (SQLException e) {
            showAlert("Error loading books: " + e.getMessage());
        }
    }

    @FXML
    private void handleAddBook() {
        try {
            String title = titleField.getText();
            String author = authorField.getText();
            String isbn = isbnField.getText();
            int total = Integer.parseInt(totalField.getText());
            Book book = new Book(0, title, author, isbn, total, total);
            BookDAO.addBook(book);
            refreshBooks();
            clearFields();
        } catch (Exception e) {
            showAlert("Invalid input or error adding book: " + e.getMessage());
        }
    }

    @FXML
    private void handleUpdateBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Select a book to update.");
            return;
        }
        try {
            selected.setTitle(titleField.getText());
            selected.setAuthor(authorField.getText());
            selected.setIsbn(isbnField.getText());
            int total = Integer.parseInt(totalField.getText());
            selected.setTotalCopies(total);
            // Optionally adjust availableCopies if needed
            BookDAO.updateBook(selected);
            refreshBooks();
            clearFields();
        } catch (Exception e) {
            showAlert("Invalid input or error updating book: " + e.getMessage());
        }
    }

    @FXML
    private void handleDeleteBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Select a book to delete.");
            return;
        }
        try {
            BookDAO.deleteBook(selected.getId());
            refreshBooks();
            clearFields();
        } catch (SQLException e) {
            showAlert("Error deleting book: " + e.getMessage());
        }
    }

    private void clearFields() {
        titleField.clear();
        authorField.clear();
        isbnField.clear();
        totalField.clear();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR, msg);
        alert.showAndWait();
    }
}
