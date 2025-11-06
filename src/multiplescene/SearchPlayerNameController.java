package multiplescene;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;

public class SearchPlayerNameController {

    private Main main;

    @FXML
    private TextField nameTextField;

    @FXML
    private Button searchButton;
    @FXML
    private TextArea resultLabel;

    @FXML
    private void onSearchButtonClicked(ActionEvent event) {
        String playerName = nameTextField.getText().trim();

        if (playerName.isEmpty()) {
            showError("Please enter a player name.");
            return;
        }
        try {
            PlayerManagement playerManagement = FileOperations.readFiles(new PlayerManagement());
            Player foundPlayer = playerManagement.searchPlayerName(playerName);

            if (foundPlayer != null) {
                resultLabel.setText("Player found: \n" + foundPlayer);
            } else {
                resultLabel.setText("No player found with the name: " + playerName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @FXML
    private void onBackButtonClicked(ActionEvent event) {
        try {
            main.showSearchPlayerPage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    void setMain(Main main) {
        this.main = main;
    }
}
