package multiplescene;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PlayerManagement {
    List<Player> playerList = new ArrayList<>();
   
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
                    countries.put(p.getCountry().toLowerCase(),countries.get(p.getCountry().toLowerCase()) + 1);
                } else {
                    countries.put(p.getCountry().toLowerCase(), 1);
                }
            }
        }
        return countries;
    }
}
