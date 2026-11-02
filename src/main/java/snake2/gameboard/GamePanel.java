package snake2.gameboard;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JPanel;

/** Starting game panel for Samed and Leard. */
public class GamePanel extends JPanel {
    public GamePanel() {
        setPreferredSize(new Dimension(640, 480));
        setBackground(new Color(24, 28, 24));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        graphics.setColor(Color.WHITE);
        graphics.drawString("Snake 2 - shared project skeleton", 24, 36);
    }
}
