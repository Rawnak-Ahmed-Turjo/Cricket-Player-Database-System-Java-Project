package login;

import java.io.Serializable;
public class SellRequest implements Serializable{
   private String clubName;
   private Player player;
   public SellRequest(String clubName, Player player){
      this.clubName = clubName;
      this.player = player;
   }
    public String getClubName(){
        return clubName;
    }
    public Player getPlayer(){
        return player;
    }
}