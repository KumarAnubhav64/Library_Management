package upms.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

public class DashboardController {
    private int userId;

    @FXML private Button bookMgmtBtn;
    @FXML private Button borrowReturnBtn;

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @FXML
    private void handleBookMgmt() {
        try {
            Stage stage = (Stage) bookMgmtBtn.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/upms/view/book_management.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.setTitle("Book Management");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBorrowReturn() {
        try {
            Stage stage = (Stage) borrowReturnBtn.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/upms/view/borrow_return.fxml"));
            Scene scene = new Scene(loader.load());
            upms.controller.BorrowReturnController controller = loader.getController();
            controller.setUserId(userId);
            stage.setScene(scene);
            stage.setTitle("Borrow / Return Books");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
