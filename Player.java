package StreetFighter;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.Serializable;
import java.util.ArrayList;

public class Player implements Serializable {
   private static final long serialVersionUID = 1L;
   private final String character;
   private String defaultDirection;
   private int xPosition;
   private int yPosition;
   private static final int defaultYPosition = 350;
   private int xVelocity;
   private int yVelocity;
   private int health;
   private boolean idle;
   private boolean left;
   private boolean right;
   private boolean leftRunning;
   private boolean rightRunning;
   private boolean jump;
   private int jumpFrames;
   private boolean block;
   private boolean damaged;
   private int damagedFrames;
   private boolean attack1;
   private boolean attack2;
   private int basicAttackFrames;
   private int basicAttackXHitbox;
   private int basicAttackYHitbox;
   private boolean heavyAttack;
   private boolean heavyAttackOverride;
   private int heavyAttackFrames;
   private int heavyAttackXHitbox;
   private int heavyAttackYHitbox;
   private boolean leftKnockBack;
   private boolean rightKnockBack;
   private int knockBackFrames;
   private boolean dead;
   private int pauseFrames;
   private boolean canAct;
   private transient Movement images;

   public Player(String theCharacter, int theX, String startingPosition) {
      this.character = theCharacter;
      this.xPosition = theX;
      this.yPosition = 350;
      this.health = 100;
      if (startingPosition.equals("left")) {
         this.defaultDirection = "left";
         this.left = true;
      } else if (startingPosition.equals("right")) {
         this.defaultDirection = "right";
         this.right = true;
      }

      this.setIdle();
      this.setActable(true);
   }

   public void LoadImages(Movement theImages) {
      this.images = theImages;
   }

   public Movement getImages() {
      return this.images;
   }

   public String getCharacter() {
      return this.character;
   }

   public int getHealth() {
      return this.health;
   }

   public int getXPosition() {
      return this.xPosition;
   }

   public int getYPosition() {
      return this.yPosition;
   }

   public boolean getLeft() {
      return this.left;
   }

   public boolean getRight() {
      return this.right;
   }

   public boolean getBlockStatus() {
      return this.block;
   }

   public boolean getHeavyAttackStatus() {
      return this.heavyAttackOverride;
   }

   public int getPauseFrames() {
      return this.pauseFrames;
   }

   public void setLeftRunning(boolean isLeftRunning) {
      this.leftRunning = isLeftRunning;
   }

   public void setRightRunning(boolean isRightRunning) {
      this.rightRunning = isRightRunning;
   }

   public void setBlocking(boolean isBlocking) {
      this.block = isBlocking;
   }

   public void setActable(boolean actable) {
      this.canAct = actable;
   }

   public void setIdle() {
      if (!this.dead) {
         this.idle = true;
         if (!this.leftRunning && !this.rightRunning) {
            this.xVelocity = 0;
         }
      }

   }

   public void setLeftRun() {
      if (!this.block && !this.damaged && !this.dead) {
         this.left = true;
         this.leftRunning = true;
         this.right = false;
         this.rightRunning = false;
         this.idle = false;
         if (this.character.equals("ninja")) {
            this.xVelocity = -30;
         } else {
            this.xVelocity = -25;
         }
      }

   }

   public void setRightRun() {
      if (!this.block && !this.damaged && !this.dead) {
         this.right = true;
         this.rightRunning = true;
         this.left = false;
         this.leftRunning = false;
         this.idle = false;
         if (this.character.equals("ninja")) {
            this.xVelocity = 30;
         } else {
            this.xVelocity = 25;
         }
      }

   }

   public void setJump() {
      if (this.canAct && !this.dead) {
         this.jump = true;
         this.idle = false;
         this.block = false;
         this.canAct = false;
         this.jumpFrames = ((ArrayList)this.images.getAnimations().get(2)).size() + 1;
         this.yVelocity = -30;
      }

   }

   public void setBlock() {
      if (this.canAct && this.idle && !this.jump && !this.dead) {
         this.block = true;
         this.idle = false;
         this.jump = false;
         this.canAct = false;
         this.xVelocity = 0;
         this.yVelocity = 0;
      }

   }

   public void setDamaged(int damage) {
      if (!this.damaged && !this.dead) {
         this.damaged = true;
         this.idle = false;
         this.leftRunning = false;
         this.rightRunning = false;
         this.block = false;
         this.attack1 = false;
         this.heavyAttack = false;
         this.heavyAttackOverride = false;
         this.canAct = false;
         this.damagedFrames = ((ArrayList)this.images.getAnimations().get(4)).size() + 1;
         this.xVelocity = 0;
         this.health -= damage;
      }

   }

