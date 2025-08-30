package StreetFighter;

import java.io.Serializable;

public class GameState implements Serializable {
   private static final long serialVersionUID = 1L;
   private final Player player1;
   private final Player player2;

   public GameState(Player player1, Player player2) {
      this.player1 = player1;
      this.player2 = player2;
   }

   public boolean equals(GameState lastState) {
      return this.player1.equals(lastState.player1) && this.player2.equals(lastState.player2);
   }

   public String toString() {
      String var10000 = String.valueOf(this.player1);
      return "GameState{player1=" + var10000 + ", player2=" + String.valueOf(this.player2) + "}";
   }

   public Player getPlayer1() {
      return this.player1;
   }

   public Player getPlayer2() {
      return this.player2;
   }
}
