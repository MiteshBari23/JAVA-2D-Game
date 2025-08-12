package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;

import main.GamePanel;
import main.UtilityTool;

public class TileManager {
	GamePanel gp;
	public Tile[] tile;
	public int[][] mapTileNum;

	public TileManager(GamePanel gp) {
		this.gp = gp;
		tile = new Tile[50]; // Assuming 50 different tile types
		mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];

		getTileImages();
		loadMap("/maps/mapV2.txt");
	}

	private void getTileImages() {

//		//PLACEHOLDER
//		setup(0, "grass00", false);
//		setup(1, "grass00", false);
//		setup(2, "grass00", false);
//		setup(3, "grass00", false);
//		setup(4, "grass00", false);
//		setup(5, "grass00", false);
//		setup(6, "grass00", false);
//		setup(7, "grass00", false);
//		setup(8, "grass00", false);
//		setup(9, "grass00", false); // these first 0 to 9 tiles are used as a placeholder to prevent NullPointerException
//		//PLACEHOLDER
//
//		setup(10, "grass00", false); 
//		setup(11, "grass01", false); 
//		setup(12, "water00", true); 
//		setup(13, "water01", true); 
//		setup(14, "water02", true); 
//		setup(15, "water03", true); 
//		setup(16, "water04", true); 
//		setup(17, "water05", true); 
//		setup(18, "water06", true); 
//		setup(19, "water07", true); 
//		setup(20, "water08", true); 
//		setup(21, "water09", true); 
//		setup(22, "water10", true); 
//		setup(23, "water11", true); 
//		setup(24, "water12", true); 
//		setup(25, "water13", true); 
//		setup(26, "road00", false); 
//		setup(27, "road01", false); 
//		setup(28, "road02", false); 
//		setup(29, "road03", false); 
//		setup(30, "road04", false); 
//		setup(31, "road05", false); 
//		setup(32, "road06", false); 
//		setup(33, "road07", false); 
//		setup(34, "road09", false); 
//		setup(35, "road10", false); 
//		setup(36, "road11", false); 
//		setup(37, "road12", false); 
//		setup(38, "earth", false); 
//		setup(39, "wall", true); 
//		setup(40, "tree", true); 
//		
		  String[] tilePaths = {
	                "/tiles/grass00.png", // Index 0
	                "/tiles/grass00.png", // Index 1 (placeholder)
	                "/tiles/grass00.png", // Index 2 (placeholder)
	                "/tiles/grass00.png", // Index 3 (placeholder)
	                "/tiles/grass00.png", // Index 4 (placeholder)
	                "/tiles/grass00.png", // Index 5 (placeholder)
	                "/tiles/grass00.png", // Index 6 (placeholder)
	                "/tiles/grass00.png", // Index 7 (placeholder)
	                "/tiles/grass00.png", // Index 8 (placeholder)
	                "/tiles/grass00.png", // Index 9 (placeholder)

	                "/tiles/grass00.png", // Index 10
	                "/tiles/grass01.png", // Index 11
	                "/tiles/water00.png", // Index 12
	                "/tiles/water01.png", // Index 13
	                "/tiles/water02.png", // Index 14
	                "/tiles/water03.png", // Index 15
	                "/tiles/water04.png", // Index 16
	                "/tiles/water05.png", // Index 17
	                "/tiles/water06.png", // Index 18
	                "/tiles/water07.png", // Index 19
	                "/tiles/water08.png", // Index 20
	                "/tiles/water09.png", // Index 21
	                "/tiles/water10.png", // Index 22
	                "/tiles/water11.png", // Index 23
	                "/tiles/water12.png", // Index 24
	                "/tiles/water13.png", // Index 25
	                "/tiles/road00.png",  // Index 26
	                "/tiles/road01.png",  // Index 27
	                "/tiles/road02.png",  // Index 28
	                "/tiles/road03.png",  // Index 29
	                "/tiles/road04.png",  // Index 30
	                "/tiles/road05.png",  // Index 31
	                "/tiles/road06.png",  // Index 32
	                "/tiles/road07.png",  // Index 33
	                "/tiles/road08.png",  // Index 33
	                "/tiles/road09.png",  // Index 34 (removed the skip, now at index 34)
	                "/tiles/road10.png",  // Index 35
	                "/tiles/road11.png",  // Index 36
	                "/tiles/road12.png",  // Index 37
	                "/tiles/earth.png",   // Index 38
	                "/tiles/wall.png",    // Index 39
	                "/tiles/tree.png",     // Index 40
	        };

	        for (int i = 0; i < tilePaths.length; i++) {
	            try {
	                InputStream stream = getClass().getResourceAsStream(tilePaths[i]);
	                if (stream == null) {
	                    System.out.println("Error: " + tilePaths[i] + " not found at index " + i);
	                } else {
	                    tile[i] = new Tile();
	                    tile[i].image = ImageIO.read(stream);

	                    // Set collision based on index as requested
	                    if (i >= 12 && i <= 25 || i == 40 || i == 41) { // Adjusted collision indices
	                        tile[i].collision = true;
	                    }
	                }
	            } catch (IOException e) {
	                System.err.println("Error loading " + tilePaths[i] + " at index " + i + ": " + e.getMessage());
	                 e.printStackTrace();
			}
		}
	        
	}

	// Enchantment
