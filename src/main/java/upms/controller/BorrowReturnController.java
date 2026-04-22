package upms.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import upms.db.BookDAO;
import upms.db.BorrowRecordDAO;
import upms.model.Book;
import upms.model.BorrowRecord;
import java.sql.SQLException;
import java.util.List;

public class BorrowReturnController {
    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> titleCol;
    @FXML private TableColumn<Book, String> authorCol;
    @FXML private TableColumn<Book, String> isbnCol;
    @FXML private TableColumn<Book, Integer> availCol;

    private ObservableList<Book> books = FXCollections.observableArrayList();
    private int userId = 1;

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @FXML
    public void initialize() {
        titleCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));
        authorCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getAuthor()));
        isbnCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getIsbn()));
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
    private void handleBorrow() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Select a book to borrow.");
            return;
        }
        if (selected.getAvailableCopies() <= 0) {
            showAlert("No copies available.");
            return;
        }
        try {
            BorrowRecordDAO.borrowBook(userId, selected.getId());
            refreshBooks();
            showAlert("Book borrowed successfully.");
        } catch (SQLException e) {
            showAlert("Error borrowing book: " + e.getMessage());
        }
    }

    @FXML
    private void handleReturn() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Select a book to return.");
            return;
        }
        try {
            List<BorrowRecord> records = BorrowRecordDAO.getBorrowRecordsForUser(userId);
            for (BorrowRecord record : records) {
                if (record.getBookId() == selected.getId() && !record.isReturned()) {
                    BorrowRecordDAO.returnBook(record.getId());
                    refreshBooks();
                    showAlert("Book returned successfully.");
                    return;
                }
            }
            showAlert("No borrowed record found for this book.");
        } catch (SQLException e) {
            showAlert("Error returning book: " + e.getMessage());
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg);
        alert.showAndWait();
    }
}
