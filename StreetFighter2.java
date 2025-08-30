package StreetFighter;

import java.awt.CardLayout;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class StreetFighter2 extends JFrame {
   public static CardLayout gamePanels;
   public static Container container;
   private static Menu2 menu;
   private static Instructions2 instructions;
   private static Client2 client;

   public StreetFighter2() {
      container = this.getContentPane();
      gamePanels = new CardLayout();
      container.setLayout(gamePanels);
      menu = new Menu2();
      instructions = new Instructions2();
      client = new Client2();
      container.add(menu);
      container.add(instructions);
      container.add(client);
   }

   public static void main(String[] args) {
      StreetFighter2 myFrame = new StreetFighter2();
      ImageIcon icon = new ImageIcon("StreetFighter.Menus\\Resources\\Images\\Logo.png");
      myFrame.setResizable(false);
      myFrame.setLocation(10, 10);
      myFrame.setIconImage(icon.getImage());
      myFrame.setSize(new Dimension(1000, 600));
      myFrame.setDefaultCloseOperation(3);
      myFrame.setVisible(true);
   }
}
