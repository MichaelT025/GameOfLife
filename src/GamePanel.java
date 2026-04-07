import java.awt.*;
import javax.swing.*;

public class GamePanel extends JPanel {
    GameOfLife game;
    int cellSize;
    Timer timer;
    
    public GamePanel(GameOfLife game, int cellSize) {
        this.game = game;
        this.cellSize = cellSize;
        setBackground(new Color(40, 40, 45));
        timer = new Timer(120, e -> {
            game.tick();
            repaint();
        });
        timer.start();
    }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(new Color(200, 200, 190));
        
        for(int i = 0; i < game.getHeight(); i++){
            for(int j = 0; j < game.getWidth(); j++){
                if(game.isAlive(i, j)){
                    g.fillRect(j * cellSize, i * cellSize, cellSize, cellSize);
                }
            }
        }
    }
}
