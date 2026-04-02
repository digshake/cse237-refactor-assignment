import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static void main(String[] args) {
		
		double radius = 0.025; 
		
		Player player = new Player(0.5, 0.5, 0.01, radius);

		double minRedSpeed = 0.005; 
		double maxRedSpeed = 0.01; 
		
		int numRedBalls = 3; 

		RedBalls redBalls = new RedBalls(minRedSpeed, maxRedSpeed, radius);
		
		
			
		int score = 0; 
		int highScore = 0; 
	
		// // player coords
		// double playerX = 0.5; 
		// double playerY = 0.5;

		// double playerSpeed = 0.01; // player speed 


		// double[] redBallX = new double[numRedBalls];
		// double[] redBallY = new double[numRedBalls];
		// double[] redBallXVelocity = new double[numRedBalls];
		// double[] redBallYVel= new double[numRedBalls];
		
		// for(int i = 0; i < numRedBalls; i++) {
		// 	redBallX[i] = Math.random();
		// 	redBallY[i] = Math.random();
		// 	redBallXVelocity[i] = Math.random() * (maxRedSpeed - minRedSpeed) + minRedSpeed;
		// 	redBallYVel[i] = Math.random() * (maxRedSpeed - minRedSpeed) + minRedSpeed;
		// }
		
		StdDraw.enableDoubleBuffering();
		
		long st = System.currentTimeMillis();
		long dt = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();
			boolean c = false;
			for(int i = 0; i < numRedBalls; i++) {
				
			
				redBallX[i] = redBallX[i] + redBallXVelocity[i];
				redBallY[i] = redBallY[i] + redBallYVel[i];

				redBalls.bounceOffTheWalls();


				for(int j = 0; j < numRedBalls; j++) {
					if(i != j) {
						double d = Math.sqrt(Math.pow(redBallX[i] - redBallX[j], 2) + Math.pow(redBallY[i] - redBallY[j], 2));
						if(d < 2 * radius) {
							redBallXVelocity[i] = -redBallXVelocity[i];
							redBallYVel[i] = -redBallYVel[i];
						}
					}
				}
				
				//dectecting collisions 
				double d = Math.sqrt(Math.pow(redBallX[i] - playerX, 2) + Math.pow(redBallY[i] - playerY, 2));
				if(d < 2 * radius) {
					c = true;
				}
			}
			
			if(c) {
				numRedBalls = 3;
				for(int i = 0; i < numRedBalls; i++) {
					redBalls.moveRedBalls();

					score = 0;
					st = System.currentTimeMillis();
					dt = System.currentTimeMillis();
					
					player.resetPlayerPosition();
				}
				
				
			}
			
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) { // 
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
			
			player.playerStayInBounds();
			
			long now = System.currentTimeMillis();
			if(now > st + 1000) {
				score++;
				if(score > highScore) {
					highScore = score;
				}
				st = now;
			}
			
			if(now > dt + 10000) {
				numRedBalls++;
				double[] ballXnew = new double[numRedBalls];
				double[] ballYnew = new double[numRedBalls];
				double[] ballXVnew = new double[numRedBalls];
				double[] ballYVnew = new double[numRedBalls];
				for(int i = 0; i < numRedBalls - 1; i++) {
					ballXnew[i] = redBallX[i];
					ballYnew[i] = redBallY[i];
					ballXVnew[i] = redBallXVelocity[i];
					ballYVnew[i] = redBallYVel[i];
				}
				ballXnew[numRedBalls-1] = Math.random();
				ballYnew[numRedBalls-1] = Math.random();
				ballXVnew[numRedBalls-1] = Math.random() * (maxRedSpeed - minRedSpeed) + minRedSpeed;
				ballYVnew[numRedBalls-1] = Math.random() * (maxRedSpeed - minRedSpeed) + minRedSpeed;
				redBallX = ballXnew;
				redBallY = ballYnew;
				redBallXVelocity = ballXVnew;
				redBallYVel = ballYVnew;
				dt = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < numRedBalls; i++) {
				StdDraw.filledCircle(redBallX[i], redBallY[i], radius);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(playerX, playerY, radius);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}
