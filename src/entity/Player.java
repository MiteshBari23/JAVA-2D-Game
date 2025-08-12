package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.KeyHandler;
import main.UtilityTool;

public class Player extends Entity {
	KeyHandler keyH;

	public final int screenX;
	public final int screenY;
	int standCounter = 0;

	public Player(GamePanel gp, KeyHandler keyH) {

		super();
		this.keyH = keyH;

		screenX = gp.screenWidth / 2 - (gp.tileSize / 2);
		screenY = gp.screenHeight / 2 - (gp.tileSize / 2);

		solidArea = new Rectangle(8, 14, 30, 30);
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		setDefaultValue();
		getPlayerImage();
	}

	public void setDefaultValue() {
		worldX = gp.tileSize * 23;
		worldY = gp.tileSize * 21;

		speed = 4;
		direction = "down";
		
		//PLAYER STATUS
		maxLife = 6;
		life = maxLife;
		
	}

	public void getPlayerImage() {
		try {
			System.out.println("Loading player images...");
			up1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_up_1.png"));
			up2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_up_2.png"));
			down1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_down_1.png"));
			down2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_down_2.png"));
			right1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_right_1.png"));
			right2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_right_2.png"));
			left1 = ImageIO.read(getClass().getResourceAsStream("/player/boy_left_1.png"));
			left2 = ImageIO.read(getClass().getResourceAsStream("/player/boy_left_2.png"));
		} catch (IOException e) {
			System.err.println("Error loading images: " + e.getMessage());
			e.printStackTrace();
		}
	}

//		up1 = setup("boy_up_1");
//		up2 = setup("boy_up_2");
//		down1 = setup("boy_down_1");
//		down2 = setup("boy_down_2");
//		right1 = setup("boy_right_1");
//		right2 = setup("boy_right_2");
//		left1 = setup("boy_left_1");
//		left2 = setup("boy_left_2");

	// Enhancement to make game more stable
//	public BufferedImage setup(String imageName) {
//		UtilityTool uTool = new UtilityTool();
//		BufferedImage image = null;
//
//		try {
//			image = ImageIO.read(getClass().getResourceAsStream("/player/" + imageName + ".png"));
//			image = uTool.scaleImage(image, gp.tileSize, gp.tileSize);
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//		return image;
//	}

	public void update() {
		// PLAYER AND NPC INTERACTION WHEN ENTER IS PRESSED
		if (keyH.enterPressed) {
			int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
			interactNPC(npcIndex);
		}

		if (keyH.upPressed == true || keyH.downPressed == true || keyH.rightPressed == true
				|| keyH.leftPressed == true) {
			if (keyH.upPressed == true) {
				direction = "up";
			} else if (keyH.downPressed == true) {
				direction = "down";
			} else if (keyH.leftPressed == true) {
				direction = "left";
			} else if (keyH.rightPressed == true) {
				direction = "right";
			} else {
				standCounter++;
				if (standCounter == 20) {
					spriteNum = 1;
					standCounter = 0;
				}
			}

			// Check tile collision
			collisionOn = false;
			gp.cChecker.checkTile(this);

			// Check object collision
			int objIndex = gp.cChecker.checkObject(this, true);
			pickUpObject(objIndex);

			//CHECK EVENT 
			gp.eHandler.checkEvent();
			
			
			gp.keyH.enterPressed = false;
			
			// CHECK NPC COLLISION
			int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
			interactNPC(npcIndex);

			// If collision is false player can move
			if (collisionOn == false) {
				switch (direction) {
				case "up":
					worldY -= speed;
					break;
				case "down":
					worldY += speed;
					break;
				case "left":
					worldX -= speed;
					break;
				case "right":
					worldX += speed;
					break;
				}
			}

			spriteCounter++;
			if (spriteCounter > 12) {
				if (spriteNum == 1) {
					spriteNum = 2;
				} else if (spriteNum == 2) {
					spriteNum = 1;
				}
				spriteCounter = 0;
			}
		}

	}

	// For powerups and obj effects
	public void pickUpObject(int i) {
		if (i != 999) {

		}
	}

	// For entity interaction
	public void interactNPC(int i) {
		if (i != 999) {
			if (gp.keyH.enterPressed == true) {
				gp.gameState = gp.dialougeState;
				gp.npc[i].speak();
			}
		}

	}

	public void draw(Graphics2D g2) {
		BufferedImage image = null;

		switch (direction) {
		case "up":
			if (spriteNum == 1) {
				image = up1;
			}
			if (spriteNum == 2) {
				image = up2;
			}
			break;
		case "down":
			if (spriteNum == 1) {
				image = down1;
			}
			if (spriteNum == 2) {
				image = down2;
			}
			break;
		case "right":
			if (spriteNum == 1) {
				image = right1;
			}
			if (spriteNum == 2) {
				image = right2;
			}
			break;
		case "left":
			if (spriteNum == 1) {
				image = left1;
			}
			if (spriteNum == 2) {
				image = left2;
			}
			break;
		default:
			if (spriteNum == 1) {
				image = down1;
			}
			if (spriteNum == 2) {
				image = down2;
			}
			break;
		}
		g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
		System.out.println();
	}
}
