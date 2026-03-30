package drawingTool;

import java.awt.Graphics;

public class Teeth {
	private static final int TEETH_COUNT = 7;
    private static final int TOOTH_WIDTH = 10;
    private static final int TOOTH_DEPTH = 5;
    
    public Teeth() {
        // No properties to initialize
    }

    public void drawAt(int left, int bottom) {
        Graphics g = Drawing.pen();
        
        // Draw teeth
        for (int i = 0; i < TEETH_COUNT; i++) {
            drawSingleTooth(g, left, bottom, i);
        }
    }
    
    private void drawSingleTooth(Graphics g, int left, int bottom, int index) {
        int toothX = left + Drawing.scale(index * TOOTH_WIDTH);
        int toothEndX = toothX + Drawing.scale(TOOTH_WIDTH / 2);
        int toothEndY = bottom + Drawing.scale(TOOTH_DEPTH);
        
        g.drawLine(toothX, bottom, toothEndX, toothEndY);
    }
}