package multiplescene;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class SearchPlayerSalaryRangeController {

    private Main main;

    @FXML
    private TextField lowestSalaryField;

    @FXML
    private TextField highestSalaryField;

    @FXML
    private Button searchButton;

    @FXML
    private Button backButton;

    @FXML
    private TableView<Player> playerTable;

    @FXML
    private TableColumn<Player, String> nameColumn;

    @FXML
    private TableColumn<Player, String> countryColumn;

    @FXML
    private TableColumn<Player, Integer> ageColumn;

    @FXML
    private TableColumn<Player, Double> heightColumn;

    @FXML
    private TableColumn<Player, String> clubColumn;

    @FXML
    private TableColumn<Player, String> positionColumn;

    @FXML
    private TableColumn<Player, Integer> jerseyNumberColumn;

    @FXML
    private TableColumn<Player, Long> weeklySalaryColumn;

    @FXML
    private void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        countryColumn.setCellValueFactory(new PropertyValueFactory<>("country"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        heightColumn.setCellValueFactory(new PropertyValueFactory<>("height"));
        clubColumn.setCellValueFactory(new PropertyValueFactory<>("club"));
        positionColumn.setCellValueFactory(new PropertyValueFactory<>("position"));
        jerseyNumberColumn.setCellValueFactory(new PropertyValueFactory<>("jerseyNumber"));
        weeklySalaryColumn.setCellValueFactory(new PropertyValueFactory<>("weeklySalary"));
    }
    @FXML
    private void onSearchButtonClicked(ActionEvent event) {
        String lowestSalaryText = lowestSalaryField.getText().trim();
        String highestSalaryText = highestSalaryField.getText().trim();

        if (lowestSalaryText.isEmpty() || highestSalaryText.isEmpty()) {
            showError("Please enter both lowest and highest salary values.");
            return;
        }

        try {
            long lowestSalary = Long.parseLong(lowestSalaryText);
            long highestSalary = Long.parseLong(highestSalaryText);

            if (lowestSalary > highestSalary) {
                showError("The lowest salary cannot be greater than the highest salary.");
                return;
            }

            PlayerManagement playerManagement = FileOperations.readFiles(new PlayerManagement());
            List<Player> players = playerManagement.searchPlayerSalaryRange(lowestSalary, highestSalary);
            if (players.isEmpty()) {
                showError("No players found within the given salary range.");
                return;
            }
            playerTable.getItems().setAll(players);

        } catch (NumberFormatException e) {
            showError("Please enter valid numerical values for the salary range.");
        } catch (Exception e) {
            e.printStackTrace();
            showError("Error loading player data.");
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
