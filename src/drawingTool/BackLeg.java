package drawingTool;

import java.awt.Color;
import java.awt.Graphics;

public class BackLeg extends Leg {

	private static final int BACK_LEG_WIDTH = 17; 
    private static final int MUSCLE_LINE_Y = 10;
    private static final Color BACK_LEG_COLOR = new Color(160, 205, 75); 
    
    public BackLeg() {
    	super();
    	
    	legColor = BACK_LEG_COLOR;
    }
    @Override
    public void drawAt(int left, int bottom) {
        super.drawAt(left, bottom);
        
        Graphics g = Drawing.pen();
        g.setColor(Color.BLACK);
        
        g.drawLine(
            left, 
            bottom + Drawing.scale(MUSCLE_LINE_Y), 
            left + Drawing.scale(LEG_WIDTH), 
            bottom + Drawing.scale(MUSCLE_LINE_Y)
        );
    }
}
