package login;

import java.io.Serializable;
import java.util.List;

public class LoginDTO implements Serializable {
    private String clubName;
    private boolean status;
    private List<Player> clubPlayers;
    
    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    
    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    public List<Player> getClubPlayers()
    {
        return clubPlayers;
    }
    public void setClubPlayers(List<Player> clubPlayers)
    {
        this.clubPlayers = clubPlayers;
    }
   
}
