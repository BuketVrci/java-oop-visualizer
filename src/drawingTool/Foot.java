package drawingTool;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

public class Foot {
	private static final int FOOT_WIDTH = 20;
    private static final int FOOT_HEIGHT = 5;
    private static final int TOE_SPACING = 5;
    private static final int TOE_LENGTH = 5;
    private static final Color FOOT_COLOR = new Color(170, 215, 81);
    
    public Foot() {
    }

    public void drawAt(int left, int bottom) {
        Graphics g = Drawing.pen();
        
        // Create foot shape
        Polygon foot = createFootShape(left, bottom);
        
        // Fill foot
        g.setColor(FOOT_COLOR);
        g.fillPolygon(foot);
        
        // Draw foot outline
        g.setColor(Color.BLACK);
        g.drawPolygon(foot);
        
        // Draw toes
        drawToes(g, left, bottom);
    }
    
    private Polygon createFootShape(int left, int bottom) {
        Polygon foot = new Polygon();
        foot.addPoint(left, bottom);
        foot.addPoint(left + Drawing.scale(FOOT_WIDTH), bottom);
        foot.addPoint(left + Drawing.scale(FOOT_WIDTH), bottom + Drawing.scale(FOOT_HEIGHT));
        foot.addPoint(left, bottom + Drawing.scale(FOOT_HEIGHT));
        return foot;
    }
    
    private void drawToes(Graphics g, int left, int bottom) {
        for (int i = 1; i <= 3; i++) {
            int toeX = left + Drawing.scale(i * TOE_SPACING);
            g.drawLine(toeX, bottom + Drawing.scale(FOOT_HEIGHT), 
                      toeX, bottom + Drawing.scale(FOOT_HEIGHT + TOE_LENGTH));
        }
    }
}
