package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Chest extends Entity {

	public OBJ_Chest(GamePanel gp) {
		super();
		name = "chest";
		down1 = setup("/objects/chest");
	}
}
