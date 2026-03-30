package drawingTool;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

public class Tail {
	private static final int TAIL_START_X = 10;
    private static final int TAIL_START_Y = 35;
    private static final int ZIGZAG_UPPER_Y = 20;
    private static final int ZIGZAG_LOWER_Y = 50;
    private static final int ZIGZAG_WIDTH = 20;
    private static final int ZIGZAG_SEGMENTS = 11;
    private static final Color TAIL_COLOR = new Color(170, 215, 81);
    
    private boolean hasStripes;
    	
    public Tail() {
        this(false);
    }
    
    public Tail(boolean hasStripes) {
    	this.hasStripes = hasStripes;
    }

    public void drawAt(int left, int bottom) {
        Graphics g = Drawing.pen();
        
        // Create zigzag tail shape
        Polygon zigzagTail = createTailShape(left, bottom);
        
        // Fill tail
        g.setColor(TAIL_COLOR); 
        g.fillPolygon(zigzagTail);
        
        // Draw tail outline
        g.setColor(Color.BLACK);
        g.drawPolygon(zigzagTail);
    }
    
    private Polygon createTailShape(int left, int bottom) {
        Polygon zigzagTail = new Polygon();
        zigzagTail.addPoint(left + Drawing.scale(TAIL_START_X), bottom + Drawing.scale(TAIL_START_Y));
        
        for (int i = 1; i <= ZIGZAG_SEGMENTS; i++) {
            int x = left + Drawing.scale(i * ZIGZAG_WIDTH);
            int y;
            
            if (i % 2 == 1) {
                // Upper point
                y = bottom + Drawing.scale(ZIGZAG_UPPER_Y);
            } else {
                // Lower point
                y = bottom + Drawing.scale(ZIGZAG_LOWER_Y);
            }
            
            zigzagTail.addPoint(x, y);
        }
        
        return zigzagTail;
    }

	public void drawRepeat(int left, int bottom) {
		// TODO Auto-generated method stub
		drawAt(left,bottom);
        Graphics g = Drawing.pen();
        g.setColor(TAIL_COLOR);

        //I am tired do a loop method for drawing stripes across the tail
	}
	//do I need a helper method? check later
}