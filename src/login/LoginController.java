package login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.io.IOException;


public class LoginController {

    private Main main;

    @FXML
    private TextField clubNameField;

   @FXML
    private Button resetButton;

    @FXML
    private Button loginButton;

    @FXML
    void loginAction(ActionEvent event) {
        String clubName = clubNameField.getText();
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setClubName(clubName);
        try {
            main.getSocketWrapper().write(loginDTO);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void resetAction(ActionEvent event) {
        clubNameField.setText(null);
    }

    void setMain(Main main) {
        this.main = main;
    }

}
