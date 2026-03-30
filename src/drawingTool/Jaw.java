package drawingTool;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

public class Jaw {
	private static final int JAW_POINT1_X = -40;
    private static final int JAW_POINT1_Y = 0;
    private static final int JAW_POINT2_X = 30;
    private static final int JAW_POINT2_Y = -5;
    private static final int JAW_POINT3_X = 60;
    private static final int JAW_POINT3_Y = 5;
    private static final int JAW_POINT4_X = -40;
    private static final int JAW_POINT4_Y = 10;
    private static final Color JAW_COLOR = new Color(220, 220, 150);
    
    private boolean isSmiling;
    
    public Jaw() {
    	this(false);
    }
    
    public Jaw(boolean isSmiling) {
    	this.isSmiling = isSmiling;
    }

    public void drawAt(int left, int bottom) {
        Graphics g = Drawing.pen();
        
        // Create jaw shape
        Polygon mouth = createJawShape(left, bottom);
        
        // Fill jaw
        g.setColor(JAW_COLOR); 
        g.fillPolygon(mouth);
        
        // Draw jaw outline
        g.setColor(Color.BLACK);
        g.drawPolygon(mouth);
    }
    
    private Polygon createJawShape(int left, int bottom) {
        Polygon mouth = new Polygon();
        
        if(isSmiling) { //smiling
        mouth.addPoint(left + Drawing.scale(JAW_POINT1_X), bottom + Drawing.scale(JAW_POINT1_Y));
        mouth.addPoint(left + Drawing.scale(JAW_POINT2_X), bottom + Drawing.scale(JAW_POINT2_Y-5));
        mouth.addPoint(left + Drawing.scale(JAW_POINT3_X), bottom + Drawing.scale(JAW_POINT3_Y));
        mouth.addPoint(left + Drawing.scale(JAW_POINT4_X), bottom + Drawing.scale(JAW_POINT4_Y));
        }else {
            mouth.addPoint(left + Drawing.scale(JAW_POINT1_X), bottom + Drawing.scale(JAW_POINT1_Y));
            mouth.addPoint(left + Drawing.scale(JAW_POINT2_X), bottom + Drawing.scale(JAW_POINT2_Y));
            mouth.addPoint(left + Drawing.scale(JAW_POINT3_X), bottom + Drawing.scale(JAW_POINT3_Y));
            mouth.addPoint(left + Drawing.scale(JAW_POINT4_X), bottom + Drawing.scale(JAW_POINT4_Y));
        }
        return mouth;
    }
}