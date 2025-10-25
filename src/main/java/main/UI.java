package main;

import java.awt.*;

public class UI {
    GamePanel gp;
    Graphics2D g2;
    Font agency_fb = new Font("Agency FB", Font.BOLD, 180);
    Font agency_fb80 = new Font ("Agency FB", Font.BOLD, 80);
    Font agency_fb60 = new Font ("Agency FB", Font.BOLD, 60);
    public boolean gameFinished = false; // not needed
    public int commandNum = 0;
    public String playerName = "";

    public UI(GamePanel gp) {
        this.gp = gp;
    }

    public void draw(Graphics2D g2) {

        this.g2 = g2;
        g2.setFont(agency_fb60);
        g2.setColor(Color.white);

        //TITLE STATE
        if(gp.gameState == gp.titleState) {
            drawTitleScreen();
        }
        else if(gp.gameState == gp.playerIDState) {
            drawPlayerIDScreen();
        }

        if (gameFinished == true) {

            // Box Dimensions
            int boxWidth = 700;
            int boxHeight = 400;
            int boxX = (gp.screenWidth - boxWidth) / 2;
            int boxY = (gp.screenHeight - boxHeight) / 2 - 50;

            // Draw dark grey box
            g2.setColor(new Color(60, 60, 60));
            g2.fillRect(boxX, boxY, boxWidth, boxHeight);

            // Draw lighter grey edges
            g2.setColor(new Color(120, 120, 120));
            g2.setStroke(new BasicStroke(5));
            g2.drawRect(boxX, boxY, boxWidth, boxHeight);

            // Draw "You Lost!" text
            g2.setFont(agency_fb);
            g2.setColor(Color.red);
            String text = "You Lost!";
            int x = getXforCenteredText(text);
            int y = gp.screenHeight/2;
            g2.drawString(text, x, y);
        }
    }

    public int getXforCenteredText(String text) {
        int textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth/2 - textLength/2;
        return x;
    }

    public void drawTitleScreen() {
        // TITLE BACKGROUND
        g2.setColor(new Color(70,120,80));
        g2.fillRect(0,0 ,gp.screenWidth, gp.screenHeight);

        // TITLE NAME
        g2.setFont(agency_fb);
        String text = "Keyboard vs Zombies";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight/2 - 100;

        // TEXT SHADOW
        g2.setColor(new Color(60,60,60));
        g2.drawString(text, x+5, y+5);
        
        // MAIN TEXT COLOR
        g2.setColor(Color.white);
        g2.drawString(text,x,y);

        // MENU
        g2.setFont(agency_fb80);

        text = "NEW GAME";
        x = getXforCenteredText(text);
        y = gp.screenHeight/2 + 100;
        g2.drawString(text, x, y);
        if(commandNum == 0) {
            g2.drawString(">", x-gp.tileSize, y);
        }

        g2.setFont(agency_fb80);
        text = "LEADERBOARD";
        x = getXforCenteredText(text);
        y = gp.screenHeight/2 + 200;
        g2.drawString(text, x, y);
        if(commandNum == 1) {
            g2.drawString(">", x-gp.tileSize, y);
        }

        g2.setFont(agency_fb80);
        text = "QUIT GAME";
        x = getXforCenteredText(text);
        y = gp.screenHeight/2 + 300;
        g2.drawString(text, x, y);
        if(commandNum == 2) {
            g2.drawString(">", x-gp.tileSize, y);
        }
    }

    public void drawPlayerIDScreen() {
        // BACKGROUND
        g2.setColor(new Color(70,120,80));
        g2.fillRect(0,0,gp.screenWidth,gp.screenHeight);

        // PROMPT TEXT
        g2.setFont(agency_fb80);
        
        String text = "Enter your name:";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight/2 - 100;
        g2.setColor(new Color(60,60,60));
        g2.drawString(text, x+5, y+5);
        g2.setColor(Color.white);
        g2.drawString(text,x,y);

        // INPUT BOX
        int boxWidth = 600;
        int boxHeight = 80;
        int boxX = (gp.screenWidth - boxWidth)/2;
        int boxY = gp.screenHeight/2;

        // DRAW DARK GREY BOX
        g2.setColor(new Color(60,60,60));
        g2.fillRect(boxX,boxY,boxWidth,boxHeight);

        // DRAW LIGHTER EDGES
        g2.setColor(new Color(120,120,120));
        g2.setStroke(new BasicStroke(5));
        g2.drawRect(boxX,boxY,boxWidth,boxHeight);

        // DRAW PLAYER NAME INPUT
        g2.setFont(agency_fb60);
        g2.setColor(Color.white);
        g2.drawString(playerName, boxX+20, boxY+55);

        // INSTRUCTIONS
        g2.setFont(agency_fb60);
        text = "Press ENTER to continue";
        x = getXforCenteredText(text);
        y = gp.screenHeight/2 + 200;
        g2.setColor(new Color(60,60,60));
        g2.drawString(text, x+5, y+5);
        g2.setColor(Color.white);
        g2.drawString(text,x,y);
    }
}
