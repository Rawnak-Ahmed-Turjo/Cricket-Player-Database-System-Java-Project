package login;

import java.io.IOException;
import java.util.List;

public class ReadThreadServer implements Runnable {
    private final Thread thr;
    private final SocketWrapper socketWrapper;
    private final PlayerManagement playerManagement;
    private final Server server;

    public ReadThreadServer(PlayerManagement playerManagement, SocketWrapper socketWrapper, Server server) {
        this.server = server;
        this.playerManagement = playerManagement;
        this.socketWrapper = socketWrapper;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            while (true) {
                Object o = socketWrapper.read();
                if (o != null) {
                    if (o instanceof LoginDTO) {
                        handleLogin((LoginDTO) o);
                        broadcastAuctionList();

                    } else if (o instanceof SellRequest) {
                        handleSellRequest((SellRequest) o);
                    } else if (o instanceof BuyRequest) {
                        handleBuyRequest((BuyRequest) o);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Read Thread Server runs:" + e);
        } finally {
            try {
                socketWrapper.closeConnection();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void handleLogin(LoginDTO loginDTO) throws IOException {
        List<Player> clubPlayers = playerManagement.searchPlayerClubandCountry("ANY",
                loginDTO.getClubName());

        if (clubPlayers.isEmpty()) {
            loginDTO.setStatus(false);
            socketWrapper.write(loginDTO);
        } else {
            loginDTO.setStatus(true);

            loginDTO.setClubPlayers(clubPlayers);
            server.addClient(loginDTO.getClubName(), socketWrapper);
            socketWrapper.write(loginDTO);
            broadcastAuctionList();
        }
    }

    private void handleSellRequest(SellRequest sellRequest) throws IOException {
        Player playerToSell = sellRequest.getPlayer();
        playerManagement.removePlayerFromClub(playerToSell);
        playerToSell.setClub("For auction");
        playerManagement.addToAuctionList(playerToSell);
        broadcastAuctionList();
        sendUpdatedClubPlayers(sellRequest.getClubName());
    }

    private void handleBuyRequest(BuyRequest buyRequest) throws IOException {
        Player playerToBuy = buyRequest.getPlayer();
        playerManagement.removeFromAuctionList(playerToBuy);
        playerToBuy.setClub(buyRequest.getClubName());
        playerManagement.addPlayerToClub(playerToBuy, buyRequest.getClubName());
        broadcastAuctionList();
        sendUpdatedClubPlayers(buyRequest.getClubName());
    }

    private void broadcastAuctionList() throws IOException {
        List<Player> auctionList = playerManagement.getAuctionList();
        if (auctionList.isEmpty()) {
            synchronized (server.getAllClients()) {
                for (SocketWrapper client : server.getAllClients().values()) {
                    synchronized (client) {
                        client.write("DELETE_AUCTION_LIST");
                        client.write(auctionList);
                    }
                }
            }
            return;
        }
        synchronized (server.getAllClients()) {
            for (SocketWrapper client : server.getAllClients().values()) {
                synchronized (client) {
                    client.write(auctionList);
                }
            }
        }
    }

    private void sendUpdatedClubPlayers(String clubName) throws IOException {
        SocketWrapper client = server.getClient(clubName);
        if (client != null) {
            synchronized (client) {
                if (playerManagement.getClubPlayers(clubName).isEmpty()) {
                    client.write("DELETE_CLUB_LIST");
                    return;
                }
                client.write(playerManagement.getClubPlayers(clubName));
            }
        }
    }
}