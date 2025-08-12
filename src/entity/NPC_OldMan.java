package entity;

import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import main.GamePanel;

public class NPC_OldMan extends Entity {

	public NPC_OldMan(GamePanel gp) {
		super();

		direction = "down";
		speed = 1;

		getImage();
		setDialouge();

	}

	public void setDialouge() {
		dialouges[0] = "Hello, traveler!";
		dialouges[1] = "The world is full of mysteries. \nKeep exploring!";
		dialouges[2] = "I used to be a great WIZARD but now...\nI'm a bit too old for that adventure.";
		dialouges[3] = "Take care, and may fortune favor you!";

	}

	public void getImage() {
		try {
			up1 = ImageIO.read(getClass().getResourceAsStream("/npc/oldman_up_1.png"));
			up2 = ImageIO.read(getClass().getResourceAsStream("/npc/oldman_up_2.png"));
			down1 = ImageIO.read(getClass().getResourceAsStream("/npc/oldman_down_1.png"));
			down2 = ImageIO.read(getClass().getResourceAsStream("/npc/oldman_down_2.png"));
			right1 = ImageIO.read(getClass().getResourceAsStream("/npc/oldman_right_1.png"));
			right2 = ImageIO.read(getClass().getResourceAsStream("/npc/oldman_right_2.png"));
			left1 = ImageIO.read(getClass().getResourceAsStream("/npc/oldman_left_1.png"));
			left2 = ImageIO.read(getClass().getResourceAsStream("/npc/oldman_left_2.png"));
		} catch (IOException e) {
			System.err.println("Error loading images: " + e.getMessage());
			e.printStackTrace();
		}
	}

	public void setAction() { // this setAction will overwrite the setAction in Entity class which will be
								// default if any changes are there they will be done through here

		actionLockCounter++;

		if (actionLockCounter == 120) {

			Random random = new Random();
			int i = random.nextInt(100) + 1; // be default it will take 0 to 99 values but by adding one it takes 1 to
												// 100 values

			if (i <= 25) {
				direction = "up";
			}
			if (i > 25 && i <= 50) {
				direction = "down";
			}
			if (i > 50 && i <= 75) {
				direction = "left";
			}
			if (i > 75 && i <= 100) {
				direction = "right";
			}

			actionLockCounter = 0;
		}
	}

	public void speak() {
		super.speak();
	}
}