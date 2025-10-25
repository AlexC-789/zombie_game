package main;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

import entity.Zombie;
import tiles.TileManager;

public class GamePanel extends JPanel implements Runnable {
    // Screen settings
    public final int originalTileSize = 16; // 16x16 tiles
    final float scale = 7.5f;
    public final float tileSize = originalTileSize * scale; // 120x120 tiles
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 9;
    public final int screenWidth = (int)(tileSize * maxScreenCol); // 1920 pixels
    public final int screenHeight = (int)(tileSize * maxScreenRow); // 1080 pixels

    public Thread gameThread;
    public UI ui = new UI(this);
    Sound sound = new Sound();
    KeyHandler keyH = new KeyHandler(this);
    TileManager tileM = new TileManager(this);
    public CollisionChecker cChecker = new CollisionChecker(this);
    List<Zombie> zombies = new ArrayList<>();
    WordLoader wordLoader;
    int spawnTimer = 0;
    final int spawnInterval = 120;
    int level = 1;

    //GAME STATES
    public int gameState;
    public final int titleState = 0;
    public final int playState = 1;
    public final int playerIDState = 2;


    public GamePanel() {
        try {
            wordLoader = new WordLoader("/text.txt");
        } catch (Exception e) {
        }

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setDoubleBuffered(true); // For better rendering performance
        this.addKeyListener(keyH);
        this.setFocusable(true);

        setupGame();
    }

    public void spawnZombie() {
        String word = wordLoader.getWordByDifficulty(level);
        int y = 40 + (int) (Math.random() * (screenHeight - 2.5*tileSize));
        zombies.add(new Zombie(this, keyH, word, (int) screenWidth, y));
    }

    public void setupGame() {
        gameState = titleState;
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1000000000 / 60; // 60 FPS
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while (gameThread != null) {

            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                //UPDATE
                update();
                //DRAW SCREEN
                repaint();
                delta--;
            }
        }
    }

    public void update() {

        if (gameState != playState) {
            return;
        }

        spawnTimer++;
        if (spawnTimer >= spawnInterval) {
            spawnZombie();
            spawnTimer = 0;
        }
        Iterator<Zombie> iterator = zombies.iterator();
        while (iterator.hasNext()) {
            Zombie z = iterator.next();
            z.update();

            if (keyH.typedWord.equalsIgnoreCase(z.getWord())) {
                iterator.remove(); // zombie dies
                playSE(0);
                keyH.typedWord = ""; // reset typed word
            }

            if (z.getX() + z.getWidth() < 0) {
                iterator.remove();
            }
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        //TITLE SCREEN
        if (gameState == titleState) {
            ui.draw(g2);
        }
        else if (gameState == playerIDState) {
            ui.draw(g2);
        }
        else if (gameState == playState) {
            tileM.draw(g2);

            for (Zombie z : zombies) {
                z.draw(g2);
            }

            g2.fillRect((int)tileSize*5, (int)(tileSize*7.5), (int)tileSize*6, (int)tileSize);
            g2.setColor(Color.gray);
            g2.fillRect((int)tileSize*5+5, (int)(tileSize*7.5)+5, (int)tileSize*6-10, (int)tileSize-10);
            g2.setColor(Color.white);
            Font textFont = new Font("f", Font.BOLD, (int)tileSize-20);
            g2.setFont(textFont);
            g2.drawString(keyH.typedWord, (int)tileSize*5+10, (int)(tileSize*8.25));

            ui.draw(g2);
        }
        g2.dispose();
    }

    public void playSE(int i) {
        sound.setFile(i);
        sound.play();
    }

}