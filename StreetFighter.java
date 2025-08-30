package StreetFighter;

import java.awt.CardLayout;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class StreetFighter extends JFrame {
   public static CardLayout gamePanels;
   public static Container container;
   private static Menu menu;
   private static Instructions instructions;
   private static Client1 client;

   public StreetFighter() {
      container = this.getContentPane();
      gamePanels = new CardLayout();
      container.setLayout(gamePanels);
      menu = new Menu();
      instructions = new Instructions();
      client = new Client1();
      container.add(menu);
      container.add(instructions);
      container.add(client);
   }

   public static void main(String[] args) {
      StreetFighter myFrame = new StreetFighter();
      ImageIcon icon = new ImageIcon("StreetFighter.Menus\\Resources\\Images\\Logo.png");
      myFrame.setResizable(false);
      myFrame.setLocation(10, 10);
      myFrame.setIconImage(icon.getImage());
      myFrame.setSize(new Dimension(1000, 600));
      myFrame.setDefaultCloseOperation(3);
      myFrame.setVisible(true);
   }
}
