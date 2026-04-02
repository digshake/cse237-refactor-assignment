import java.awt.Color;
import java.awt.event.KeyEvent;
import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static void initializeBalls(double[] ballX, double[] ballY, double[] ballXVelocity, double[] ballYVelocity, int ballCount, double minVelocity, double maxVelocity) {
		for(int i = 0; i < ballCount; i++) { 
			ballX[i] = Math.random();
			ballY[i] = Math.random();
			ballXVelocity[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity; // random velocity between min and max
			ballYVelocity[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity; // random velocity between min and max
		}
	}

	public static void gameLoop(Balls balls, Player player, int score, int highestScore, long startTime, long deltaTime) {
		StdDraw.enableDoubleBuffering(); // enable double buffering

		while (true) { // main game loop
			
			StdDraw.clear(); // clear the screen
			// boolean collision = false; // collision flag
			balls.updateBalls(player, score, startTime, deltaTime);
			
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				player.moveUp();
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				player.moveDown();
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				player.moveLeft();
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				player.moveRight();
			}
			
			
			
			long now = System.currentTimeMillis();
			if(now > startTime + 1000) {
				score++;
				if(score > highestScore) {
					highestScore = score;
				}
				startTime = now;
			}
			
			if(now > deltaTime + 10000) {
				balls.addBall(deltaTime, now);
				deltaTime = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < balls.getBallCount(); i++) {
				StdDraw.filledCircle(balls.getBallX()[i], balls.getBallY()[i], balls.getBallRadius());
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(player.getPlayerX(), player.getPlayerY(), balls.getBallRadius());
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highestScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
	public static void main(String[] args) {
		// double minVelocity = 0.005; // min velocity
		// double maxVelocity = 0.01; // max velocity
		// int ballCount = 3; // number of balls
		// double ballRadius = 0.025; // radius
		int score = 0; // score
		int highestScore = 0; // highest score
			// double playerX = 0.5; // player x position
			// double playerY = 0.5; // player y position
			// double playerSpeed = 0.01; // player speed
		Balls balls = new Balls(0.005, 0.01, 3, 0.025);
		Player player = new Player(		0.5, 0.5, 0.01);
		// double[] ballX = new double[ballCount]; // ball x position
		// double[] ballY = new double[ballCount]; // ball y position
		// double[] ballXVelocity = new double[ballCount]; // ball x velocity
		// double[] ballYVelocity = new double[ballCount]; // ball y velocity
		
		balls.initializeBalls();
		
		StdDraw.enableDoubleBuffering(); // enable double buffering
		
		long startTime = System.currentTimeMillis(); // start time	
		long deltaTime = System.currentTimeMillis(); // delta time
		
		gameLoop(balls, player, score, highestScore, startTime, deltaTime);
	}
}
