package StreetFighter;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

class Menu2 extends JPanel implements MouseListener {
   public static final JButton startBtn = new JButton("Start");
   public static final JButton instructionsBtn = new JButton("Instructions");
   public static final JButton exitBtn = new JButton("Exit");
   public static final Color BlackBG = new Color(0, 0, 0, 175);
   public static final Color Orange = new Color(255, 165, 0);
   private static final ImageIcon backgroundImage = new ImageIcon("StreetFighter.Menus\\Resources\\Images\\StreetFighter_MenuBG.gif");
   private static Clip music;

   public Menu2() {
      this.setSize(new Dimension(1000, 600));
      this.setLayout(new GridBagLayout());
      this.setOpaque(false);
      this.playMusic();
      GridBagConstraints gbc = new GridBagConstraints();
      gbc.insets = new Insets(100, 0, 50, 0);
      this.GBConstraints(gbc, 0, 0, 2, 0.1D);
      gbc.anchor = 11;

      Font titleFont;
      try {
         titleFont = Font.createFont(0, new File("StreetFighter.Menus\\Resources\\Fonts\\Brush King.otf"));
      } catch (IOException | FontFormatException var12) {
         titleFont = new Font("Sans Serif", 0, 50);
      }

      JLabel title = new JLabel(" STREET FIGHTER ");
      title.setFont(titleFont.deriveFont(0, 50.0F));
      title.setForeground(new Color(247, 62, 0));
      title.setBackground(BlackBG);
      title.setOpaque(true);
      this.add(title, gbc);
      JButton[] btnList = new JButton[]{instructionsBtn, startBtn, exitBtn};
      JPanel btnPanel = new JPanel(new FlowLayout(1, 40, 10));

      Font btnFont;
      try {
         btnFont = Font.createFont(0, new File("StreetFighter.Menus\\Resources\\Fonts\\ka1.ttf"));
      } catch (IOException | FontFormatException var11) {
         btnFont = new Font("Sans Serif", 0, 10);
      }

      JButton[] var7 = btnList;
      int var8 = btnList.length;

      for(int var9 = 0; var9 < var8; ++var9) {
         JButton btn = var7[var9];
         btn.setPreferredSize(new Dimension(135, 45));
         btn.setBorder(new LineBorder(Orange));
         btn.setBackground(BlackBG);
         btn.setFont(btnFont.deriveFont(0, 20.0F));
         btn.setForeground(Orange);
         btn.addMouseListener(this);
      }

      instructionsBtn.setPreferredSize(new Dimension(225, 45));
      startBtn.setPreferredSize(new Dimension(250, 60));
      btnPanel.add(instructionsBtn);
      btnPanel.add(startBtn);
      btnPanel.add(exitBtn);
      gbc.insets = new Insets(0, 0, 0, 0);
      this.GBConstraints(gbc, 0, 1, 1, 0.5D);
      btnPanel.setOpaque(false);
      this.add(btnPanel, gbc);
   }

   public void mouseClicked(MouseEvent mouseEvent) {
      JButton button = (JButton)mouseEvent.getSource();
      String var3 = button.getText();
      byte var4 = -1;
      switch(var3.hashCode()) {
      case 2174270:
         if (var3.equals("Exit")) {
            var4 = 2;
         }
         break;
      case 80204866:
         if (var3.equals("Start")) {
            var4 = 0;
         }
         break;
      case 921696709:
         if (var3.equals("Instructions")) {
            var4 = 1;
         }
      }

      switch(var4) {
      case 0:
         System.out.println("Start");
         StreetFighter2.gamePanels.next(StreetFighter2.container);
         StreetFighter2.gamePanels.next(StreetFighter2.container);
         break;
      case 1:
         System.out.println("Instructions");
         StreetFighter2.gamePanels.next(StreetFighter2.container);
         break;
      case 2:
         System.exit(0);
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

   public void GBConstraints(GridBagConstraints gbc, int gridx, int gridy, int gridwidth, double weighty) {
      gbc.gridx = gridx;
      gbc.gridy = gridy;
      gbc.gridwidth = gridwidth;
      gbc.weighty = weighty;
   }

   private void playMusic() {
      (new Thread(() -> {
         try {
            File audioFile = new File("StreetFighter.Menus\\Resources\\mainTheme.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            music = AudioSystem.getClip();
            music.open(audioStream);
            music.start();
            music.loop(-1);
         } catch (IOException | LineUnavailableException | UnsupportedAudioFileException var2) {
            throw new RuntimeException(var2);
         }
      })).start();
   }

   protected void paintComponent(Graphics graphicPainter) {
      super.paintComponent(graphicPainter);
      graphicPainter.drawImage(backgroundImage.getImage(), 0, 0, this.getWidth(), this.getHeight(), this);
   }
}
