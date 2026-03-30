package drawingTool;

import java.awt.Color;
import java.awt.Graphics;

public class Eye {
	private static final int EYE_WIDTH = 20;
    private static final int EYE_HEIGHT = 20;
    private static final int PUPIL_OFFSET = 5;
    private static final int PUPIL_SIZE = 10;
	
	public Eye() {
	}

	public void drawAt(int left, int bottom) {
        Graphics g = Drawing.pen();
        
        g.setColor(Color.WHITE);
        g.fillOval(left, bottom, Drawing.scale(EYE_WIDTH), Drawing.scale(EYE_HEIGHT));
        
        g.setColor(Color.BLACK);
        g.drawOval(left, bottom, Drawing.scale(EYE_WIDTH), Drawing.scale(EYE_HEIGHT));
        
        g.setColor(Color.BLACK);
        g.fillOval(left + Drawing.scale(PUPIL_OFFSET), bottom + Drawing.scale(PUPIL_OFFSET), 
                  Drawing.scale(PUPIL_SIZE), Drawing.scale(PUPIL_SIZE));
    }
	public void drawHappyEye(int left, int bottom) {
		Graphics g = Drawing.pen();
		
        g.setColor(Color.WHITE);
        g.fillOval(left, bottom, Drawing.scale(EYE_WIDTH), Drawing.scale(EYE_HEIGHT));
        g.setColor(Color.BLACK);
        g.drawOval(left, bottom, Drawing.scale(EYE_WIDTH), Drawing.scale(EYE_HEIGHT));
        
        g.setColor(Color.BLACK);
        g.fillOval(left + Drawing.scale(PUPIL_OFFSET), bottom + Drawing.scale(PUPIL_OFFSET - 2), 
                  Drawing.scale(PUPIL_SIZE), Drawing.scale(PUPIL_SIZE));
        
        // A bit curve to eye to make it different eye (happy)
        g.drawArc(left + Drawing.scale(3), bottom + Drawing.scale(12), 
                 Drawing.scale(EYE_WIDTH - 6), Drawing.scale(5), 0, 180);
	}
}