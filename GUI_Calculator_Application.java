
import java.awt.*;
import java.awt.event.*;
import java.beans.Customizer;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.event.AncestorListener;



 public class GUI_Calculator_Application {
      public static void main(String[] args) {
         int boradheight = 540;
         int boardwith = 360;

         Color colorlightgray = new Color(212,212,210);
         Color colordarkgray = new Color(80,80,80);
         Color colororange = new Color(255,149,0);
         Color colorblack = new Color(28,28,28);

         String[] buttonvalues = {"AC", "+/-" ,"%" ,"÷",
                                  "7", "8", "9", "×",
                                  "4", "5", "6", "-",
                                  "1", "2", "3", "+",
                                  "0", ".", "√", "="};

         String[] rightsymbol = {"÷", "×", "-", "+", "="};
         String[] topsymbol = {"AC", "+/-" ,"%"};


         JFrame frame = new JFrame("calcuater");
         JLabel displaylabel = new JLabel();
         JPanel displayPanel = new JPanel();
         JPanel buttonPanel = new JPanel();
         
       
         frame.setSize(boardwith,boradheight);
         frame.setLocationRelativeTo(null);
         frame.setResizable(false);
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setLayout(new BorderLayout());
 
         displaylabel.setBackground(colorblack);
         displaylabel.setForeground(Color.white);
         displaylabel.setFont(new Font("Arial",Font.PLAIN,80));
         displaylabel.setHorizontalAlignment(JLabel.RIGHT);
         displaylabel.setText("0");
         displaylabel.setOpaque(true);


         displayPanel.setLayout(new BorderLayout());
         displayPanel.add(displaylabel);
         frame.add(displayPanel, BorderLayout.NORTH);

         buttonPanel.setLayout(new GridLayout(5,4));
         buttonPanel.setBackground(colorblack);
         frame.add(buttonPanel);

         for(int i=0; i < buttonvalues.length; i++){
           JButton button = new JButton();
           String buttonvalue = buttonvalues[i];
           button.setFont(new Font("Arial", Font.PLAIN,30));
           button.setText(buttonvalue);
           button.setFocusable(false);
           button.setBorder(new LineBorder(colorblack));

           if(Arrays.asList(topsymbol).contains(buttonvalue))  {
            button.setBackground( colorlightgray);
            button.setForeground(colorblack);
           }
           else if(Arrays.asList(rightsymbol).contains(buttonvalue)){
            button.setBackground(colororange);
            button.setForeground(Color.white);
           }
           else{
            button.setBackground(colordarkgray);
            button.setForeground(Color.white);
           }

           buttonPanel.add(button);
          
           button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JButton button = (JButton) e.getSource();
                String buttonvalue = button.getText();
        
                if (Arrays.asList(rightsymbol).contains(buttonvalue)) 
                {
                  if(buttonvalue == "="){
                     if(a != null){
                        b = displaylabel.getText();
                        double numA = Double.parseDouble(a);
                        double numB = Double.parseDouble(b);

                        if(operator == "+"){
                           displaylabel.setText(removeZeroDecimal(numA+numB));
                        }
                        else if(operator == "-"){
                           displaylabel.setText(removeZeroDecimal(numA-numB));
                        }
                        else if(operator == "×"){
                           displaylabel.setText(removeZeroDecimal(numA*numB));
                        } 
                        else if(operator == "÷"){
                           displaylabel.setText(removeZeroDecimal(numA/numB));
                        }
                        clear();
                     }
                  }
                  else if("+-÷×".contains(buttonvalue)){
                     if(operator == null){
                        a = displaylabel.getText();
                        displaylabel.setText("0");
                        b = "0";
                      }
                      operator = buttonvalue;
                  }
                  
                } 
                else if
                 (Arrays.asList(topsymbol).contains(buttonvalue)) {
                   if(buttonvalue == "AC"){
                      clear();
                      displaylabel.setText("0");
                   }
                   else if(buttonvalue == "+/-"){
                      double numdisplay = Double.parseDouble(displaylabel.getText());
                      numdisplay *= -1;
                      displaylabel.setText(removeZeroDecimal(numdisplay));
                   }
                   else if(buttonvalue == "%" ){
                     double numdisplay = Double.parseDouble(displaylabel.getText());
                     numdisplay /=100;
                     displaylabel.setText(removeZeroDecimal(numdisplay));
                   }
                }
                 else {
                  if(buttonvalue == "."){
                     if(!displaylabel.getText().contains(buttonvalue)){
                      displaylabel.setText(displaylabel.getText() + buttonvalue);

                     }
                  }
                  else if("0123456789".contains(buttonvalue)){
                       if(displaylabel.getText() == "0"){
                          displaylabel.setText(buttonvalue);
                       }
                       else{
                        displaylabel.setText(displaylabel.getText() + buttonvalue);
                       }
                  }
                }
            }
         });     
         frame.setVisible(true);

       }
          
      }
      static String a = "0";
      static String operator = null;
      static String b = null;
      
      public static void clear() {
          a = "0";
          operator = null;
          b = null;
      }

     static String removeZeroDecimal(Double numdisplay){
        if(numdisplay %  1 == 0){
          return Integer.toString(numdisplay.intValue());
        }
        return Double.toString(numdisplay);
      }
    }
