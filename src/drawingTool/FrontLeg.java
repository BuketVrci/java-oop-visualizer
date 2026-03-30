package drawingTool;

import java.awt.Color;
import java.awt.Graphics;

public class FrontLeg extends Leg {
	private static final int FRONT_LEG_WIDTH = 13; 
    private static final int MUSCLE_POSITION = 5;
    private static final Color FRONT_LEG_COLOR = new Color(180, 220, 90);

    public FrontLeg() {
        super(); 
        legColor = FRONT_LEG_COLOR;
    }
    
    @Override
    public void drawAt(int left, int bottom) {
        super.drawAt(left, bottom);
        
        Graphics g = Drawing.pen();
        g.setColor(Color.BLACK);
        
        g.drawLine(
            left + Drawing.scale(MUSCLE_POSITION), 
            bottom, 
            left + Drawing.scale(MUSCLE_POSITION), 
            bottom + Drawing.scale(LEG_HEIGHT)
        );
    }
    
}
