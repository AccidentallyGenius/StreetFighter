package StreetFighter;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import javax.imageio.ImageIO;

public class Movement {
   private int width;
   private int height;
   private BufferedImage image;
   private BufferedImage idleSequence;
   private int idleCount;
   private BufferedImage runSequence;
   private int runCount;
   private BufferedImage jumpSequence;
   private int jumpCount;
   private BufferedImage blockSequence;
   private int blockCount;
   private BufferedImage damagedSequence;
   private int damagedCount;
   private BufferedImage attack1Sequence;
   private BufferedImage attack2Sequence;
   private int basicAttackCount;
   private BufferedImage heavyAttackSequence;
   private int heavyAttackCount;
   private BufferedImage deathSequence;
   private int deathCount;
   private ArrayList<ArrayList<BufferedImage>> actionAnimations = new ArrayList();

   public Movement(String character) {
      for(int i = 0; i < 9; ++i) {
         this.actionAnimations.add(new ArrayList());
      }

      this.idleCount = 0;
      this.runCount = 0;
      this.jumpCount = 0;
      this.blockCount = 0;
      this.damagedCount = 0;
      this.basicAttackCount = 0;
      this.heavyAttackCount = 0;
      if (character.equals("ninja")) {
         try {
            this.idleSequence = ImageIO.read(new File("Characters/Ninja/ninjaIdleSequence.png"));
            this.runSequence = ImageIO.read(new File("Characters/Ninja/ninjaRunSequence.png"));
            this.jumpSequence = ImageIO.read(new File("Characters/Ninja/ninjaJumpSequence.png"));
            this.blockSequence = ImageIO.read(new File("Characters/Ninja/ninjaBlockSequence.png"));
            this.damagedSequence = ImageIO.read(new File("Characters/Ninja/ninjaDamagedSequence.png"));
            this.attack1Sequence = ImageIO.read(new File("Characters/Ninja/ninjaAttack1Sequence.png"));
            this.attack2Sequence = ImageIO.read(new File("Characters/Ninja/ninjaAttack2Sequence.png"));
            this.heavyAttackSequence = ImageIO.read(new File("Characters/Ninja/ninjaHeavyAttackSequence.png"));
            this.deathSequence = ImageIO.read(new File("StreetFighter.Characters\\Ninja/ninjaDeadSequence.png"));
         } catch (Exception var4) {
            System.out.print("One or more image files not found.");
         }

         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(1286, 0, 73, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(6, 0, 73, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(262, 0, 73, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(516, 0, 75, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(774, 0, 73, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(1030, 0, 73, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(1662, 0, 115, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(0, 0, 114, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(237, 0, 115, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(475, 0, 114, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(712, 0, 115, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(950, 0, 114, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(1187, 0, 115, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(1425, 0, 114, 166));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(2266, 0, 104, 168));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(2, 0, 90, 168));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(254, 0, 108, 168));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(506, 0, 106, 168));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(776, 0, 94, 168));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(1032, 0, 60, 168));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(1292, 0, 55, 168));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(1546, 0, 56, 168));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(1798, 0, 72, 168));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(2050, 0, 65, 168));
         ((ArrayList)this.actionAnimations.get(3)).add(this.blockSequence.getSubimage(772, 0, 141, 166));
         ((ArrayList)this.actionAnimations.get(3)).add(this.blockSequence.getSubimage(4, 0, 141, 166));
         ((ArrayList)this.actionAnimations.get(3)).add(this.blockSequence.getSubimage(260, 0, 141, 166));
         ((ArrayList)this.actionAnimations.get(3)).add(this.blockSequence.getSubimage(516, 0, 141, 166));
         ((ArrayList)this.actionAnimations.get(4)).add(this.damagedSequence.getSubimage(257, 0, 71, 166));
         ((ArrayList)this.actionAnimations.get(4)).add(this.damagedSequence.getSubimage(1, 0, 73, 166));
         ((ArrayList)this.actionAnimations.get(4)).add(this.damagedSequence.getSubimage(257, 0, 71, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(461, 0, 133, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(1, 0, 97, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(1, 0, 97, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(213, 0, 123, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(461, 0, 133, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(806, 0, 101, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(3, 0, 106, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(277, 0, 88, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(277, 0, 88, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(550, 0, 112, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(1021, 0, 101, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(1, 0, 75, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(1, 0, 75, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(236, 0, 90, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(236, 0, 90, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(479, 0, 97, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(479, 0, 97, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(765, 0, 151, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(765, 0, 151, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(1021, 0, 101, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(2, 0, 73, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(2, 0, 73, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(2, 0, 73, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(256, 0, 77, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(256, 0, 77, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(256, 0, 77, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(514, 0, 99, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(514, 0, 99, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(514, 0, 99, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(768, 0, 165, 166));
      } else if (character.equals("fighter")) {
         try {
            this.idleSequence = ImageIO.read(new File("Characters/Fighter/fighterIdleSequence.png"));
            this.runSequence = ImageIO.read(new File("Characters/Fighter/fighterRunSequence.png"));
            this.jumpSequence = ImageIO.read(new File("Characters/Fighter/fighterJumpSequence.png"));
            this.blockSequence = ImageIO.read(new File("Characters/Fighter/fighterBlockSequence.png"));
            this.damagedSequence = ImageIO.read(new File("Characters/Fighter/fighterDamagedSequence.png"));
            this.attack1Sequence = ImageIO.read(new File("Characters/Fighter/fighterAttack1Sequence.png"));
            this.attack2Sequence = ImageIO.read(new File("Characters/Fighter/fighterAttack2Sequence.png"));
            this.heavyAttackSequence = ImageIO.read(new File("Characters/Fighter/fighterHeavyAttackSequence.png"));
            this.deathSequence = ImageIO.read(new File("Characters/Fighter/fighterDeadSequence.png"));
         } catch (Exception var3) {
            System.out.print("One or more image files not found.");
         }

         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(1286, 0, 63, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(6, 0, 63, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(262, 0, 63, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(516, 0, 65, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(770, 0, 67, 166));
         ((ArrayList)this.actionAnimations.get(0)).add(this.idleSequence.getSubimage(1028, 0, 65, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(1685, 0, 74, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(2, 0, 77, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(233, 0, 95, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(465, 0, 100, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(730, 0, 72, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(965, 0, 64, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(1189, 0, 85, 166));
         ((ArrayList)this.actionAnimations.get(1)).add(this.runSequence.getSubimage(1417, 0, 109, 166));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(2330, 0, 67, 171));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(2, 0, 81, 171));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(252, 0, 83, 171));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(496, 0, 97, 171));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(762, 0, 89, 171));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(1026, 0, 81, 171));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(1286, 0, 87, 171));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(1550, 0, 71, 171));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(1818, 0, 61, 171));
         ((ArrayList)this.actionAnimations.get(2)).add(this.jumpSequence.getSubimage(2074, 0, 69, 171));
         ((ArrayList)this.actionAnimations.get(3)).add(this.blockSequence.getSubimage(257, 0, 93, 166));
         ((ArrayList)this.actionAnimations.get(3)).add(this.blockSequence.getSubimage(1, 0, 93, 166));
         ((ArrayList)this.actionAnimations.get(3)).add(this.blockSequence.getSubimage(1, 0, 93, 166));
         ((ArrayList)this.actionAnimations.get(3)).add(this.blockSequence.getSubimage(257, 0, 93, 166));
         ((ArrayList)this.actionAnimations.get(4)).add(this.damagedSequence.getSubimage(514, 0, 79, 166));
         ((ArrayList)this.actionAnimations.get(4)).add(this.damagedSequence.getSubimage(0, 0, 81, 166));
         ((ArrayList)this.actionAnimations.get(4)).add(this.damagedSequence.getSubimage(256, 0, 81, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(772, 0, 117, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(2, 0, 75, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(258, 0, 77, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(516, 0, 109, 166));
         ((ArrayList)this.actionAnimations.get(5)).add(this.attack1Sequence.getSubimage(772, 0, 117, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(514, 0, 117, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(2, 0, 103, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(2, 0, 103, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(258, 0, 111, 166));
         ((ArrayList)this.actionAnimations.get(6)).add(this.attack2Sequence.getSubimage(258, 0, 111, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(778, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(2, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(2, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(288, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(288, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(288, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(534, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(534, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(534, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(7)).add(this.heavyAttackSequence.getSubimage(778, 0, 113, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(1, 0, 85, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(1, 0, 85, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(1, 0, 85, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(1, 0, 85, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(1, 0, 85, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(257, 0, 77, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(257, 0, 77, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(257, 0, 77, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(257, 0, 77, 166));
         ((ArrayList)this.actionAnimations.get(8)).add(this.deathSequence.getSubimage(511, 0, 150, 166));
      }

   }

   public int getImageWidth() {
      return this.width;
   }

   public int getImageHeight() {
      return this.height;
   }

   public ArrayList<ArrayList<BufferedImage>> getAnimations() {
      return this.actionAnimations;
   }

   public BufferedImage nextIdle() {
      this.idleCount = (this.idleCount + 1) % ((ArrayList)this.actionAnimations.get(0)).size();
      this.image = (BufferedImage)((ArrayList)this.actionAnimations.get(0)).get(this.idleCount);
      this.width = this.image.getWidth();
      this.height = this.image.getHeight();
      return this.image;
   }

   public BufferedImage nextRun() {
      this.runCount = (this.runCount + 1) % ((ArrayList)this.actionAnimations.get(1)).size();
      this.image = (BufferedImage)((ArrayList)this.actionAnimations.get(1)).get(this.runCount);
      this.width = this.image.getWidth();
      this.height = this.image.getHeight();
      return this.image;
   }

   public BufferedImage nextJump() {
      this.jumpCount = (this.jumpCount + 1) % ((ArrayList)this.actionAnimations.get(2)).size();
      this.image = (BufferedImage)((ArrayList)this.actionAnimations.get(2)).get(this.jumpCount);
      this.width = this.image.getWidth();
      this.height = this.image.getHeight();
      return this.image;
   }

   public BufferedImage nextBlock() {
      this.blockCount = (this.blockCount + 1) % ((ArrayList)this.actionAnimations.get(3)).size();
      this.image = (BufferedImage)((ArrayList)this.actionAnimations.get(3)).get(this.blockCount);
      this.width = this.image.getWidth();
      this.height = this.image.getHeight();
      return this.image;
   }

   public BufferedImage nextDamaged() {
      this.damagedCount = (this.damagedCount + 1) % ((ArrayList)this.actionAnimations.get(4)).size();
      this.image = (BufferedImage)((ArrayList)this.actionAnimations.get(4)).get(this.damagedCount);
      this.width = this.image.getWidth();
      this.height = this.image.getHeight();
      return this.image;
   }

   public BufferedImage nextAttack1() {
      this.basicAttackCount = (this.basicAttackCount + 1) % ((ArrayList)this.actionAnimations.get(5)).size();
      this.image = (BufferedImage)((ArrayList)this.actionAnimations.get(5)).get(this.basicAttackCount);
      this.width = this.image.getWidth();
      this.height = this.image.getHeight();
      return this.image;
   }

   public BufferedImage nextAttack2() {
      this.basicAttackCount = (this.basicAttackCount + 1) % ((ArrayList)this.actionAnimations.get(6)).size();
      this.image = (BufferedImage)((ArrayList)this.actionAnimations.get(6)).get(this.basicAttackCount);
      this.width = this.image.getWidth();
      this.height = this.image.getHeight();
      return this.image;
   }

   public BufferedImage nextHeavyAttack() {
      this.heavyAttackCount = (this.heavyAttackCount + 1) % ((ArrayList)this.actionAnimations.get(7)).size();
      this.image = (BufferedImage)((ArrayList)this.actionAnimations.get(7)).get(this.heavyAttackCount);
      this.width = this.image.getWidth();
      this.height = this.image.getHeight();
      return this.image;
   }

   public BufferedImage nextDead() {
      if (this.deathCount < ((ArrayList)this.actionAnimations.get(8)).size() - 1) {
         ++this.deathCount;
      }

      this.image = (BufferedImage)((ArrayList)this.actionAnimations.get(8)).get(this.deathCount);
      this.width = this.image.getWidth();
      this.height = this.image.getHeight();
      return this.image;
   }
}
