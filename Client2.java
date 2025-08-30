package StreetFighter;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.ImageObserver;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

class Client2 extends JPanel implements KeyListener, MouseListener {
   private Socket clientSocket;
   private ObjectInputStream commandReader;
   private ObjectOutputStream commandWriter;
   private final ImageIcon mapImage = new ImageIcon("StreetFighter.Menus\\Resources\\Images\\map.gif");
   public static final Color BlackBG = new Color(0, 0, 0, 175);
   private final Player player1;
   private final Player player2;
   private final Player extraPlayer;
   private boolean win;
   private boolean gameEnd;
   private int endGameFrames;
   private GameState clientState;
   private GameState lastState;

   public Client2() {
      try {
         this.clientSocket = new Socket("10.0.0.130", 1234);
         this.commandWriter = new ObjectOutputStream(this.clientSocket.getOutputStream());
         this.commandReader = new ObjectInputStream(this.clientSocket.getInputStream());
      } catch (Exception var2) {
         System.out.println("Error setting up socket");
      }

      this.player1 = new Player("ninja", 100, "right");
      this.player2 = new Player("fighter", 800, "left");
      this.extraPlayer = new Player("", 0, "");
      this.clientState = new GameState(this.player1, this.player2);
      this.lastState = new GameState(this.extraPlayer, this.extraPlayer);
      this.serverListener();
      this.sendMessage();
      this.setFocusable(true);
      this.setFocusTraversalKeysEnabled(false);
      this.addMouseListener(this);
      this.addKeyListener(this);
      this.player1.LoadImages(new Movement(this.player1.getCharacter()));
      this.player2.LoadImages(new Movement(this.player2.getCharacter()));
      Timer animationTimer = new Timer(80, (e) -> {
         this.repaint();
      });
      animationTimer.start();
   }

   public void sendMessage() {
      (new Thread(() -> {
         while(true) {
            try {
               if (this.clientSocket.isConnected()) {
                  if (!this.clientState.equals(this.lastState)) {
                     this.clientState = new GameState(this.player1, this.player2);
                     this.commandWriter.reset();
                     this.commandWriter.writeObject(this.clientState);
                     this.commandWriter.flush();
                     this.lastState = new GameState(this.player1, this.player2);
                     System.out.println("sent");
                  }

                  Thread.sleep(10L);
                  continue;
               }
            } catch (InterruptedException | IOException var2) {
               System.out.println("Error sending message");
            }

            return;
         }
      })).start();
   }

   public void serverListener() {
      (new Thread(() -> {
         while(this.clientSocket.isConnected()) {
            try {
               Object serverMessage = this.commandReader.readObject();
               if (serverMessage instanceof GameState) {
                  this.clientState = (GameState)serverMessage;
                  System.out.println(this.clientState);
                  this.player1.update(this.clientState.getPlayer1());
                  this.player2.update(this.clientState.getPlayer2());
                  System.out.println("Received");
                  if (this.player1.getHealth() <= 0 && !this.gameEnd) {
                     this.gameEnd(false);
                  } else if (this.player2.getHealth() <= 0 && !this.gameEnd) {
                     this.gameEnd(true);
                  }
               }
            } catch (ClassNotFoundException | IOException var2) {
               System.out.println("Error receiving message");
            }
         }

      })).start();
   }

   public void keyTyped(KeyEvent key) {
   }

   public void keyPressed(KeyEvent key) {
      int code = key.getKeyCode();
      switch(code) {
      case 32:
         this.player2.setJump();
         break;
      case 65:
         this.player2.setLeftRun();
         break;
      case 68:
         this.player2.setRightRun();
         break;
      case 69:
         this.player2.setHeavyAttackCharge(true);
         break;
      default:
         this.player2.setIdle();
      }

   }

   public void keyReleased(KeyEvent key) {
      int code = key.getKeyCode();
      switch(code) {
      case 65:
         this.player2.setLeftRunning(false);
         this.clientState.getPlayer1().setLeftRunning(false);
         break;
      case 66:
      case 67:
      default:
         this.player2.setIdle();
         break;
      case 68:
         this.player2.setRightRunning(false);
         this.clientState.getPlayer1().setRightRunning(false);
         break;
      case 69:
         this.player2.setHeavyAttackCharge(false);
      }

      this.player2.setIdle();
   }

   public void mouseClicked(MouseEvent button) {
   }

   public void mousePressed(MouseEvent button) {
      int code = button.getButton();
      switch(code) {
      case 1:
         if (this.player2.getPauseFrames() <= 0 && this.player2.getHeavyAttackStatus()) {
            this.player2.setHeavyAttack();
         } else if (this.player2.getPauseFrames() <= 0) {
            this.player2.setBasicAttack();
         }
         break;
      case 3:
         this.player2.setBlock();
      }

   }

   public void mouseReleased(MouseEvent button) {
      if (button.getButton() == 3) {
         this.player2.setBlocking(false);
         this.player2.setIdle();
         this.player2.setActable(true);
      }

   }

   public void mouseEntered(MouseEvent button) {
   }

   public void mouseExited(MouseEvent button) {
   }

   public void gameEnd(boolean winner) {
      this.win = winner;
      this.gameEnd = true;
      this.endGameFrames = 100;
   }

   protected void paintComponent(Graphics graphics) {
      super.paintComponent(graphics);
      graphics.drawImage(this.mapImage.getImage(), 0, 0, this.getWidth(), this.getHeight(), (ImageObserver)null);
      this.player1.act(this.player2);
      this.player2.act(this.player1);
      this.player1.drawFrame(graphics);
      this.player2.drawFrame(graphics);
      if (this.gameEnd) {
         --this.endGameFrames;
         graphics.setColor(BlackBG);
         graphics.fillRect(0, 0, this.getWidth(), this.getHeight());

         Font titleFont;
         try {
            titleFont = Font.createFont(0, new File("StreetFighter.Menus\\Resources\\Fonts\\Brush King.otf"));
         } catch (IOException | FontFormatException var4) {
            titleFont = new Font("Sans Serif", 0, 50);
         }

         JLabel winLabel = new JLabel("", 0);
         winLabel.setFont(titleFont.deriveFont(0, 50.0F));
         winLabel.setBounds(0, 0, this.getWidth(), this.getHeight());
         winLabel.setOpaque(false);
         if (this.win) {
            winLabel.setForeground(new Color(25, 247, 0));
            winLabel.setText("You Win!");
            this.add(winLabel);
         } else {
            winLabel.setForeground(new Color(247, 0, 0));
            winLabel.setText("You Lose!");
            this.add(winLabel);
         }

         if (this.endGameFrames == 0) {
            System.exit(0);
         }
      }

   }
}
