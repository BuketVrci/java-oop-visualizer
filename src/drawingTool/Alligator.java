package drawingTool;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.Color;

public class Alligator implements LocatedRectangle {
    private static final int Head_Offset_X = 0;
    private static final int Head_Offset_Y = 5;
    private static final int Body_Offset_X = 80;
    private static final int Body_Offset_Y = 0;
    private static final int Tail_Offset_X = 420;
    private static final int Tail_Offset_Y = 0;
    private static final int Front_Legs_Y_Offset = 55;
    private static final int Front_Left_Leg_X_Offset = 160;
    private static final int Front_Right_Leg_X_Offset = 200;
    private static final int Back_Legs_Y_Offset = 55; 
    private static final int Back_Left_Leg_X_Offset = 300;
    private static final int Back_Right_Leg_X_Offset = 340;

    private static final int ALLIGATOR_WIDTH = 550;
    private static final int ALLIGATOR_HEIGHT = 150; 								
    
    //composite relationships
    private Head head;
    private Body body;
    private Tail tail;
    private FrontLeg frontLeftLeg;
    private FrontLeg frontRightLeg;
    private BackLeg backLeftLeg;
    private BackLeg backRightLeg;
    
    // Variation properties
    private boolean hasScales;
    private boolean isSmiling;
    private boolean hasStripes;
    private boolean isSleeping;
    private boolean hasSpots;
    private AlligatorSize size;
    private Color customColor; 
    private Point position;
    
    public enum AlligatorSize {
        SMALL(0.7), MEDIUM(1.0), LARGE(1.3);
        
        private final double scaleFactor;
        
        AlligatorSize(double scaleFactor) {
            this.scaleFactor = scaleFactor;
        }
        
        public double getScaleFactor() {
            return scaleFactor;
        }
    }

    public Alligator() {
        this(false, false, false, false, false, AlligatorSize.MEDIUM, null);
    }
  
    public Alligator(Point position, int radius) {
    	this.position=position;
		int rectangleSide = radius*6/32;
    }
    
    public Alligator(boolean hasScales, boolean isSmiling, boolean hasStripes, 
                    boolean isSleeping, boolean hasSpots, AlligatorSize size, Color customColor) {
        this.hasScales = hasScales;
        this.isSmiling = isSmiling;
        this.hasStripes = hasStripes;
        this.isSleeping = isSleeping;
        this.hasSpots = hasSpots;
        this.size = size;
        this.customColor = customColor;
        
        head = new Head(isSmiling, isSleeping);
        body = new Body(hasScales, hasSpots, customColor);
        tail = new Tail(hasStripes);
        frontLeftLeg = new FrontLeg();
        frontRightLeg = new FrontLeg();
        backLeftLeg = new BackLeg();
        backRightLeg = new BackLeg();
        
        position = new Point(0, 0);
    }
    
    public void drawAt(int left, int bottom, boolean details) {
        position = new Point(left, bottom);
        
        double oldScale = Drawing.getScale();
        Drawing.setScale(oldScale * size.getScaleFactor());
        
        int scaledLeft = Drawing.scale(left);
        int scaledBottom = Drawing.scale(bottom);
        
        body.drawAt(scaledLeft + Drawing.scale(Body_Offset_X), scaledBottom + Drawing.scale(Body_Offset_Y));
        
        if(details) {
            head.drawDetails(scaledLeft + Drawing.scale(Head_Offset_X), scaledBottom + Drawing.scale(Head_Offset_Y));
        } else {
            head.drawAt(scaledLeft + Drawing.scale(Head_Offset_X), scaledBottom + Drawing.scale(Head_Offset_Y));
        }
        
        if(details) {
            tail.drawRepeat(scaledLeft + Drawing.scale(Tail_Offset_X), scaledBottom + Drawing.scale(Tail_Offset_Y));
        } else {
            tail.drawAt(scaledLeft + Drawing.scale(Tail_Offset_X), scaledBottom + Drawing.scale(Tail_Offset_Y));
        }
        
        frontLeftLeg.drawAt(scaledLeft + Drawing.scale(Front_Left_Leg_X_Offset), scaledBottom + Drawing.scale(Front_Legs_Y_Offset));
        frontRightLeg.drawAt(scaledLeft + Drawing.scale(Front_Right_Leg_X_Offset), scaledBottom + Drawing.scale(Front_Legs_Y_Offset));
        backLeftLeg.drawAt(scaledLeft + Drawing.scale(Back_Left_Leg_X_Offset), scaledBottom + Drawing.scale(Back_Legs_Y_Offset));
        backRightLeg.drawAt(scaledLeft + Drawing.scale(Back_Right_Leg_X_Offset), scaledBottom + Drawing.scale(Back_Legs_Y_Offset));
        
        // Restore original scale
        Drawing.setScale(oldScale);
    }
    
    public void setPosition(int left, int bottom) {
        position = new Point(left, bottom);
    }
    
    public void drawAt(int left, int bottom) {
        position = new Point(left, bottom);
        boolean showDetails = RandomNumber.between(0, 1) == 1;
        drawAt(left, bottom, showDetails);
    }
   
    public boolean hasScales() { 
    	return hasScales; 
    	}
    public boolean isSmiling() { 
    	return isSmiling; 
    	}
    public boolean hasStripes() { 
    	return hasStripes; 
    	}
    public boolean isSleeping() { 
    	return isSleeping; 
    	}
    public boolean hasSpots() { 
    	return hasSpots; 
    	}
    public AlligatorSize getSize() { 
    	return size; 
    	}
    public Color getCustomColor() { 
    	return customColor; 
    	}
    
    public void setHasScales(boolean hasScales) { 
        this.hasScales = hasScales; 
        body = new Body(hasScales, hasSpots, customColor);
    }
    
    public void setIsSmiling(boolean isSmiling) { 
        this.isSmiling = isSmiling; 
        head = new Head(isSmiling, isSleeping);
    }
    
    public void setHasStripes(boolean hasStripes) { 
        this.hasStripes = hasStripes; 
        tail = new Tail(hasStripes);
    }
    
    public void setIsSleeping(boolean isSleeping) { 
        this.isSleeping = isSleeping; 
        head = new Head(isSmiling, isSleeping);
    }
    
    public void setHasSpots(boolean hasSpots) { 
        this.hasSpots = hasSpots; 
        body = new Body(hasScales, hasSpots, customColor);
    }
    
    public void setSize(AlligatorSize size) { 
        this.size = size; 
    }
    
    public void setCustomColor(Color customColor) { 
        this.customColor = customColor; 
        body = new Body(hasScales, hasSpots, customColor);
    }
    
    // LocatedRectangle implementation
    @Override
    public Point address() {
        return position;
    }
    
    @Override
    public int width() {
        return ALLIGATOR_WIDTH;
    }
    
    @Override
    public int height() {
        return ALLIGATOR_HEIGHT;
    }
    
    @Override
    public void draw() {
        drawAt(position.x, position.y);
    	Drawing.pen().setColor(Color.cyan);
    	Drawing.pen().drawRect(address().x, address().y, width(), height());
    }
}