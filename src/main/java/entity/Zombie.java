package entity;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Zombie extends Entity {
    GamePanel gp;
    KeyHandler keyH;
    String word;
    int x,y;
    int speed = 1;
    int width = 100;
    int height = 100;

    int spriteCounter = 0;
    int spriteNum = 0;


    public Zombie(GamePanel gp, KeyHandler keyH, String word, int x, int y) {
        this.gp = gp;
        this.keyH = keyH;
        this.word = word;
        this.x = x;
        this.y = y;

        solidArea = new Rectangle(8, 16, 32, 32);

        getZombieImage();
    }

    BufferedImage[] zombieAnimations = new BufferedImage[6];

    public void getZombieImage() {
        try {
            zombieAnimations[0] = ImageIO.read(getClass().getResourceAsStream("/Walk1.png"));
            zombieAnimations[1] = ImageIO.read(getClass().getResourceAsStream("/Walk2.png"));
            zombieAnimations[2] = ImageIO.read(getClass().getResourceAsStream("/Walk3.png"));
            zombieAnimations[3] = ImageIO.read(getClass().getResourceAsStream("/Walk4.png"));
            zombieAnimations[4] = ImageIO.read(getClass().getResourceAsStream("/Walk5.png"));
            zombieAnimations[5] = ImageIO.read(getClass().getResourceAsStream("/Walk6.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {
        x -= speed*0.5;
        collisionOn = false;
        gp.cChecker.checkTile(this);

        // END SCREEN
        if (x <= 0) {
            gp.ui.gameFinished = true; // not needed
            gp.gameThread = null;
        }

        spriteCounter++;
        if(spriteCounter > 10) {
            spriteNum = (spriteNum + 1) % zombieAnimations.length;
            spriteCounter = 0;
        }

    }

    Font font = new Font("Agency FB", Font.BOLD, 20);

    public void draw(Graphics2D g2) {
        if (zombieAnimations[spriteNum] != null) {
            g2.drawImage(zombieAnimations[spriteNum], x, y, width, height, null);
            // Draw word box above zombie
            g2.setFont(font);
            int wordWidth = g2.getFontMetrics().stringWidth(word);
            int boxWidth = wordWidth + 20;
            int boxHeight = 30;
            int boxX = x + (width - boxWidth) / 2;
            int boxY = y - 40;
            
            // Draw dark grey box
            g2.setColor(new Color(60, 60, 60));
            g2.fillRect(boxX, boxY, boxWidth, boxHeight);
            
            // Draw lighter grey edges
            g2.setColor(new Color(120, 120, 120));
            g2.drawRect(boxX, boxY, boxWidth, boxHeight);
            g2.setColor(Color.white);
            g2.setFont(font);
            g2.drawString(word, boxX+10, boxY+20);
        } else {
            g2.setColor(Color.RED);
            g2.drawString("Image not loaded!", x, y);
        }
    }

    public String getWord() { return word; }
    public int getX() { return x; }
    public int getWidth() { return width; }
}
