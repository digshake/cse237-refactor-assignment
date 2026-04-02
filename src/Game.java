import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static void main(String[] args) {
		double minVelocity = 0.005; // min velocity
		double maxVelocity = 0.01; // max velocity
		int ballCount = 3; // number of balls
		double ballRadius = 0.025; // radius
		int score = 0; // score
		int highestScore = 0; // highest score
		double playerX = 0.5; // player x position
		double playerY = 0.5; // player y position
		double playerSpeed = 0.01; // player speed
		double[] ballX = new double[ballCount]; // ball x position
		double[] ballY = new double[ballCount]; // ball y position
		double[] ballXVelocity = new double[ballCount]; // ball x velocity
		double[] ballYVelocity = new double[ballCount]; // ball y velocity
		
		for(int i = 0; i < ballCount; i++) { // initialize balls
			ballX[i] = Math.random();
			ballY[i] = Math.random();
			ballXVelocity[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
			ballYVelocity[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
		}
		
		StdDraw.enableDoubleBuffering(); // enable double buffering
		
		long startTime = System.currentTimeMillis(); // start time	
		long deltaTime = System.currentTimeMillis(); // delta time
		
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
				
				double d = Math.sqrt(Math.pow(ballX[i] - playerX, 2) + Math.pow(ballY[i] - playerY, 2));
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
					playerX = 0.5;
					playerY = 0.5;
				}
				
				
			}
			
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				playerY = playerY + playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				playerY = playerY - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				playerX = playerX - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				playerX = playerX + playerSpeed;
			}
			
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
			StdDraw.filledCircle(playerX, playerY, ballRadius);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highestScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}
