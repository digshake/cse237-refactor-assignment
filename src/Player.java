public class Player {
    private double playerX;
    private double playerY;
    private double playerSpeed;

    public Player(double playerX, double playerY, double playerSpeed) {
        this.playerX = playerX;
        this.playerY = playerY;
        this.playerSpeed = playerSpeed;
        if (playerX > 1) {
            playerX = 1;
        }
        if (playerX < 0) {
            playerX = 0;
        }
        if (playerY > 1) {
            playerY = 1;
        }
        if (playerY < 0) {
            playerY = 0;
        }
    }

    public void moveUp() {
        playerY += playerSpeed;
    }

    public void moveDown() {
        playerY -= playerSpeed;
    }
    
    public void moveLeft() {
        playerX -= playerSpeed;
    }

    public void moveRight() {
        playerX += playerSpeed;
    }
    
    public double getPlayerX() {
        return playerX;
    }

    public double getPlayerY() {
        return playerY;
    }
    
    public double getPlayerSpeed() {
        return playerSpeed;
    }
    
    
}
