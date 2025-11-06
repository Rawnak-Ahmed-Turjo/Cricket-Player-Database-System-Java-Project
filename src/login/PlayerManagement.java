package login;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class PlayerManagement {
    List<Player> playerList = Collections.synchronizedList(new ArrayList<>());
    
    List<Player> auctionList = Collections.synchronizedList(new ArrayList<>());

    public synchronized  List<Player> getAuctionList() {
        return auctionList;
    }
    public synchronized  void addToAuctionList(Player player) {
        auctionList.add(player);
    }

    public synchronized  void removeFromAuctionList(Player player) {
        auctionList.remove(player);
    }

    public synchronized void addPlayerToClub(Player player, String clubName) {
        player.setClub(clubName);
        playerList.add(player);
    }

    public synchronized void removePlayerFromClub(Player player) {
      
        playerList.remove(player);
    }

    public List<Player> getClubPlayers(String clubName) {
        List<Player> clubPlayers = new ArrayList<>();
        for (Player player : playerList) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                clubPlayers.add(player);
            }
        }
        return clubPlayers;
    }

    public Player searchPlayerName(String name) {
        for (Player player : playerList) {
            if (player.getName().equalsIgnoreCase(name)) {
                return player;
            }
        }
        return null;
    }

    public List<Player> searchPlayerClubandCountry(String countryName, String clubName) {
        List<Player> players = new ArrayList<>();
        if (clubName.equalsIgnoreCase("ANY")) {
            for (Player player : playerList) {
                if (player.getCountry().equalsIgnoreCase(countryName)) {
                    players.add(player);
                }
            }
            return players;
        } else if (countryName.equalsIgnoreCase("ANY")) {
            for (Player player : playerList) {
                if (player.getClub().equalsIgnoreCase(clubName)) {
                    players.add(player);
                }
            }
            return players;
        }
        for (Player player : playerList) {
            if (player.getCountry().equalsIgnoreCase(countryName) && player.getClub().equalsIgnoreCase(clubName)) {
                players.add(player);
            }
        }
        return players;
    }

    public List<Player> searchPlayerPosition(String position) {
        List<Player> players = new ArrayList<>();
        for (Player player : playerList) {
            if (player.getPosition().equalsIgnoreCase(position)) {
                players.add(player);
            }
        }
        return players;
    }

    public List<Player> searchPlayerSalaryRange(double lowestSalary, double highestSalary) {
        List<Player> players = new ArrayList<>();
        for (Player player : playerList) {
            if (player.getWeeklySalary() >= lowestSalary && player.getWeeklySalary() <= highestSalary) {
                players.add(player);
            }
        }
        return players;
    }

    public long searchClubsTotalYearlySalary(String clubName) {
        long totalYearlySalary = 0;
        for (Player player : playerList) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                totalYearlySalary += player.getWeeklySalary();
            }
        }
        totalYearlySalary *= 52;
        return totalYearlySalary;
    }

    public List<Player> searchClubsMaximumHeight(String clubName) {
        List<Player> PlayersMaximumHeight = new ArrayList<>();
        for (Player player : playerList) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                if (PlayersMaximumHeight.isEmpty() || player.getHeight() > PlayersMaximumHeight.get(0).getHeight()) {
                    PlayersMaximumHeight.clear();
                    PlayersMaximumHeight.add(player);
                } else if (player.getHeight() == PlayersMaximumHeight.get(0).getHeight()) {
                    PlayersMaximumHeight.add(player);
                }
            }

        }
        return PlayersMaximumHeight;
    }

    public List<Player> searchClubsMaximumAge(String clubName) {
        List<Player> PlayersMaximumAge = new ArrayList<>();
        for (Player player : playerList) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                if (PlayersMaximumAge.isEmpty() || player.getAge() > PlayersMaximumAge.get(0).getAge()) {
                    PlayersMaximumAge.clear();
                    PlayersMaximumAge.add(player);
                } else if (player.getAge() == PlayersMaximumAge.get(0).getAge()) {
                    PlayersMaximumAge.add(player);
                }
            }

        }
        return PlayersMaximumAge;
    }

    public List<Player> searchClubsMaximumSalary(String clubName) {
        List<Player> PlayersMaximumSalary = new ArrayList<>();
        for (Player player : playerList) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                if (PlayersMaximumSalary.isEmpty()
                        || player.getWeeklySalary() > PlayersMaximumSalary.get(0).getWeeklySalary()) {
                    PlayersMaximumSalary.clear();
                    PlayersMaximumSalary.add(player);
                } else if (player.getWeeklySalary() == PlayersMaximumSalary.get(0).getWeeklySalary()) {
                    PlayersMaximumSalary.add(player);
                }
            }
        }
        return PlayersMaximumSalary;
    }

    public void addPlayer(Player player) {
        playerList.add(player);
    }

    public HashMap<String, Integer> getCountrywisePlayerCount() {
        HashMap<String, Integer> countries = new HashMap<>();
        for (Player p : playerList) {
            if (countries.isEmpty()) {
                countries.put(p.getCountry().toLowerCase(), 1);
            } else {
                if (countries.containsKey(p.getCountry().toLowerCase())) {
                    countries.put(p.getCountry().toLowerCase(), countries.get(p.getCountry().toLowerCase()) + 1);
                } else {
                    countries.put(p.getCountry().toLowerCase(), 1);
                }
            }
        }
        return countries;
    }

    public List<String> getClubs() {
        List<String> clubs = new ArrayList<>();
        for (Player p : playerList) {
            if (clubs.isEmpty()) {
                clubs.add(p.getClub().toLowerCase());
            } else {
                if (!clubs.contains(p.getCountry().toLowerCase())) {
                    clubs.add(p.getCountry().toLowerCase());
                }
            }
        }
        return clubs;
    }
}