//	public void setup(int index, String imageName, boolean collision) {
//		UtilityTool uTool = new UtilityTool();
//
//		try {
//			tile[index] = new Tile(); // Use the index parameter here
//			tile[index].image = ImageIO.read(getClass().getResourceAsStream("/tiles/" + imageName + ".png"));
//
//			if (tile[index].image == null) {
//				System.out.println("Error: " + imageName + ".png not found");
//			} else {
//				tile[index].image = uTool.scaleImage(tile[index].image, gp.tileSize, gp.tileSize);
//				tile[index].collision = collision;
//				System.out.println("Tile loaded: " + imageName);
//			}
//		} catch (IOException e) {
//			System.out.println("Exception while loading tile: " + imageName);
//			e.printStackTrace();
//		}
//	}

	private void loadMap(String filePath) {
		try {
			InputStream is = getClass().getResourceAsStream(filePath);
			if (is == null) {
				System.out.println("Error: Map file not found: " + filePath);
				return;
			}
			BufferedReader br = new BufferedReader(new InputStreamReader(is));

			for (int row = 0; row < gp.maxWorldRow; row++) {
				String line = br.readLine();
				if (line == null)
					break; // Prevent null pointer exception
				String[] numbers = line.split(" ");
				for (int col = 0; col < gp.maxWorldCol; col++) {
					if (col < numbers.length) {
						mapTileNum[col][row] = Integer.parseInt(numbers[col]);
					}
				}
			}
			br.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void draw(Graphics2D g2) {
		int worldCol = 0;
		int worldRow = 0;

		while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {
			int tileNum = mapTileNum[worldCol][worldRow];
			if (tile[tileNum] != null && tile[tileNum].image != null) {
				int worldX = worldCol * gp.tileSize;
				int worldY = worldRow * gp.tileSize;

				// Camera clamping to prevent black screen
//                int cameraX = Math.max(0, Math.min(gp.player.worldX - gp.player.screenX, gp.maxWorldCol * gp.tileSize - gp.screenWidth));
//                int cameraY = Math.max(0, Math.min(gp.player.worldY - gp.player.screenY, gp.maxWorldRow * gp.tileSize - gp.screenHeight));

//                int screenX = worldX - cameraX;
//                int screenY = worldY - cameraY;

//                if (worldX + gp.tileSize > cameraX &&
//                    worldX - gp.tileSize < cameraX + gp.screenWidth &&
//                    worldY + gp.tileSize > cameraY &&
//                    worldY - gp.tileSize < cameraY + gp.screenHeight) {
//                    g2.drawImage(tile[tileNum].image, screenX, screenY, gp.tileSize, gp.tileSize, null);
//                }

				int screenX = worldX - gp.player.worldX + gp.player.screenX;
				int screenY = worldY - gp.player.worldY + gp.player.screenY;

				if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX
						&& worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
						&& worldY + gp.tileSize > gp.player.worldY - gp.player.screenY
						&& worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

					g2.drawImage(tile[tileNum].image, screenX, screenY, gp.tileSize, gp.tileSize, null);
				}

			}

			worldCol++;
			if (worldCol == gp.maxWorldCol) {
				worldCol = 0;
				worldRow++;
			}
		}
	}
}
