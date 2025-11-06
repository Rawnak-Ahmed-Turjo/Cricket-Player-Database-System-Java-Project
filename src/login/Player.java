package login;


import java.io.Serializable;
import java.util.Objects;

public class Player implements Serializable{
    private String name;
    private String country;
    private int age;
    private double height;
    private String club;
    private String position;
    private int jerseyNumber;
    private long weeklySalary;
    private static final long serialVersionUID = 1L;
    public Player() {
    }

    public Player(String name, String country, int age, double height, String club, String position, int jerseyNumber, long weeklySalary) {
        this.name = name;
        this.country = country;
        this.age = age;
        this.height = height;
        this.club = club;
        this.position = position;
        this.jerseyNumber = jerseyNumber;
        this.weeklySalary = weeklySalary;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return jerseyNumber == player.jerseyNumber && name.equals(player.name) && club.equals(player.club);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, club, jerseyNumber);
    }
    public String getName() {
        return name;
    }

    public Player setName(String name) {
        this.name = name;
        return this;
    }

    public String getCountry() {
        return country;
    }

    public Player setCountry(String country) {
        this.country = country;
        return this;
    }

    public int getAge() {
        return age;
    }

    public Player setAge(int age) {
        this.age = age;
        return this;
    }

    public double getHeight() {
        return height;
    }

    public Player setHeight(int height) {
        this.height = height;
        return this;
    }

    public String getClub() {
        return club;
    }

    public Player setClub(String club) {
        this.club = club;
        return this;
    }

    public String getPosition() {
        return position;
    }

    public Player setPosition(String position) {
        this.position = position;
        return this;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public Player setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
        return this;
    }

    public long getWeeklySalary() {
        return weeklySalary;
    }

    public Player setWeeklySalary(long weeklySalary) {
        this.weeklySalary = weeklySalary;
        return this;
    }

    @Override
    public String toString() {
        if (jerseyNumber != 0)
            return "Name:" + this.name + "\n" + "Country:" + this.country + "\n" + "Age:" + this.age + "\n" + "Height:" + this.height + "\n" + "club:" + this.club + "\n" + "Position:" + this.position + "\n" + "Jersey number:" + this.jerseyNumber + "\n" + "Weekly salary:" + this.weeklySalary + "\n";
        else
            return "Name:" + this.name + "\n" + "Country:" + this.country + "\n" + "Age:" + this.age + "\n" + "Height:" + this.height + "\n" + "club:" + this.club + "\n" + "Position:" + this.position + "\n" + "Jersey number:" + "Unavailable" + "\n" + "Weekly salary:" + this.weeklySalary;
    }
}
