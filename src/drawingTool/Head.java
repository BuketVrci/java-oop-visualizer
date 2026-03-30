package drawingTool;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

public class Head {
    private static final int HEAD_POINT1_X = -40;
    private static final int HEAD_POINT1_Y = 30;
    private static final int HEAD_POINT2_X = 100;
    private static final int HEAD_POINT2_Y = 10;
    private static final int HEAD_POINT3_X = 80;
    private static final int HEAD_POINT3_Y = 50;
    private static final int HEAD_POINT4_X = -40;
    private static final int HEAD_POINT4_Y = 50;
    private static final int EYE_OFFSET_X = 50;
    private static final int EYE_OFFSET_Y = 10;
    private static final int JAW_OFFSET_X = 0;
    private static final int JAW_OFFSET_Y = 35;
    private static final int TEETH_OFFSET_X = -40;
    private static final int TEETH_OFFSET_Y = 35;
    private static final Color HEAD_COLOR = new Color(170, 215, 81);

    private Eye eye;
    private Jaw jaw;
    private Teeth teeth;
    
    private boolean isSmiling;
    private boolean isSleeping;
    
    public Head() {
        this(false, false);
    }
    
    public Head(boolean isSmiling, boolean isSleeping) {
        eye = new Eye();
        jaw = new Jaw(isSmiling);
        teeth = new Teeth();
        this.isSmiling = isSmiling;
        this.isSleeping = isSleeping;
    }

    public void drawAt(int left, int bottom) {
        Graphics g = Drawing.pen();
        
        // Create head shape
        Polygon headShape = createHeadShape(left, bottom);
        
        // Fill head
        g.setColor(HEAD_COLOR); 
        g.fillPolygon(headShape);
        
        // Draw head outline
        g.setColor(Color.BLACK);
        g.drawPolygon(headShape);
        
        // Draw components
        if(isSleeping) {
            drawSleepingEye(left + Drawing.scale(EYE_OFFSET_X), bottom + Drawing.scale(EYE_OFFSET_Y));
        } else if(isSmiling) {
            eye.drawHappyEye(left + Drawing.scale(EYE_OFFSET_X), bottom + Drawing.scale(EYE_OFFSET_Y));
        } else {
            eye.drawAt(left + Drawing.scale(EYE_OFFSET_X), bottom + Drawing.scale(EYE_OFFSET_Y));
        }
        
        jaw.drawAt(left + Drawing.scale(JAW_OFFSET_X), bottom + Drawing.scale(JAW_OFFSET_Y));
        teeth.drawAt(left + Drawing.scale(TEETH_OFFSET_X), bottom + Drawing.scale(TEETH_OFFSET_Y));
    }
    
    private void drawSleepingEye(int left, int bottom) {
        Graphics g = Drawing.pen();
        g.setColor(Color.BLACK);
        
        g.drawArc(left, bottom + Drawing.scale(8), Drawing.scale(20), Drawing.scale(8), 0, 180);
        
        g.drawString("Z", left + Drawing.scale(25), bottom + Drawing.scale(5));
        g.drawString("z", left + Drawing.scale(30), bottom - Drawing.scale(5));
    }
    
    private Polygon createHeadShape(int left, int bottom) {
        Polygon headShape = new Polygon();
        headShape.addPoint(left + Drawing.scale(HEAD_POINT1_X), bottom + Drawing.scale(HEAD_POINT1_Y));
        headShape.addPoint(left + Drawing.scale(HEAD_POINT2_X), bottom + Drawing.scale(HEAD_POINT2_Y));
        headShape.addPoint(left + Drawing.scale(HEAD_POINT3_X), bottom + Drawing.scale(HEAD_POINT3_Y));
        headShape.addPoint(left + Drawing.scale(HEAD_POINT4_X), bottom + Drawing.scale(HEAD_POINT4_Y));
        return headShape;
    }
    
    public void drawDetails(int left, int bottom) {
        drawAt(left, bottom);
        Graphics g = Drawing.pen();
        g.setColor(Color.BLACK);
    }
}