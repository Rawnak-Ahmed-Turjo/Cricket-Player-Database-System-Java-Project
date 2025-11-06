package multiplescene;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class AddPlayerController {

    private Main main;

    @FXML
    private TextField nameField;
    @FXML
    private TextField countryField;
    @FXML
    private TextField ageField;
    @FXML
    private TextField heightField;
    @FXML
    private TextField clubField;
    @FXML
    private TextField positionField;
    @FXML
    private TextField jerseyField;
    @FXML
    private TextField salaryField;

    @FXML
    private Button addPlayerButton;
    @FXML
    private Button backButton;

    public void setMain(Main main) {
        this.main = main;
    }

    @FXML
    public void onAddPlayerClicked(ActionEvent event) {
        try {
            String name = nameField.getText().trim();
            String country = countryField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            double height = Double.parseDouble(heightField.getText().trim());
            String club = clubField.getText().trim();
            String position = positionField.getText().trim();
            int jerseyNumber = Integer.parseInt(jerseyField.getText().trim());
            long weeklySalary = Long.parseLong(salaryField.getText().trim());
            PlayerManagement playerManagement = FileOperations.readFiles(new PlayerManagement());
            Player existingPlayer = playerManagement.searchPlayerName(name);
            if (existingPlayer != null) {
                showAlert("Duplicate Name", "A player with this name already exists. Please use a unique name.");
                return;
            }

            Player player = new Player(name, country, age, height, club, position, jerseyNumber, weeklySalary);

            playerManagement.addPlayer(player);
            FileOperations.writeFile(playerManagement);
            showAlert("Success", "Player added successfully!");

            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Input Error",
                    "Please ensure all numeric fields (age, height, jersey number, salary) contain valid numbers.");
        } catch (Exception e) {
            showAlert("Error", "An unexpected error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void onBackButtonClicked(ActionEvent event) {
        try {
            main.showHomePage();
            System.out.println("Back button pressed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        nameField.clear();
        countryField.clear();
        ageField.clear();
        heightField.clear();
        clubField.clear();
        positionField.clear();
        jerseyField.clear();
        salaryField.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
