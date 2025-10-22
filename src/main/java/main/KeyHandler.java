package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    public String typedWord = "";
    @Override
    public void keyTyped(KeyEvent e) {
        char keyChar = e.getKeyChar();
        if (keyChar != KeyEvent.CHAR_UNDEFINED && keyChar != '\b') {
            typedWord += keyChar;
            System.out.println("Key typed: " + keyChar);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_BACK_SPACE) {
            if (typedWord.length() > 0) {
                typedWord = typedWord.substring(0, typedWord.length() - 1);
                System.out.println("Backspace pressed, new word: " + typedWord);
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}


