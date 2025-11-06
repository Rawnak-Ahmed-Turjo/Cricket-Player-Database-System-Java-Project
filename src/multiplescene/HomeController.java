package multiplescene;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class HomeController {

    private Main main;

    @FXML
    private Label message;

    @FXML
    private ImageView image;

    @FXML
    private Button button;

    @FXML
    void searchPlayerAction(ActionEvent event) {
        try {
            main.showSearchPlayerPage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void searchClubAction(ActionEvent event) {
        try {
            main.showSearchClubPage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void addPlayerAction(ActionEvent event) {
        try {
            main.showAddPlayerPage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void exitSystemAction(ActionEvent event) {
        System.exit(0);
    }

    void setMain(Main main) {
        this.main = main;
    }

}
