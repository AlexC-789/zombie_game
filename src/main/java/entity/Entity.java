package entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {
    public int x,y;
    public int speed;
    public BufferedImage walk1, walk2, walk3, walk4, walk5, walk6;
    public Rectangle solidArea;
    public boolean collisionOn = false;
}
