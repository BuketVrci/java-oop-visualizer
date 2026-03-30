package drawingTool;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import java.awt.Color;

public class AlligatorButtons {
    private JCheckBox scalesCheckBox = new JCheckBox("Show Scales", true);
    private JCheckBox smilingCheckBox = new JCheckBox("Smiling", false);
    private JCheckBox stripesCheckBox = new JCheckBox("Show Stripes", false);
    private JCheckBox sleepingCheckBox = new JCheckBox("Sleeping", false);
    private JCheckBox spotsCheckBox = new JCheckBox("Show Spots", false);
    
    private JComboBox<String> sizeComboBox = new JComboBox<>(
        new String[]{"Small", "Medium", "Large"}
        );
    
    private JButton yellowButton = new JButton("Yellow");
    private JButton blueButton = new JButton("Blue");
    private JButton redButton = new JButton("Red");	
    private JButton purpleButton = new JButton("Purple");
    private JButton resetColorButton = new JButton("Default Color");
    
    // Scene control buttons
    private JButton regenerateButton = new JButton("New Scene");
    private JButton clearButton = new JButton("Clear All");
    
    private JSlider alligatorCountSlider = new JSlider(1, 15, 5);
    
    public void addActionListener(ActionListener listener) {
        scalesCheckBox.addActionListener(listener);
        smilingCheckBox.addActionListener(listener);
        stripesCheckBox.addActionListener(listener);
        sleepingCheckBox.addActionListener(listener);
        spotsCheckBox.addActionListener(listener);
        
        sizeComboBox.addActionListener(listener);
        
        yellowButton.addActionListener(listener);
        blueButton.addActionListener(listener);
        redButton.addActionListener(listener);
        purpleButton.addActionListener(listener);
        resetColorButton.addActionListener(listener);
        
        regenerateButton.addActionListener(listener);
        clearButton.addActionListener(listener);
        
        alligatorCountSlider.addChangeListener(e -> {
            if (listener != null) {
            	System.out.println(alligatorCountSlider.getX());
                listener.actionPerformed(new java.awt.event.ActionEvent(
                    alligatorCountSlider, 0, "sliderChanged"));
            }
        });
    }
    
    public void addButtonsToAPanel(JFrame frame) {
        JPanel menu = new JPanel();
        menu.setLayout(new GridLayout(20, 1, 5, 5));
        menu.setBorder(BorderFactory.createTitledBorder("Alligator Controls"));

        menu.add(new JLabel("--- Appearance ---"));
        menu.add(scalesCheckBox);
        menu.add(smilingCheckBox);
        menu.add(stripesCheckBox);
        menu.add(sleepingCheckBox);
        menu.add(spotsCheckBox);
       
        menu.add(new JLabel("--- Size ---"));
        menu.add(new JLabel("Size:"));
        menu.add(sizeComboBox);
        
        menu.add(new JLabel("--- Colors ---"));
        yellowButton.setBackground(Color.YELLOW);
        blueButton.setBackground(Color.BLUE);
        redButton.setBackground(Color.RED);
        purpleButton.setBackground(new Color(128, 0, 128));
        
        menu.add(yellowButton);
        menu.add(blueButton);
        menu.add(redButton);
        menu.add(purpleButton);
        menu.add(resetColorButton);
        
        menu.add(new JLabel("--- Scene ---"));
        menu.add(new JLabel("Count: " + alligatorCountSlider.getValue()));
        menu.add(alligatorCountSlider);
        menu.add(regenerateButton);
        menu.add(clearButton);
        
        frame.add(menu, BorderLayout.WEST);
    }
  
    public JCheckBox getScalesCheckBox() { return scalesCheckBox; }
    public JCheckBox getSmilingCheckBox() { return smilingCheckBox; }
    public JCheckBox getStripesCheckBox() { return stripesCheckBox; }
    public JCheckBox getSleepingCheckBox() { return sleepingCheckBox; }
    public JCheckBox getSpotsCheckBox() { return spotsCheckBox; }
    
    public JComboBox<String> getSizeComboBox() { return sizeComboBox; }
    
    public JButton getGreenButton() { return yellowButton; }
    public JButton getBlueButton() { return blueButton; }
    public JButton getRedButton() { return redButton; }
    public JButton getPurpleButton() { return purpleButton; }
    public JButton getResetColorButton() { return resetColorButton; }
    
    public JButton getRegenerateButton() { return regenerateButton; }
    public JButton getClearButton() { return clearButton; }
    
    public JSlider getAlligatorCountSlider() { return alligatorCountSlider; }
}