package login;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main extends Application {

    private Stage stage;
    private SocketWrapper socketWrapper;
    private String currentClubName;
    private boolean buyPageActive = false;
    private List<Player> currentClubPlayers = new ArrayList<>();
    private List<Player> currentAuctionPlayers = new ArrayList<>();

    public List<Player> getCurrentClubPlayers() {
        return currentClubPlayers;
    }

    public void setCurrentClubPlayers(List<Player> clubPlayers) {
        List<Player> temp = new ArrayList<>(clubPlayers);
        this.currentClubPlayers.clear();
        this.currentClubPlayers.addAll(temp);
    }

    public List<Player> getCurrentAuctionPlayers() {
        return currentAuctionPlayers;
    }

    public void setCurrentAuctionPlayers(List<Player> auctionPlayers) {
        this.currentAuctionPlayers.clear();
        this.currentAuctionPlayers.addAll(auctionPlayers);
    }

    public void emptyCurrentAuctionPlayers() {
        this.currentAuctionPlayers.clear();
    }

    public void emptyCurrentClubPlayers() {
        this.currentClubPlayers.clear();
    }

    public Stage getStage() {
        return stage;
    }

    public SocketWrapper getSocketWrapper() {
        return socketWrapper;
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        stage = primaryStage;
        connectToServer();
        showLoginPage();
    }

    private void connectToServer() throws IOException {
        String serverAddress = "127.0.0.1";
        int serverPort = 33333;
        socketWrapper = new SocketWrapper(serverAddress, serverPort);
        new ReadThread(this);
    }

    public void showLoginPage() throws Exception {
        // XML Loading using FXMLLoader
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("Login.fxml"));
        Parent root = loader.load();

        // Loading the controller
        LoginController controller = loader.getController();
        controller.setMain(this);
        // Set the primary stage
        stage.setTitle("Login");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showHomePage(String clubName, List<Player> clubPlayers) throws Exception {

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("ClubHome.fxml"));
        Parent root = loader.load();

        setCurrentClubPlayers(clubPlayers);
        // Loading the controller
        ClubHomeController controller = loader.getController();
        controller.setMain(this);
        controller.init(clubName, clubPlayers, getAllAuctionPlayers());

        // Set the primary stage
        stage.setTitle("Home");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public void showBuyPlayerPage(String clubName) throws Exception {

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("BuyPlayers.fxml"));
        Parent root = loader.load();

        // Loading the controller
        BuyPlayersController controller = loader.getController();
        controller.setMain(this);
        controller.init(clubName, getCurrentClubPlayers(), getCurrentAuctionPlayers());
       
        // Set the primary stage
        stage.setTitle("Buy Players");
        stage.setScene(new Scene(root, 977, 500));
        stage.show();
    }

    public List<Player> getAllAuctionPlayers() {
        return ReadThread.getAuctionPlayers();
    }

    public boolean isBuyPageActive() {
        return buyPageActive;
    }

    public void setBuyPageActive(boolean status) {
        this.buyPageActive = status;
    }

    
    public String getCurrentClubName() {
        return currentClubName;
    }

    public void setCurrentClubName(String clubName) {
        this.currentClubName = clubName;
    }

    public void showAlert() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Incorrect Club Name");
        alert.setHeaderText("Incorrect Club Name");
        alert.setContentText("The clubname you provided is not correct.");
        alert.showAndWait();
    }
  

    public static void main(String[] args) {
        // This will launch the JavaFX application
        launch(args);
    }
}
