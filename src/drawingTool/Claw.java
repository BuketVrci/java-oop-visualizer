package drawingTool;

import java.awt.Graphics;

public class Claw {
    private static final int CLAW_SPACING = 5;
    private static final int CLAW_HEIGHT = 5;
    
    public Claw() {
    }

    public void drawAt(int left, int bottom) {
        Graphics g = Drawing.pen();
        
        drawSingleClaw(g, left + Drawing.scale(CLAW_SPACING), bottom);
        drawSingleClaw(g, left + Drawing.scale(2 * CLAW_SPACING), bottom);
        drawSingleClaw(g, left + Drawing.scale(3 * CLAW_SPACING), bottom);
    }
    
    private void drawSingleClaw(Graphics g, int x, int bottom) {
        g.drawLine(x, bottom, x, bottom - Drawing.scale(CLAW_HEIGHT));
    }
}