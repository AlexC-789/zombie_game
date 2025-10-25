package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    public String typedWord = "";
    GamePanel gp;

    public KeyHandler(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char keyChar = e.getKeyChar();

        // PlayerIDState
        if (gp.gameState == gp.playerIDState) {
            if (keyChar != KeyEvent.CHAR_UNDEFINED && keyChar != '\b' && keyChar != '\n') {
                if (gp.ui.playerName.length() < 20) { // Limit name to 20 characters
                    gp.ui.playerName += keyChar;
                }
            }
        }

        // PlayState
        else if (gp.gameState == gp.playState) {
            if (keyChar != KeyEvent.CHAR_UNDEFINED && keyChar != '\b') {
                typedWord += keyChar;
                System.out.println("Key typed: " + keyChar);
            }
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        // TITLE STATE INPUTS
        if (gp.gameState == gp.titleState) {
            if(code == KeyEvent.VK_W) {
                gp.ui.commandNum--;
                if(gp.ui.commandNum < 0) {
                    gp.ui.commandNum = 2;
                }
            }
            if(code == KeyEvent.VK_S) {
                gp.ui.commandNum++;
                if(gp.ui.commandNum > 2) {
                    gp.ui.commandNum = 0;
                }
            }
            if(code == KeyEvent.VK_ENTER) {
                if(gp.ui.commandNum == 0) {
                    gp.gameState = gp.playerIDState;
                }
                if(gp.ui.commandNum == 1) {
                    // aici trebuie facut leaderboard-ul folosind database-ul
                }
                if(gp.ui.commandNum == 2) {
                    System.exit(0);
                }
            }
        }

        // PLAYER ID STATE INPUTS
        else if (gp.gameState == gp.playerIDState) {
           if (code == KeyEvent.VK_BACK_SPACE) {
                if (gp.ui.playerName.length() > 0) {
                    gp.ui.playerName = gp.ui.playerName.substring(0, gp.ui.playerName.length() - 1);
                }
            }
        
            if (code == KeyEvent.VK_ENTER) {
                if (gp.ui.playerName.length() > 0) {
                    gp.gameState = gp.playState;
                    if (gp.zombies.isEmpty()) {
                        gp.spawnZombie();
                    }
                }
            }
        }

        // PLAY STATE INPUTS
        else if (gp.gameState == gp.playState) {
            if (code == KeyEvent.VK_BACK_SPACE) {
                if (typedWord.length() > 0) {
                    typedWord = typedWord.substring(0, typedWord.length() - 1);
                    System.out.println("Backspace pressed, new word: " + typedWord);
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}


