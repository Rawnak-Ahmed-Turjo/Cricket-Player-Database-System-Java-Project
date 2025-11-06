package login;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
public class Server {

    private ServerSocket serverSocket;
    private PlayerManagement playerManagement;
    private final Map<String, SocketWrapper> clientMap = new ConcurrentHashMap<>();
    Server() {

        playerManagement = new PlayerManagement();
        try {
            FileOperations.readFiles(playerManagement);
            serverSocket = new ServerSocket(33333);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                serve(clientSocket);
            }
        } catch (Exception e) {
            System.out.println("Server starts:" + e);
        }
    }

    public void serve(Socket clientSocket) throws IOException {
        SocketWrapper socketWrapper = new SocketWrapper(clientSocket);
        new ReadThreadServer(playerManagement, socketWrapper, this);
    }
    public void addClient(String clubName, SocketWrapper socketWrapper) {
        clientMap.put(clubName, socketWrapper);
    }


    public SocketWrapper getClient(String clubName) {
        return clientMap.get(clubName);
    }

    public Map<String, SocketWrapper> getAllClients() {
        return clientMap;
    }
    public static void main(String[] args) {
        new Server();
    }
}
