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

        //TODO: Make player return to main menu, lose screen
        if (collisionOn == true) {
            System.out.print("You lost");
        }

        spriteCounter++;
        if(spriteCounter > 10) {
            spriteNum = (spriteNum + 1) % zombieAnimations.length;
            spriteCounter = 0;
        }

    }

    Font font = new Font("font", Font.BOLD, 20);

    public void draw(Graphics2D g2) {
        if (zombieAnimations[spriteNum] != null) {
            g2.drawImage(zombieAnimations[spriteNum], x, y, width, height, null);
            g2.setColor(Color.BLACK);
            g2.setFont(font);
            g2.drawString(word, x+15, y-10);
        } else {
            g2.setColor(Color.RED);
            g2.drawString("Image not loaded!", x, y);
        }





    }

    public String getWord() { return word; }
    public int getX() { return x; }
    public int getWidth() { return width; }
}
