public class RedBalls {
    double redBallX;
    double redBallY;
    double redBallXVelocity;
    double redBallYVelocity;
    double radius;

    
    public RedBalls(double minRedSpeed, double maxRedSpeed, double radius) {
        
        this.redBallX = Math.random();
        this.redBallY = Math.random();

        this.redBallXVelocity = Math.random() * (maxRedSpeed - minRedSpeed) + minRedSpeed;
        this.redBallYVelocity = Math.random() * (maxRedSpeed - minRedSpeed) + minRedSpeed;

        this.radius = radius;
    }

    public void moveRedBalls() {
        redBallX = redBallX + redBallXVelocity;
        redBallY = redBallY + redBallYVelocity;
    }

    public void bounceOffTheWalls() {
        if (redBallX + radius > 1 || redBallX - radius < 0) {
            redBallXVelocity = -redBallXVelocity;
        }
        if (redBallY + radius > 1 || redBallY - radius < 0) {
            redBallYVelocity = -redBallYVelocity;
        }
    }
    ///WASN'T DONE GOING THROUGH CODE YET
}