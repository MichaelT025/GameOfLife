import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        GameOfLife game = new GameOfLife(426, 240);
        GamePanel panel = new GamePanel(game, 6);
        JFrame frame = new JFrame("Game of Life");
        frame.add(panel);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    
}
