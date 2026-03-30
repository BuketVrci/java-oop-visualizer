package drawingTool;

import java.awt.Graphics;

public class Drawing {
    private static Graphics pen = null;
    private static double scale = 1.0;
    
    public static void set(Graphics pen) {
        Drawing.pen = pen;
    }
    
    public static Graphics pen() {
        return Drawing.pen;
    }
    
    public static void setScale(double scale) {
        Drawing.scale = scale;
    }
    
    public static double getScale() {
        return scale;
    }
    
    public static int scale(int value) {
        return (int)(value * scale);
    }
}