   public void setBasicAttack() {
      if (this.canAct && !this.dead) {
         int attack = (int)(Math.random() * 2.0D);
         if (attack == 0) {
            this.attack1 = true;
         } else if (attack == 1) {
            this.attack2 = true;
         }

         this.idle = false;
         this.leftRunning = false;
         this.rightRunning = false;
         this.canAct = false;
         this.basicAttackFrames = ((ArrayList)this.images.getAnimations().get(5)).size() + 1;
         this.pauseFrames = 15;
      }

   }

   public void setHeavyAttackCharge(boolean isChargingHeavyAttack) {
      this.heavyAttackOverride = isChargingHeavyAttack;
   }

   public void setHeavyAttack() {
      if (this.canAct && !this.dead) {
         this.heavyAttack = true;
         this.idle = false;
         this.leftRunning = false;
         this.rightRunning = false;
         this.canAct = false;
         this.heavyAttackFrames = ((ArrayList)this.images.getAnimations().get(7)).size() + 1;
         this.pauseFrames = 15;
      }

   }

   public void knockBack(Player enemy) {
      if (this.knockBackFrames == 0) {
         if (enemy.getLeft()) {
            this.leftKnockBack = true;
            this.knockBackFrames = 5;
         } else if (enemy.getRight()) {
            this.rightKnockBack = true;
            this.knockBackFrames = 5;
         }
      }

   }

   public void setDeath(Player enemy) {
      if (!this.dead) {
         this.knockBack(enemy);
         this.dead = true;
      }

   }

