package drawingTool;

import java.awt.Color;
import java.awt.Graphics;

public class Leg {
	 	protected static final int LEG_WIDTH = 15;
	    protected static final int LEG_HEIGHT = 20;
	    protected static final int FOOT_OFFSET_X = -2;
	    protected static final int FOOT_OFFSET_Y = 20;
	    protected static final Color LEG_COLOR = new Color(170, 215, 81);
	    
	    protected Foot foot; // composite
	    protected Color legColor;
	    public Leg() {
	        foot = new Foot();
	        legColor = LEG_COLOR;
	    }

	    public void drawAt(int left, int bottom) {
	        Graphics g = Drawing.pen();
	        
	        // Draw leg
	        g.setColor(legColor); 
	        g.fillRect(left, bottom, Drawing.scale(LEG_WIDTH), Drawing.scale(LEG_HEIGHT));
	        
	        // Draw leg outline
	        g.setColor(Color.BLACK);
	        g.drawRect(left, bottom, Drawing.scale(LEG_WIDTH), Drawing.scale(LEG_HEIGHT));
	        
	        // Draw foot
	        foot.drawAt(left + Drawing.scale(FOOT_OFFSET_X), bottom + Drawing.scale(FOOT_OFFSET_Y));
	    }
	}