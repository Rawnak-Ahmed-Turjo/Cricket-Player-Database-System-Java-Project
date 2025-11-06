package multiplescene;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SearchClubTotalSalaryController {

    private Main main;

    @FXML
    private TextField clubNameField;

    @FXML
    private Button searchButton;

    @FXML
    private Button backButton;

    @FXML
    private Label resultLabel; 
  
    @FXML
    private void onSearchButtonClicked(ActionEvent event) {
        String clubName = clubNameField.getText().trim();
    
        if (clubName.isEmpty()) {
            showError("Please enter a club name to search.");
            return;
        }
    
        try {
            PlayerManagement playerManagement = FileOperations.readFiles(new PlayerManagement());
    
            long totalYearlySalary = playerManagement.searchClubsTotalYearlySalary(clubName);
    
            if (totalYearlySalary == 0) {
                resultLabel.setText("No club found.");
            } else {
                resultLabel.setText("Total Yearly Salary: " + totalYearlySalary);
            }
    
        } catch (Exception e) {
            e.printStackTrace();
            showError("Error loading player data.");
        }
    }
    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void onBackButtonClicked(ActionEvent event) {
        try {
            main.showSearchClubPage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void setMain(Main main) {
        this.main = main;
    }
}
