package multiplescene;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class SearchPlayerController {

    private Main main;

    @FXML
    private Label message;

    @FXML
    private ImageView image;

    @FXML
    private Button button;

    @FXML
    void byPlayerNameAction(ActionEvent event) {
        try {
            main.showSearchPlayerNamePage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void byClubandCountryAction(ActionEvent event) {
        try {
            main.showSearchPlayerClubandCountryPage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void byPositionAction(ActionEvent event) {
        try {
            main.showSearchPlayerPositionPage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void bySalaryRangeAction(ActionEvent event) {
        try {
            main.showSearchPlayerSalaryRangePage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    void byCountrywisePlayerCountAction(ActionEvent event) {
        try {
            main.showSearchPlayerCountrywiseCountPage();
        } catch (Exception e) {
            e.printStackTrace();
        }    }
    
    @FXML
    void backToMainMenuAction(ActionEvent event)
    {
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
