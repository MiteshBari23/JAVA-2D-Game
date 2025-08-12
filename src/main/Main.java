package main;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //can close with X on top of window
        window.setResizable(false);
        window.setTitle("Whispers of Dawn");

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);
        window.pack();
        
        gamePanel.setupGame();
        window.setLocationRelativeTo(null); // by defalult window will be in the middle of screen
        window.setVisible(true);

        gamePanel.startGameThread();
    }
}
