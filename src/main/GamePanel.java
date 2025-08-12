package main;

import javax.swing.JPanel;

import entity.Entity;
import entity.Player;
import tile.TileManager;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GamePanel extends JPanel implements Runnable {
	// screen settings
	final int orginalTileSize = 16; // 16x16 tile size
	final int scale = 3; // scaling it 3 so 16x3 = 48

	public final int tileSize = orginalTileSize * scale; // 48x48
	public final int maxScreenCol = 16;
	public final int maxScreenRow = 12;
	public final int screenWidth = tileSize * maxScreenCol; // 768 pixels
	public final int screenHeight = tileSize * maxScreenRow; // 576 pixels

	// FPS
	int FPS = 60;

	// World Settings
	public final int maxWorldCol = 50;
	public final int maxWorldRow = 50;
	public final int worldWidth = tileSize * maxScreenCol;
	public final int worldHeight = tileSize * maxScreenRow;

	// System
	TileManager tileM = new TileManager(this);
	public KeyHandler keyH = new KeyHandler(this);
	Sound music = new Sound();
	Sound se = new Sound(); // se = sound effects

	public UI ui = new UI(this);
	public EventHandler eHandler = new EventHandler(this);

	Thread gameThread;
	public AssetSetter aSetter = new AssetSetter(this);
	public CollisionChecker cChecker = new CollisionChecker(this);

	// Entity and object
	public Player player = new Player(this, keyH);
	public Entity obj[] = new Entity[10]; // creating an array i.e we can display 10 objects on the screen
											// simultaneously
	public Entity npc[] = new Entity[10]; // creating array for npc's
	ArrayList<Entity> entityList = new ArrayList<>();

	// GAMESTATE
	public int gameState;
	public final int titleState = 0;
	public final int playState = 1;
	public final int pauseState = 2;
	public final int dialougeState = 3;

	public GamePanel() {
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.black);
		this.setDoubleBuffered(true); // helps to draw on canvas , improves rendering performace
		this.addKeyListener(keyH);
		this.setFocusable(true); // makes gamepanel to focus on keystrokes
		this.requestFocusInWindow();
	}

	public void setupGame() {
		aSetter.setObject();
		aSetter.setNPC();

//		playMusic(0);
		stopMusic(); // for stopping the music

		gameState = titleState;

	}

	public void startGameThread() {
		gameThread = new Thread(this); // "this" passes Gamepanel into gamethread
		gameThread.start();
	}

	@Override
	public void run() { // includes main game loop

		double drawInterval = 1000000000 / FPS; // 0.01666 seconds
		double nextDrawTime = System.nanoTime() + drawInterval;

		while (gameThread != null) {
			// we use this run class for game loop
			// here we do UPDATE: updates characters position information
			update();
			// Draw: draws the screen with updated information
			repaint();

			try {
				double remaningTime = nextDrawTime - System.nanoTime();
				remaningTime = remaningTime / 10000000;

				if (remaningTime < 0) {
					remaningTime = 0;
				}
				Thread.sleep((long) remaningTime);
				nextDrawTime += drawInterval;
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

		}
	}

	public void update() {
		if (gameState == playState) {
			player.update();

			// NPC
			for (int i = 0; i < npc.length; i++) {
				if (npc[i] != null) {
					npc[i].update();
				}
			}
		}

		if (gameState == dialougeState) {

		}
		if (gameState == pauseState) {
			// pause the game
		}
	}

	public void paintComponent(Graphics g) { // paintComponent is already declared method in java to call it use
												// repaint()
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g; // Graphics2D provides more control over 2D graphics it extends Graphics class

		// DEBUG
		long drawStart = 0;
		if (keyH.checkDrawTime == true) {
			drawStart = System.nanoTime();
		}

		// TITILE SCREEN
		if (gameState == titleState) {
			ui.draw(g2);

		} // OTHERS
		else {
			// TILE
			tileM.draw(g2);

			// ADD ENTITES TO LIST
			entityList.add(player);

			for (int i = 0; i < npc.length; i++) {
				if (npc[i] != null) {
					entityList.add(npc[i]);
				}
			}

			for (int i = 0; i < obj.length; i++) {
				if (obj[i] != null) {
					entityList.add(obj[i]);
				}
			}

			// SORT OUT BY WORLDY for spawning
			Collections.sort(entityList, new Comparator<Entity>() {

				@Override
				public int compare(Entity e1, Entity e2) {
					int result = Integer.compare(e1.worldY, e2.worldY);

					return result;
				}

			});
			
			//DRAW ENTITES
			for(int i = 0; i<entityList.size(); i++) {
				entityList.get(i).draw(g2);
			}
			//EMPTY ENTITY LIST
			for(int i = 0; i<entityList.size(); i++) {
				entityList.remove(i);
			}
			

			// UI
			ui.draw(g2);
		}

		// DEBUG
		if (keyH.checkDrawTime == true) {
			long drawEnd = System.nanoTime();
			long passed = drawEnd - drawStart;
			g2.setColor(Color.white);
			g2.drawString("Draw String:" + passed, 10, 400);
			System.out.println("Drawtime:" + passed);
		}

		g2.dispose();// good practice to save some memory
	}

	public void playMusic(int i) {

		music.setFile(i);
		music.play();
		music.loop();
	}

	public void stopMusic() {
		music.stop();
	}

	public void playSE(int i) { // sound effect = SE

		se.setFile(i);
		se.play();
	}
}
