package drawingTool;

import java.awt.Graphics;

public class Scale {
	private static final int SCALE_WIDTH = 20;
    private static final int SCALE_HEIGHT = 20;
    private static final int ARC_START_ANGLE = 0;
    private static final int ARC_EXTENT = 180;
    
    public Scale() {
    }

    public void drawAt(int left, int bottom) {
        Graphics g = Drawing.pen();
        g.drawArc(
            left, 
            bottom, 
            Drawing.scale(SCALE_WIDTH), 
            Drawing.scale(SCALE_HEIGHT), 
            ARC_START_ANGLE, 
            ARC_EXTENT
        );
    }
}