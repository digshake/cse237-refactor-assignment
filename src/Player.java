public class Player {
    
    //instance variables 
    double playerX;
    double playerY;
    double playerSpeed;
    double radius;

    public Player(double x, double y, double speed, double radius) {
        this.playerX = x;
        this.playerY = y;
        this.playerSpeed = speed;
        this.radius = radius;
    }

    // moving the player with keys
    public void moveUp() {
        playerY = playerY + playerSpeed;
    }

    public void moveDown() {
        playerY = playerY - playerSpeed;
    }

    public void moveLeft() {
        playerX = playerX - playerSpeed;
    }

    public void moveRight() {
        playerX = playerX + playerSpeed;
    }

     // keeping the player in bounds 
    public void playerStayInBounds(){
        if(playerX > 1) {
            playerX = 1;
        }
        if(playerX < 0) {
            playerX = 0;
        }
        if(playerY > 1) {
            playerY = 1;
        }
        if(playerY < 0) {
            playerY = 0;
        }
    }
   

    public void resetPlayerPosition() {
        playerX= 0.5;
		playerY = 0.5;
    }
}