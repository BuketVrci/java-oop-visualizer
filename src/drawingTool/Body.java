package drawingTool;

import java.awt.Color;
import java.awt.Graphics;

public class Body {
    private static final int BODY_WIDTH = 350;
    private static final int BODY_HEIGHT = 70;
    private static final int SCALE_START_X = 70;
    private static final int SCALE_Y_OFFSET = -2;
    private static final int SCALE_WIDTH = 20;
    private static final Color DEFAULT_BODY_COLOR = new Color(170, 215, 81);
    
    private static final int SPOT_SIZE = 8;
    private static final int SPOT_COUNT = 6;
    private static final Color SPOT_COLOR = new Color(120, 150, 60);
    
    private Scale scale1, scale2, scale3, scale4, scale5;
    private Scale scale6, scale7, scale8, scale9, scale10;

    private boolean hasScales;
    private boolean hasSpots;
    private Color bodyColor;
    
    public Body() {
        this(true, false, null);
    }
    
    public Body(boolean hasScales, boolean hasSpots, Color customColor) {
        // Initialize scales
        scale1 = new Scale(); scale2 = new Scale(); scale3 = new Scale();
        scale4 = new Scale(); scale5 = new Scale(); scale6 = new Scale();
        scale7 = new Scale(); scale8 = new Scale(); scale9 = new Scale();
        scale10 = new Scale();
        
        this.hasScales = hasScales;
        this.hasSpots = hasSpots;
        this.bodyColor = (customColor != null) ? customColor : DEFAULT_BODY_COLOR;
    }

    public void drawAt(int left, int bottom) {
        Graphics g = Drawing.pen();
        
        // Draw body
        g.setColor(bodyColor); 
        g.fillOval(left, bottom, Drawing.scale(BODY_WIDTH), Drawing.scale(BODY_HEIGHT));

        g.setColor(Color.BLACK);
        g.drawOval(left, bottom, Drawing.scale(BODY_WIDTH), Drawing.scale(BODY_HEIGHT));

        if(hasScales) {
            drawScales(left, bottom);
        }
        
        if(hasSpots) {
            drawSpots(left, bottom);
        }
    }
    
    private void drawScales(int left, int bottom) {
        int startX = left + Drawing.scale(SCALE_START_X);
        int scaleWidth = Drawing.scale(SCALE_WIDTH);
        
        scale1.drawAt(startX, bottom + Drawing.scale(SCALE_Y_OFFSET));
        scale2.drawAt(startX + scaleWidth, bottom + Drawing.scale(SCALE_Y_OFFSET));
        scale3.drawAt(startX + 2 * scaleWidth, bottom + Drawing.scale(SCALE_Y_OFFSET));
        scale4.drawAt(startX + 3 * scaleWidth, bottom + Drawing.scale(SCALE_Y_OFFSET));
        scale5.drawAt(startX + 4 * scaleWidth, bottom + Drawing.scale(SCALE_Y_OFFSET));
        scale6.drawAt(startX + 5 * scaleWidth, bottom + Drawing.scale(SCALE_Y_OFFSET));
        scale7.drawAt(startX + 6 * scaleWidth, bottom + Drawing.scale(SCALE_Y_OFFSET));
        scale8.drawAt(startX + 7 * scaleWidth, bottom + Drawing.scale(SCALE_Y_OFFSET));
        scale9.drawAt(startX + 8 * scaleWidth, bottom + Drawing.scale(SCALE_Y_OFFSET));
        scale10.drawAt(startX + 9 * scaleWidth, bottom + Drawing.scale(SCALE_Y_OFFSET));
    }
    
    private void drawSpots(int left, int bottom) {
        Graphics g = Drawing.pen();
        g.setColor(SPOT_COLOR);
        
        // Draw spots at various positions on the body
        int[] spotX = {120, 180, 240, 280, 150, 210};
        int[] spotY = {15, 25, 20, 35, 45, 40};
        
        for(int i = 0; i < SPOT_COUNT && i < spotX.length; i++) {
            g.fillOval(
                left + Drawing.scale(spotX[i]), 
                bottom + Drawing.scale(spotY[i]), 
                Drawing.scale(SPOT_SIZE), 
                Drawing.scale(SPOT_SIZE)
            );
        }
    }
}