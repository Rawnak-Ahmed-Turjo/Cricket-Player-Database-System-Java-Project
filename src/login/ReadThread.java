package login;

import javafx.application.Platform;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadThread implements Runnable {
    private final Thread thr;
    private final Main main;

    private static List<Player> auctionPlayers = new ArrayList<>();

    public ReadThread(Main main) {
        this.main = main;
        this.thr = new Thread(this);
        thr.start();
    }

    public static List<Player> getAuctionPlayers() {
        return auctionPlayers;
    }

    public void run() {
        try {
            while (true) {
                Object o = main.getSocketWrapper().read();
                if (o != null) {
                    if (o instanceof LoginDTO) {
                        handleLoginDTO((LoginDTO) o);
                    } else if (o instanceof List<?>) {
                        handleListUpdate((List<?>) o);
                    } else if (o.toString().equals("DELETE_AUCTION_LIST")) {
                        main.emptyCurrentAuctionPlayers();
                    } else if (o.toString().equals("DELETE_CLUB_LIST")) {
                        main.emptyCurrentClubPlayers();
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                main.getSocketWrapper().closeConnection();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void handleLoginDTO(LoginDTO loginDTO) {
        Platform.runLater(() -> {
            if (loginDTO.isStatus()) {
                try {
                    main.setCurrentClubName(loginDTO.getClubName());
                    List<Player> clubPlayers = loginDTO.getClubPlayers();
                    main.showHomePage(loginDTO.getClubName(), clubPlayers);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                main.showAlert();
            }
        });
    }

    private void handleListUpdate(Object receivedObject) {
        if (receivedObject == null) {
            return;
        }

        if (receivedObject instanceof List<?>) {
            List<?> receivedList = (List<?>) receivedObject;

            if (receivedList.isEmpty()) {
                if (main.isBuyPageActive()) {

                    Platform.runLater(() -> {
                        try {
                            main.showBuyPlayerPage(main.getCurrentClubName());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }
                return;
            }

            if (receivedList.get(0) instanceof Player) {
                List<Player> updatedPlayers = (List<Player>) receivedList;

                boolean isAuctionList = updatedPlayers.stream()
                        .allMatch(player -> "For auction".equalsIgnoreCase(player.getClub()));
                for (Player player : updatedPlayers) {
                    System.out.println(player.getName());
                }
                if (isAuctionList) {
                    Platform.runLater(() -> {
                        main.setCurrentAuctionPlayers(updatedPlayers);
                        if (main.isBuyPageActive()) {
                            try {
                                main.showBuyPlayerPage(main.getCurrentClubName());
                            } catch (Exception e) {
                                e.printStackTrace();
                            } 
                        }
                    });
                } else {
                    Platform.runLater(() -> {
                        main.setCurrentClubPlayers(updatedPlayers);
                    });
                }
            } else {
                System.out.println("ReadThread: Received list is not of type Player.");
            }
        } else {
            System.out.println("ReadThread: Received object is not a list.");
        }
    }
}
