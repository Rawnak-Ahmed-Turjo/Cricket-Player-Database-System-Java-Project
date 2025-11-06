package multiplescene;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.util.List;

public class SearchPlayerClubandCountryController {

    private Main main;

    @FXML
    private TextField countryNameField;

    @FXML
    private TextField clubNameField;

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
        String countryName = countryNameField.getText().trim();
        String clubName = clubNameField.getText().trim();

        if (countryName.isEmpty() && clubName.isEmpty()) {
            showError("Please enter either a country name or a club name to search.");
            return;
        }

        try {
            PlayerManagement playerManagement = FileOperations.readFiles(new PlayerManagement());

            List<Player> players = playerManagement.searchPlayerClubandCountry(countryName, clubName);
            if (players.isEmpty()) {
                showError("No players found with the given country and club name.");
                return;
            }
            playerTable.getItems().setAll(players);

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