   public void act(Player enemy) {
      --this.pauseFrames;
      if (this.jump) {
         if (this.jumpFrames < 9) {
            if (this.jumpFrames <= 8 && this.jumpFrames > 6) {
               this.yPosition += 3 * this.yVelocity;
            } else {
               this.yPosition -= this.yVelocity;
            }
         }

         --this.jumpFrames;
         if (this.jumpFrames == 0) {
            this.yVelocity = 0;
            this.yPosition = 350;
            this.jump = false;
            this.canAct = true;
            this.setIdle();
         }
      }

      if (this.damaged) {
         --this.damagedFrames;
         if (this.damagedFrames == 0) {
            this.damaged = false;
            this.canAct = true;
            this.setIdle();
         }
      }

      if (this.leftKnockBack || this.rightKnockBack) {
         --this.knockBackFrames;
         if (this.leftKnockBack) {
            this.xVelocity = -25;
         } else if (this.rightKnockBack) {
            this.xVelocity = 25;
         }

         if (this.knockBackFrames == 0) {
            this.leftKnockBack = false;
            this.rightKnockBack = false;
            this.xVelocity = 0;
         }
      }

      if (this.attack1 || this.attack2) {
         --this.basicAttackFrames;
         if (this.left) {
            if (this.character.equals("ninja")) {
               this.basicAttackXHitbox = this.xPosition;
               this.basicAttackYHitbox = this.yPosition + 85;
            } else if (this.character.equals("fighter")) {
               this.basicAttackXHitbox = this.xPosition;
               this.basicAttackYHitbox = this.yPosition + 60;
            }

            if (this.basicAttackXHitbox >= enemy.getXPosition() && this.basicAttackXHitbox <= enemy.getXPosition() + 70 && this.basicAttackYHitbox >= enemy.getYPosition() && this.basicAttackYHitbox <= enemy.getYPosition() + 165 && this.basicAttackFrames >= 1 && this.basicAttackFrames <= 3 && (!enemy.getBlockStatus() || enemy.getLeft())) {
               if (this.character.equals("fighter")) {
                  enemy.setDamaged(10);
               } else {
                  enemy.setDamaged(8);
               }
            }
         } else if (this.right) {
            if (this.character.equals("ninja")) {
               this.basicAttackXHitbox = this.xPosition + 100;
               this.basicAttackYHitbox = this.yPosition + 85;
            } else if (this.character.equals("fighter")) {
               this.basicAttackXHitbox = this.xPosition + 105;
               this.basicAttackYHitbox = this.yPosition + 60;
            }

            if (this.basicAttackXHitbox >= enemy.getXPosition() && this.basicAttackXHitbox <= enemy.getXPosition() + 70 && this.basicAttackYHitbox >= enemy.getYPosition() && this.basicAttackYHitbox <= enemy.getYPosition() + 165 && this.basicAttackFrames >= 1 && this.basicAttackFrames <= 3 && (!enemy.getBlockStatus() || enemy.getRight())) {
               if (this.character.equals("fighter")) {
                  enemy.setDamaged(10);
               } else {
                  enemy.setDamaged(8);
               }
            }
         }

         if (this.basicAttackFrames == 0) {
            this.attack1 = false;
            this.attack2 = false;
            this.canAct = true;
            this.setIdle();
         }
      }

      if (this.heavyAttack) {
         --this.heavyAttackFrames;
         if (this.left) {
            if (this.character.equals("ninja")) {
               this.heavyAttackXHitbox = this.xPosition;
               this.heavyAttackYHitbox = this.yPosition + 80;
            } else if (this.character.equals("fighter")) {
               this.heavyAttackXHitbox = this.xPosition;
               this.heavyAttackYHitbox = this.yPosition + 75;
            }

            if (this.heavyAttackXHitbox >= enemy.getXPosition() && this.heavyAttackXHitbox <= enemy.getXPosition() + 70 && this.heavyAttackYHitbox >= enemy.getYPosition() && this.heavyAttackYHitbox <= enemy.getYPosition() + 165 && this.heavyAttackFrames >= 1 && this.heavyAttackFrames <= 3 && (!enemy.getBlockStatus() || enemy.getLeft())) {
               if (this.character.equals("fighter")) {
                  enemy.setDamaged(15);
               } else {
                  enemy.setDamaged(12);
               }

               enemy.knockBack(this);
            }
         } else if (this.right) {
            if (this.character.equals("ninja")) {
               this.heavyAttackXHitbox = this.xPosition + 100;
               this.heavyAttackYHitbox = this.yPosition + 80;
            } else if (this.character.equals("fighter")) {
               this.heavyAttackXHitbox = this.xPosition + 100;
               this.heavyAttackYHitbox = this.yPosition + 75;
            }

            if (this.heavyAttackXHitbox >= enemy.getXPosition() && this.heavyAttackXHitbox <= enemy.getXPosition() + 70 && this.heavyAttackYHitbox >= enemy.getYPosition() && this.heavyAttackYHitbox <= enemy.getYPosition() + 165 && this.heavyAttackFrames >= 1 && this.heavyAttackFrames <= 3 && (!enemy.getBlockStatus() || enemy.getRight())) {
               if (this.character.equals("fighter")) {
                  enemy.setDamaged(15);
               } else {
                  enemy.setDamaged(12);
               }

               enemy.knockBack(this);
            }
         }

         if (this.heavyAttackFrames == 0) {
            this.heavyAttackOverride = false;
            this.heavyAttack = false;
            this.canAct = true;
            this.setIdle();
         }
      }

      if (this.health <= 0 && !this.dead) {
         this.setDeath(enemy);
      }

      if (!this.leftKnockBack && !this.rightKnockBack) {
         if (this.left && this.xPosition >= 30) {
            this.xPosition += this.xVelocity;
         } else if (this.right && this.xPosition <= 850) {
            this.xPosition += this.xVelocity;
         }
      } else if (this.xPosition >= 30 && this.xPosition <= 850) {
         this.xPosition += this.xVelocity;
      }

   }

   public void drawFrame(Graphics g) {
      BufferedImage image = null;
      if (this.damaged) {
         image = this.images.nextDamaged();
      } else if (this.dead) {
         image = this.images.nextDead();
      } else if (this.attack1) {
         image = this.images.nextAttack1();
      } else if (this.attack2) {
         image = this.images.nextAttack2();
      } else if (this.heavyAttack) {
         image = this.images.nextHeavyAttack();
      } else if (this.jump) {
         image = this.images.nextJump();
      } else if (this.block) {
         image = this.images.nextBlock();
      } else if (!this.leftRunning && !this.rightRunning) {
         if (this.idle) {
            image = this.images.nextIdle();
         }
      } else {
         image = this.images.nextRun();
      }

      if (this.left) {
         g.drawImage(image, this.xPosition + this.images.getImageWidth(), this.yPosition, -this.images.getImageWidth(), this.images.getImageHeight(), (ImageObserver)null);
      } else if (this.right) {
         g.drawImage(image, this.xPosition, this.yPosition, this.images.getImageWidth(), this.images.getImageHeight(), (ImageObserver)null);
      }

      if (this.defaultDirection.equals("left")) {
         g.setColor(Color.red);
         g.fillRect(750, 50, 200, 35);
         g.setColor(Color.green);
         g.fillRect(750, 50, this.health * 2, 35);
      } else if (this.defaultDirection.equals("right")) {
         g.setColor(Color.red);
         g.fillRect(50, 50, 200, 35);
         g.setColor(Color.green);
         g.fillRect(50, 50, this.health * 2, 35);
      }

   }

