package login;

import javafx.event.ActionEvent;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ClubHomeController {

    @FXML
    private Label clubNameField;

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
    private TableColumn<Player, String> positionColumn;
    @FXML
    private TableColumn<Player, Integer> jerseyNumberColumn;
    @FXML
    private TableColumn<Player, Long> weeklySalaryColumn;
    @FXML
    private TableColumn<Player, Void> sellColumn;

    private Main main;
    private String clubName;
    private List<Player> allPlayers;
    private List<Player> clubPlayers;
    public void init(String clubName, List<Player> clubPlayers, List<Player> allPlayers) {
        this.clubName = clubName;
        this.allPlayers = new ArrayList<>(allPlayers);
        this.clubPlayers = new ArrayList<>(clubPlayers);
        clubNameField.setText(clubName);

        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        countryColumn.setCellValueFactory(new PropertyValueFactory<>("country"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        heightColumn.setCellValueFactory(new PropertyValueFactory<>("height"));
        positionColumn.setCellValueFactory(new PropertyValueFactory<>("position"));
        jerseyNumberColumn.setCellValueFactory(new PropertyValueFactory<>("jerseyNumber"));
        weeklySalaryColumn.setCellValueFactory(new PropertyValueFactory<>("weeklySalary"));

        playerTable.setItems(FXCollections.observableArrayList(clubPlayers));

        sellColumn.setCellFactory(new javafx.util.Callback<TableColumn<Player, Void>, TableCell<Player, Void>>() {
            @Override
            public TableCell<Player, Void> call(TableColumn<Player, Void> param) {
                return new TableCell<Player, Void>() {
                    private final Button sellButton = new Button("Sell");

                    {
                        sellButton.setOnAction(new javafx.event.EventHandler<javafx.event.ActionEvent>() {
                            @Override
                            public void handle(javafx.event.ActionEvent event) {
                                Player player = getTableView().getItems().get(getIndex());
                                sellPlayer(player);
                            }
                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || getTableView().getItems().get(getIndex()) == null) {
                            setGraphic(null);
                        } else {
                            setGraphic(sellButton);
                        }
                    }
                };
            }
        });
    }

    private void sellPlayer(Player player) {
        try {
            SellRequest sellRequest = new SellRequest(clubName, player);
            main.getSocketWrapper().write(sellRequest);
            playerTable.getItems().remove(player);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onBuyPlayersClicked(ActionEvent event) {
        try{
            main.showBuyPlayerPage(clubName);
            main.setBuyPageActive(true);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    private void onLogOutButtonClicked(ActionEvent event) {
        try {
            main.showLoginPage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setMain(Main main) {
        this.main = main;
    }
}
