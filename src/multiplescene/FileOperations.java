package multiplescene;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class FileOperations {
    public FileOperations() {

    }

    private static final String INPUT_FILE_NAME = "src\\multiplescene\\players.txt";
    private static final String OUTPUT_FILE_NAME = "src\\multiplescene\\players.txt";

    public static PlayerManagement readFiles(PlayerManagement playerManagement) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(INPUT_FILE_NAME));
        while (true) {
            String line = br.readLine();
            if (line == null) break;
            String[] tokens = line.split(",");
            String name = tokens[0];
            String country = tokens[1];
            int age = Integer.parseInt(tokens[2]);
            double height = Double.parseDouble(tokens[3]);
            String club = tokens[4];
            String position = tokens[5];
            int jerseyNumber = tokens[6].isEmpty() ? 0 : Integer.parseInt(tokens[6]);
            long weeklySalary = Long.parseLong(tokens[7]);
            playerManagement.playerList.add(new Player(name, country, age, height, club, position, jerseyNumber, weeklySalary));
            // if (playerManagement.countries.isEmpty()) {
            //     playerManagement.countries.put(country.toLowerCase(), 1);
            // } else {
            //     if (playerManagement.countries.containsKey(country.toLowerCase())) {
            //         playerManagement.countries.put(country.toLowerCase(), playerManagement.countries.get(country.toLowerCase()) + 1);
            //     } else {
            //         playerManagement.countries.put(country.toLowerCase(), 1);
            //     }
            // }
            // playerManagement.addCountry(country);
        }
        br.close();
        return playerManagement;
    }

    public static void writeFile(PlayerManagement playerManagement) throws Exception {
        BufferedWriter bw = new BufferedWriter(new FileWriter(OUTPUT_FILE_NAME));
        String text;
        for (Player p : playerManagement.playerList) {
            if (p.getJerseyNumber() != 0)
                text = String.join(",", p.getName(), p.getCountry(), String.valueOf(p.getAge()), String.valueOf(p.getHeight()), p.getClub(), p.getPosition(), String.valueOf(p.getJerseyNumber()), String.valueOf(p.getWeeklySalary())) + System.lineSeparator();
            else
                text = String.join(",", p.getName(), p.getCountry(), String.valueOf(p.getAge()), String.valueOf(p.getHeight()), p.getClub(), p.getPosition(), "", String.valueOf(p.getWeeklySalary())) + System.lineSeparator();

            bw.write(text);
        }
        bw.close();
    }
}