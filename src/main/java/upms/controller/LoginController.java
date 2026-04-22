package upms.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
import upms.db.DatabaseManager;
import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users WHERE username=?");
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next() && BCrypt.checkpw(password, rs.getString("password"))) {
                int userId = rs.getInt("id");
                javafx.application.Platform.runLater(() -> {
                    try {
                        javafx.stage.Stage stage = (javafx.stage.Stage) usernameField.getScene().getWindow();
                        javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/upms/view/dashboard.fxml"));
                        javafx.scene.Scene scene = new javafx.scene.Scene(loader.load());
                        upms.controller.DashboardController controller = loader.getController();
                        controller.setUserId(userId);
                        stage.setScene(scene);
                        stage.setTitle("Dashboard");
                    } catch (Exception e) {
                        Alert alert = new Alert(Alert.AlertType.ERROR, "Failed to load Dashboard: " + e.getMessage());
                        alert.showAndWait();
                    }
                });
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid credentials");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
