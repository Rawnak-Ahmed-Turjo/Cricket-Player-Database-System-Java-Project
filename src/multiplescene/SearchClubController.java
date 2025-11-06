package multiplescene;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class SearchClubController {

    private Main main;

    @FXML
    private Button btnMaxSalary;

    @FXML
    private Button btnMaxAge;

    @FXML
    private Button btnMaxHeight;

    @FXML
    private Button btnTotalSalary;

    @FXML
    private Button btnBackToMainMenu;

    @FXML
    void maxSalaryAction(ActionEvent event) {
        try {
            main.showSearchClubMaxSalaryPlayersPage();  
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void maxAgeAction(ActionEvent event) {
        try {
            main.showSearchClubMaxAgePlayersPage(); 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void maxHeightAction(ActionEvent event) {
        try {
            main.showSearchClubMaxHeightPlayersPage(); 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void totalSalaryAction(ActionEvent event) {
        try {
            main.showSearchClubTotalSalaryPage();  
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void backToMainMenuAction(ActionEvent event) {
        try {
            main.showHomePage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void setMain(Main main) {
        this.main = main;
    }
}
