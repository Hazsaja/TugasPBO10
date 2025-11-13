package Panel;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;


public class CustomGradientPanel extends JPanel{
    
    private Color StartColor = new Color(248, 220, 196);
    private Color EndColor = new Color(255, 253, 208);
    
    public CustomGradientPanel(){
        
    }
    
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D)g.create();
        
        int h = getHeight();
        int w = getWidth();
        
        
        GradientPaint gp = new GradientPaint(0, 0, StartColor, 0, h, EndColor);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, w, h);
    }
}
