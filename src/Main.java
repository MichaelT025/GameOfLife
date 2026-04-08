import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        GameOfLife game = new GameOfLife(426, 240);
        GamePanel panel = new GamePanel(game, 6);
        JFrame frame = new JFrame("Game of Life");
        frame.add(panel, BorderLayout.CENTER);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel label = new JLabel("Generation: " + game.getGeneration());
        JButton button = new JButton("Reset");
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(label, BorderLayout.WEST);
        bottomPanel.add(button, BorderLayout.EAST);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        panel.onTick=()-> label.setText("Generation: " + game.getGeneration());
        button.addActionListener(e -> {
            game.seed();
            game.setGeneration(0);
            panel.repaint();
        });
        frame.setVisible(true);
    }
    
}
