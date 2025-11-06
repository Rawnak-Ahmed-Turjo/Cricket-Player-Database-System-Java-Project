package multiplescene;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.HashMap;
import java.util.Map;

public class SearchPlayerCountrywiseCountController {

    private Main main;

    @FXML
    private TableView<Map.Entry<String, Integer>> countryCountTable;

    @FXML
    private TableColumn<Map.Entry<String, Integer>, String> countryColumn;

    @FXML
    private TableColumn<Map.Entry<String, Integer>, Integer> playerCountColumn;

    @FXML
    private Button backButton;

    @FXML
    private void onSearchButtonClicked(ActionEvent event) {
        try {
            PlayerManagement playerManagement = FileOperations.readFiles(new PlayerManagement());
            HashMap<String, Integer> countryWiseCount = playerManagement.getCountrywisePlayerCount();

            if (countryWiseCount.isEmpty()) {
                showError("No country data available.");
            } else {
                ObservableList<Map.Entry<String, Integer>> data = FXCollections.observableArrayList(countryWiseCount.entrySet());
                countryCountTable.setItems(data);  
            }

        } catch (Exception e) {
            showError("Error while fetching country-wise player count.");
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

    @FXML
    private void initialize() {
        try {
            PlayerManagement playerManagement = FileOperations.readFiles(new PlayerManagement());
            HashMap<String, Integer> countryWiseCount = playerManagement.getCountrywisePlayerCount();

            if (countryWiseCount.isEmpty()) {
                showError("No country data available.");
            } else {
                ObservableList<Map.Entry<String, Integer>> data = FXCollections.observableArrayList(countryWiseCount.entrySet());
                countryCountTable.setItems(data);  
            }

        } catch (Exception e) {
            showError("Error while fetching country-wise player count.");
            e.printStackTrace();
        }
        countryColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getKey()));
        playerCountColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getValue()));
    }
}
