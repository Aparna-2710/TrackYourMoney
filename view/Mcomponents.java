package view;

import javax.swing.JButton;
import javax.swing.JLabel;

import java.awt.Color;
import java.awt.Font;

public class Mcomponents {
    
}

class MButton extends JButton {
    public MButton(String btnText, Font font, 
        Color btnColor, Color textColor , 
        int x, int y, int x_size, int y_size){

            setText(btnText);
            setFont(font);
            setBackground(btnColor);
            setForeground(textColor);
            setBounds(x, y, x_size, y_size);
    }   
}
class MLabel extends JLabel {
    public MLabel(String labelText, Font font, 
        Color textColor , 
        int x, int y, int x_size, int y_size){
            
            setText(labelText);
            setFont(font);
            setForeground(textColor);
            setBounds(x, y, x_size, y_size);
    }  
}