   public String toString() {
      String var10000 = this.character;
      return "Player{character=" + var10000 + ", xPosition=" + this.xPosition + ", yPosition=" + this.yPosition + ", defaultYPosition=350, xVelocity=" + this.xVelocity + ", yVelocity=" + this.yVelocity + ", health=" + this.health + ", idle=" + this.idle + ", left=" + this.left + ", right=" + this.right + ", leftRunning=" + this.leftRunning + ", rightRunning=" + this.rightRunning + ", jump=" + this.jump + ", jumpFrames=" + this.jumpFrames + ", block=" + this.block + ", damaged=" + this.damaged + ", damagedFrames=" + this.damagedFrames + ", attack1=" + this.attack1 + ", attack2=" + this.attack2 + ", basicAttackFrames=" + this.basicAttackFrames + ", basicAttackXHitbox=" + this.basicAttackXHitbox + ", basicAttackYHitbox=" + this.basicAttackYHitbox + ", heavyAttack=" + this.heavyAttack + ", heavyAttackOverride=" + this.heavyAttackOverride + ", heavyAttackFrames=" + this.heavyAttackFrames + ", heavyAttackXHitbox=" + this.heavyAttackXHitbox + ", heavyAttackYHitbox=" + this.heavyAttackYHitbox + ", leftKnockBack=" + this.leftKnockBack + ", rightKnockBack=" + this.rightKnockBack + ", knockBackFrames=" + this.knockBackFrames + ", pauseFrames=" + this.pauseFrames + ", canAct=" + this.canAct + ", dead=" + this.dead + ", images=" + String.valueOf(this.images) + "}";
   }

   public boolean equals(Player player) {
      return this.xPosition == player.xPosition && this.yPosition == player.yPosition && 350 == 350 && this.xVelocity == player.xVelocity && this.yVelocity == player.yVelocity && this.health == player.health && this.idle == player.idle && this.left == player.left && this.right == player.right && this.leftRunning == player.leftRunning && this.rightRunning == player.rightRunning && this.jump == player.jump && this.jumpFrames == player.jumpFrames && this.block == player.block && this.damaged == player.damaged && this.damagedFrames == player.damagedFrames && this.attack1 == player.attack1 && this.attack2 == player.attack2 && this.basicAttackFrames == player.basicAttackFrames && this.basicAttackXHitbox == player.basicAttackXHitbox && this.basicAttackYHitbox == player.basicAttackYHitbox && this.heavyAttack == player.heavyAttack && this.heavyAttackOverride == player.heavyAttackOverride && this.heavyAttackFrames == player.heavyAttackFrames && this.heavyAttackXHitbox == player.heavyAttackXHitbox && this.heavyAttackYHitbox == player.heavyAttackYHitbox && this.leftKnockBack == player.leftKnockBack && this.rightKnockBack == player.rightKnockBack && this.knockBackFrames == player.knockBackFrames && this.dead == player.dead && this.canAct == player.canAct;
   }

   public void update(Player player) {
      this.defaultDirection = player.defaultDirection;
      this.xPosition = player.xPosition;
      this.yPosition = player.yPosition;
      this.xVelocity = player.xVelocity;
      this.yVelocity = player.yVelocity;
      this.health = player.health;
      this.idle = player.idle;
      this.left = player.left;
      this.right = player.right;
      this.leftRunning = player.leftRunning;
      this.rightRunning = player.rightRunning;
      this.jump = player.jump;
      this.jumpFrames = player.jumpFrames;
      this.block = player.block;
      this.damaged = player.damaged;
      this.damagedFrames = player.damagedFrames;
      this.attack1 = player.attack1;
      this.attack2 = player.attack2;
      this.basicAttackFrames = player.basicAttackFrames;
      this.basicAttackXHitbox = player.basicAttackXHitbox;
      this.basicAttackYHitbox = player.basicAttackYHitbox;
      this.heavyAttack = player.heavyAttack;
      this.heavyAttackOverride = player.heavyAttackOverride;
      this.heavyAttackFrames = player.heavyAttackFrames;
      this.heavyAttackXHitbox = player.heavyAttackXHitbox;
      this.heavyAttackYHitbox = player.heavyAttackYHitbox;
      this.leftKnockBack = player.leftKnockBack;
      this.rightKnockBack = player.rightKnockBack;
      this.knockBackFrames = player.knockBackFrames;
      this.pauseFrames = player.pauseFrames;
      this.canAct = player.canAct;
      this.dead = player.dead;
   }
}
