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

	public static void gameLoop(double[] ballX, double[] ballY, double[] ballXVelocity, double[] ballYVelocity, int ballCount, double minVelocity, double maxVelocity, double ballRadius, Player player, int score, int highestScore, long startTime, long deltaTime) {
		StdDraw.enableDoubleBuffering(); // enable double buffering

		while (true) { // main game loop
			
			StdDraw.clear(); // clear the screen
			boolean collision = false; // collision flag
			for(int i = 0; i < ballCount; i++) { // update ball positions
				ballX[i] = ballX[i] + ballXVelocity[i];
				ballY[i] = ballY[i] + ballYVelocity[i];
				if(ballX[i] + ballRadius > 1 || ballX[i] - ballRadius < 0) { 
					ballXVelocity[i] = -ballXVelocity[i];
				}
				if(ballY[i] + ballRadius > 1 || ballY[i] - ballRadius < 0) { 
					ballYVelocity[i] = -ballYVelocity[i];
				}
				for(int j = 0; j < ballCount; j++) {
					if(i != j) {
						double d = Math.sqrt(Math.pow(ballX[i] - ballX[j], 2) + Math.pow(ballY[i] - ballY[j], 2));
						if(d < 2 * ballRadius) {
							ballXVelocity[i] = -ballXVelocity[i];
							ballYVelocity[i] = -ballYVelocity[i];
						}
					}
				}
				
				double d = Math.sqrt(Math.pow(ballX[i] - player.getPlayerX(), 2) + Math.pow(ballY[i] - player.getPlayerY(), 2));
				if(d < 2 * ballRadius) {
					collision = true;
				}
			}
			
			if(collision) {
				ballCount = 3;
				for(int i = 0; i < ballCount; i++) {
					ballX[i] = Math.random();
					ballY[i] = Math.random();
					ballXVelocity[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
					ballYVelocity[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
					score = 0;
					startTime = System.currentTimeMillis();
					deltaTime = System.currentTimeMillis();
					player.moveUp();
					player.moveDown();
					player.moveLeft();
					player.moveRight();
				}
			}
			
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
				ballCount++;
				double[] ballXnew = new double[ballCount];
				double[] ballYnew = new double[ballCount];
				double[] ballXVnew = new double[ballCount];
				double[] ballYVnew = new double[ballCount];
				for(int i = 0; i < ballCount - 1; i++) {
					ballXnew[i] = ballX[i];
					ballYnew[i] = ballY[i];
					ballXVnew[i] = ballXVelocity[i];
					ballYVnew[i] = ballYVelocity[i];
				}
				ballXnew[ballCount-1] = Math.random();
				ballYnew[ballCount-1] = Math.random();
				ballXVnew[ballCount-1] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
				ballYVnew[ballCount-1] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
				ballX = ballXnew;
				ballY = ballYnew;
				ballXVelocity = ballXVnew;
				ballYVelocity = ballYVnew;
				deltaTime = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < ballCount; i++) {
				StdDraw.filledCircle(ballX[i], ballY[i], ballRadius);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(player.getPlayerX(), player.getPlayerY(), ballRadius);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highestScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
	public static void main(String[] args) {
		double minVelocity = 0.005; // min velocity
		double maxVelocity = 0.01; // max velocity
		int ballCount = 3; // number of balls
		double ballRadius = 0.025; // radius
		int score = 0; // score
		int highestScore = 0; // highest score
			// double playerX = 0.5; // player x position
			// double playerY = 0.5; // player y position
			// double playerSpeed = 0.01; // player speed
		Player player = new Player(		0.5, 0.5, 0.01);
		double[] ballX = new double[ballCount]; // ball x position
		double[] ballY = new double[ballCount]; // ball y position
		double[] ballXVelocity = new double[ballCount]; // ball x velocity
		double[] ballYVelocity = new double[ballCount]; // ball y velocity
		
		initializeBalls(ballX, ballY, ballXVelocity, ballYVelocity, ballCount, minVelocity, maxVelocity);
		
		StdDraw.enableDoubleBuffering(); // enable double buffering
		
		long startTime = System.currentTimeMillis(); // start time	
		long deltaTime = System.currentTimeMillis(); // delta time
		
		gameLoop(ballX, ballY, ballXVelocity, ballYVelocity, ballCount, minVelocity, maxVelocity, ballRadius, player, score, highestScore, startTime, deltaTime);
	}
}
