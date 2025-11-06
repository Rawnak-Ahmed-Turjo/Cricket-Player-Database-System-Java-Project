package multiplescene;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class Main extends Application {

    private Stage stage;

    public Stage getStage() {
        return stage;
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        stage = primaryStage;
        showHomePage();
    }

    public void showHomePage() throws Exception {

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("home.fxml"));
        Parent root = loader.load();

        HomeController controller = loader.getController();
        // controller.init(userName);
        controller.setMain(this);

        stage.setTitle("Home");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchPlayerPage() throws Exception {

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("searchPlayer.fxml"));
        Parent root = loader.load();

        SearchPlayerController controller = loader.getController();
        // controller.init(userName);
        controller.setMain(this);

        stage.setTitle("Search Player");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchPlayerNamePage() throws Exception {

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("/multiplescene/searchPlayer/searchPlayerName.fxml"));
        Parent root = loader.load();

        SearchPlayerNameController controller = loader.getController();
        // controller.init(userName);
        controller.setMain(this);

        stage.setTitle("Search by Player name");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchPlayerClubandCountryPage() throws Exception {

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("/multiplescene/searchPlayer/searchPlayerClubandCountry.fxml"));
        
        Parent root = loader.load();

        SearchPlayerClubandCountryController controller = loader.getController();
        // controller.init(userName);
        controller.setMain(this);

        stage.setTitle("Search Player by Club and Country");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchPlayerPositionPage() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/multiplescene/searchPlayer/searchPlayerPosition.fxml"));
        Parent root = loader.load();
        SearchPlayerPositionController controller = loader.getController();
        controller.setMain(this);

        stage.setTitle("Search Player by Position");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchPlayerSalaryRangePage() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/multiplescene/searchPlayer/searchPlayerSalaryRange.fxml"));
        Parent root = loader.load();
        SearchPlayerSalaryRangeController controller = loader.getController();
        controller.setMain(this);

        stage.setTitle("Search Player by Salary Range");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchPlayerCountrywiseCountPage() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/multiplescene/searchPlayer/searchPlayerCountrywiseCount.fxml"));
        Parent root = loader.load();
        SearchPlayerCountrywiseCountController controller = loader.getController();
        controller.setMain(this);

        stage.setTitle("Country-wise Player Count");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchClubPage() throws Exception {

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("searchClub.fxml"));
        Parent root = loader.load();

        SearchClubController controller = loader.getController();
        // controller.init(userName);
        controller.setMain(this);

        stage.setTitle("Home");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }
    public void showSearchClubMaxSalaryPlayersPage() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/multiplescene/searchClub/searchClubsMaximumSalary.fxml"));
        Parent root = loader.load();
        SearchClubMaximumSalaryController controller = loader.getController();
        controller.setMain(this);

        stage.setTitle("Players with Maximum Salary");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchClubMaxAgePlayersPage() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/multiplescene/searchClub/searchClubsMaximumAge.fxml"));
        Parent root = loader.load();
        SearchClubMaximumAgeController controller = loader.getController();
        controller.setMain(this);

        stage.setTitle("Players with Maximum Age");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchClubMaxHeightPlayersPage() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/multiplescene/searchClub/searchClubsMaximumHeight.fxml"));
        Parent root = loader.load();
        SearchClubMaximumHeightController controller = loader.getController();
        controller.setMain(this);

        stage.setTitle("Players with Maximum Height");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showSearchClubTotalSalaryPage() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/multiplescene/searchClub/searchClubsTotalYearlySalary.fxml"));
        Parent root = loader.load();
        SearchClubTotalSalaryController controller = loader.getController();
        controller.setMain(this);

        stage.setTitle("Total Salary of Club");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showAddPlayerPage() throws Exception {

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("addPlayer.fxml"));
        
        Parent root = loader.load();

        AddPlayerController controller = loader.getController();
        // controller.init(userName);
        controller.setMain(this);

        stage.setTitle("Add Player");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showAlert() {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Incorrect Credentials");
    alert.setHeaderText("Incorrect Credentials");
    alert.setContentText("The username and password you provided is not
    correct.");
    alert.showAndWait();
    }

    public static void main(String[] args) {
        // try {
        //     PlayerManagement playerManagement = FileOperations.readFiles(new PlayerManagement());
        //     System.out.println("Player loaded successfully");
        // } catch (Exception e) {
        //     e.printStackTrace();
        // }

        launch(args);
    }
}
