package drawingTool;

import javax.swing.JFrame;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;

public class TestDrawingTool extends JFrame implements ActionListener {
    private static final double DEFAULT_SCALE = 1.0;
    private static final String WINDOW_TITLE = "Alligator Scene with GUI Controls";
    
    private DrawingArea drawingArea;
    private AlligatorButtons buttons;
    
    public TestDrawingTool(String title) {
        super(title);
    
        Drawing.setScale(DEFAULT_SCALE);
        
        buttons = new AlligatorButtons();
        
        setLayout(new BorderLayout());
        constructButtonMenu();
        constructDrawingArea();

        Dimension screenSize = getToolkit().getScreenSize();
        setBounds(0, 0, screenSize.width, screenSize.height);
        setVisible(true);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
    
    private void constructButtonMenu() {
        buttons.addButtonsToAPanel(this);
        buttons.addActionListener(this);
    }
    
    private void constructDrawingArea() {
        drawingArea = new DrawingArea();
        add(drawingArea, BorderLayout.CENTER);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == buttons.getScalesCheckBox()) {
            drawingArea.getScene().setScales(buttons.getScalesCheckBox().isSelected());
            
        } else if (e.getSource() == buttons.getSmilingCheckBox()) {
            drawingArea.getScene().setSmiling(buttons.getSmilingCheckBox().isSelected());
            
        } else if (e.getSource() == buttons.getStripesCheckBox()) {
            drawingArea.getScene().setStripes(buttons.getStripesCheckBox().isSelected());
            
        } else if (e.getSource() == buttons.getSleepingCheckBox()) {
            drawingArea.getScene().setSleeping(buttons.getSleepingCheckBox().isSelected());
            
        } else if (e.getSource() == buttons.getSpotsCheckBox()) {
            drawingArea.getScene().setSpots(buttons.getSpotsCheckBox().isSelected());
        }

        else if (e.getSource() == buttons.getSizeComboBox()) {
            String selectedSize = (String) buttons.getSizeComboBox().getSelectedItem();
            Alligator.AlligatorSize size;
            
            switch (selectedSize) {
                case "Small":
                    size = Alligator.AlligatorSize.SMALL;
                    break;
                case "Large":
                    size = Alligator.AlligatorSize.LARGE;
                    break;
                default:
                    size = Alligator.AlligatorSize.MEDIUM;
                    break;
            }
            
            drawingArea.getScene().setSize(size);
        }
        
        // Handle color buttons
        else if (e.getSource() == buttons.getGreenButton()) {
            drawingArea.getScene().setCustomColor(new Color(255, 255, 0));
            
        } else if (e.getSource() == buttons.getBlueButton()) {
            drawingArea.getScene().setCustomColor(new Color(100, 150, 255));
            
        } else if (e.getSource() == buttons.getRedButton()) {
            drawingArea.getScene().setCustomColor(new Color(255, 150, 150));
            
        } else if (e.getSource() == buttons.getPurpleButton()) {
            drawingArea.getScene().setCustomColor(new Color(200, 150, 255));
            
        } else if (e.getSource() == buttons.getResetColorButton()) {
            drawingArea.getScene().setCustomColor(null);
        }
        
        else if (e.getSource() == buttons.getRegenerateButton()) {
            int count = buttons.getAlligatorCountSlider().getValue();
            drawingArea.getScene().regenerateScene(count);
            
        } else if (e.getSource() == buttons.getClearButton()) {
            drawingArea.getScene().clearAll();
        }
        
        
        tidyUpDrawingArea();
    }

    private void tidyUpDrawingArea() {
        drawingArea.removeAll();
        drawingArea.revalidate();
        drawingArea.repaint();
    }
    
    public DrawingArea getDrawingArea() {
        return drawingArea;
    }
    
    public static void main(String[] args) {
        new TestDrawingTool(WINDOW_TITLE);
    }
}