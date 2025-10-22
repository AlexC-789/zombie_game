package main;

import entity.Entity;

public class CollisionChecker {
    GamePanel gp;
    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }

    public void checkTile(Entity entity) {
        int entityLeftX = entity.x + entity.solidArea.x;
        int entityTopY = entity.y + entity.solidArea.y;
        int entityBottomY = entity.y + entity.solidArea.height;

        int entityLeftCol = entityLeftX/(int)gp.tileSize;
        int entityTopRow = entityTopY/(int)gp.tileSize;
        int entityBottomRow = entityBottomY/(int)gp.tileSize;


        int tileNum1, tileNum2;

        entityLeftCol = (entityLeftX - entity.speed)/(int)gp.tileSize;
        tileNum1 = gp.tileM.mapTileNum[entityLeftCol][entityTopRow];
        tileNum2 = gp.tileM.mapTileNum[entityLeftCol][entityBottomRow];
        if(gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
            entity.collisionOn = true;
        }

    }
}
