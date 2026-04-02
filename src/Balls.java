public class Balls {
    private double minVelocity = 0.005; // min velocity
    private double maxVelocity = 0.01; // max velocity
    private int ballCount = 3; // number of balls
    private double ballRadius = 0.025; // radius
    private double[] ballX = new double[ballCount]; // ball x position
    private double[] ballY = new double[ballCount]; // ball y position
    private double[] ballXVelocity = new double[ballCount]; // ball x velocity
    private double[] ballYVelocity = new double[ballCount]; // ball y velocity

    public Balls(double minVelocity, double maxVelocity, int ballCount, double ballRadius) {
        this.minVelocity = minVelocity;
        this.maxVelocity = maxVelocity;
        this.ballCount = ballCount;
        this.ballRadius = ballRadius;
        this.ballX = new double[ballCount];
        this.ballY = new double[ballCount];
        this.ballXVelocity = new double[ballCount];
        this.ballYVelocity = new double[ballCount];
    }

    public double getMinVelocity() {
        return minVelocity;
    }

    public double getMaxVelocity() {
        return maxVelocity;
    }

    public int getBallCount() {
        return ballCount;
    }

    public double getBallRadius() {
        return ballRadius;
    }

    public double[] getBallX() {
        return ballX;
    }

    public double[] getBallY() {
        return ballY;
    }

    public double[] getBallXVelocity() {
        return ballXVelocity;
    }

    public double[] getBallYVelocity() {
        return ballYVelocity;
    }

    public void initializeBalls() {
        for (int i = 0; i < ballCount; i++) {
            ballX[i] = Math.random();
            ballY[i] = Math.random();
            ballXVelocity[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity; // random velocity between min
                                                                                          // and max
            ballYVelocity[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity; // random velocity between min
                                                                                          // and max
        }
    }

    public void addBall(double deltaTime, double now) {
        ballCount++;
        double[] ballXnew = new double[ballCount];
        double[] ballYnew = new double[ballCount];
        double[] ballXVnew = new double[ballCount];
        double[] ballYVnew = new double[ballCount];
        for (int i = 0; i < ballCount - 1; i++) {
            ballXnew[i] = ballX[i];
            ballYnew[i] = ballY[i];
            ballXVnew[i] = ballXVelocity[i];
            ballYVnew[i] = ballYVelocity[i];
        }
        ballXnew[ballCount - 1] = Math.random();
        ballYnew[ballCount - 1] = Math.random();
        ballXVnew[ballCount - 1] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
        ballYVnew[ballCount - 1] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
        ballX = ballXnew;
        ballY = ballYnew;
        ballXVelocity = ballXVnew;
        ballYVelocity = ballYVnew;
        deltaTime = now;
    }

    public void updateBalls(Player player, int score, long startTime, long deltaTime) {
        for (int i = 0; i < ballCount; i++) {
            ballX[i] = ballX[i] + ballXVelocity[i];
            ballY[i] = ballY[i] + ballYVelocity[i];
            if (ballX[i] + ballRadius > 1 || ballX[i] - ballRadius < 0) {
                ballXVelocity[i] = -ballXVelocity[i];
            }
            if (ballY[i] + ballRadius > 1 || ballY[i] - ballRadius < 0) {
                ballYVelocity[i] = -ballYVelocity[i];
            }
            if (checkCollisions(player)) {
                ballXVelocity[i] = -ballXVelocity[i];
                ballYVelocity[i] = -ballYVelocity[i];
                ballCount = 3;
                for (int j = 0; j < ballCount; j++) {
                    ballX[j] = Math.random();
                    ballY[j] = Math.random();
                    ballXVelocity[j] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
                    ballYVelocity[j] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
                    score = 0;
                    startTime = System.currentTimeMillis();
                    deltaTime = System.currentTimeMillis();
                    player.moveUp();
                    player.moveDown();
                    player.moveLeft();
                    player.moveRight();
                }
            }
        }
    }

    public boolean checkCollisions(Player player) {
        for (int i = 0; i < ballCount; i++) {
            for (int j = 0; j < ballCount; j++) {
                if (i != j) {
                    double d = Math.sqrt(Math.pow(ballX[i] - player.getPlayerX(), 2) + Math.pow(ballY[i] - player.getPlayerY(), 2));
                    if (d < 2 * ballRadius) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
