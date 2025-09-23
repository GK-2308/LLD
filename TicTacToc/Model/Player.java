package TicTacToc.Model;

public class Player {
  public  PlayingPiece playingPiece;
   public String name;
   public Player(String name, PlayingPiece playingPiece) {
        this.name = name;
        this.playingPiece = playingPiece;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
   
    public PlayingPiece getPlayerPiece() {
        return playingPiece;
    }

    public void setPlayerPiece(PlayingPiece playerPiece) {
        this.playingPiece = playerPiece;
    }
}
