package StreetFighter;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

class Instructions2 extends JPanel implements MouseListener {
   public static final JLabel title = new JLabel("Instructions", 0);
   public static final JTextArea instructions = new JTextArea();
   public static final JPanel imgPanel = new JPanel(new BorderLayout());
   public static final JPanel btnPanel = new JPanel(new BorderLayout());
   public static final JButton backBtn = new JButton("Back");
   public static final Color BlackBG = new Color(0, 0, 0, 175);
   public static final Color Orange = new Color(255, 165, 0);
   private static final ImageIcon backgroundImage = new ImageIcon("StreetFighter.Menus\\Resources\\Images\\StreetFighter_MenuBG.gif");

   public Instructions2() {
      this.setPreferredSize(new Dimension(1000, 600));
      this.setLayout(new BorderLayout());
      this.setOpaque(false);

      Font titleFont;
      try {
         titleFont = Font.createFont(0, new File("StreetFighter.Menus\\Resources\\Fonts\\Brush King.otf"));
      } catch (IOException | FontFormatException var8) {
         titleFont = new Font("Sans Serif", 0, 50);
      }

      title.setFont(titleFont.deriveFont(0, 50.0F));
      title.setPreferredSize(new Dimension(1000, 200));
      title.setForeground(new Color(247, 62, 0));
      title.setOpaque(false);
      this.add(title, "North");
      String instructionsTxt = "";

      try {
         File instructionsFile = new File("StreetFighter.Menus\\Resources\\Text\\StreetFighter_Instructions.txt");

         for(Scanner fileReader = new Scanner(instructionsFile); fileReader.hasNextLine(); instructionsTxt = instructionsTxt + fileReader.nextLine()) {
         }
      } catch (FileNotFoundException var9) {
         instructionsTxt = "Error";
      }

      instructions.setPreferredSize(new Dimension(600, 400));
      instructions.setFont(new Font("San Serif", 0, 20));
      instructions.setBorder(new EmptyBorder(0, 50, 0, 150));
      instructions.setForeground(Color.WHITE);
      instructions.setText(instructionsTxt);
      instructions.setWrapStyleWord(true);
      instructions.setEditable(false);
      instructions.setLineWrap(true);
      instructions.setOpaque(false);
      this.add(instructions, "Center");
      ImageIcon instructionImage = new ImageIcon("StreetFighter.Menus\\Resources\\Images\\instructions.png");
      JLabel instructionsLabel = new JLabel("", 0);
      instructionsLabel.setIcon(instructionImage);
      imgPanel.setLayout(new BoxLayout(imgPanel, 1));
      imgPanel.setPreferredSize(new Dimension(400, 200));
      imgPanel.add(instructionsLabel);
      imgPanel.setOpaque(false);
      this.add(imgPanel, "East");

      Font btnFont;
      try {
         btnFont = Font.createFont(0, new File("StreetFighter.Menus\\Resources\\Fonts\\ka1.ttf"));
      } catch (IOException | FontFormatException var7) {
         btnFont = new Font("Sans Serif", 0, 10);
      }

      backBtn.setPreferredSize(new Dimension(135, 45));
      backBtn.setBorder(new LineBorder(Orange));
      backBtn.setBackground(BlackBG);
      backBtn.setFont(btnFont.deriveFont(0, 20.0F));
      backBtn.setForeground(Orange);
      backBtn.addMouseListener(this);
      btnPanel.setPreferredSize(new Dimension(135, 65));
      btnPanel.setBorder(new EmptyBorder(0, 400, 10, 400));
      btnPanel.setOpaque(false);
      btnPanel.add(backBtn);
      this.add(btnPanel, "South");
   }

   public void mouseClicked(MouseEvent mouseEvent) {
      JButton button = (JButton)mouseEvent.getSource();
      if (button.getText().equals("Back")) {
         System.out.println("Back");
         StreetFighter2.gamePanels.previous(StreetFighter.container);
      }

   }

   public void mousePressed(MouseEvent mouseEvent) {
   }

   public void mouseReleased(MouseEvent mouseEvent) {
   }

   public void mouseEntered(MouseEvent mouseEvent) {
      JButton button = (JButton)mouseEvent.getSource();
      button.setForeground(Color.BLUE);
      button.setBorder(new LineBorder(Color.BLUE));
   }

   public void mouseExited(MouseEvent mouseEvent) {
      JButton button = (JButton)mouseEvent.getSource();
      button.setBorder(new LineBorder(Orange));
      button.setForeground(Orange);
   }

   protected void paintComponent(Graphics graphicPainter) {
      super.paintComponent(graphicPainter);
      graphicPainter.drawImage(backgroundImage.getImage(), 0, 0, this.getWidth(), this.getHeight(), this);
      graphicPainter.setColor(BlackBG);
      graphicPainter.fillRect(0, 0, this.getWidth(), this.getHeight());
   }
}
