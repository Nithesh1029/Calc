package Calculator;

import javax.swing.*;
import java.awt.*;

public class Calculator {

    int height = 540;
    int width = 360;

    JFrame jframe = new JFrame("Calculator");
    JPanel panel = new JPanel();
    JLabel label = new JLabel();
    JPanel buttonPanel=new JPanel();

    public Calculator() {
        String[] buttons = {
                "C", "±", "%", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ".", "="
        };


        jframe.setSize(width, height);
        jframe.setLocationRelativeTo(null);
        jframe.setResizable(false);
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.setLayout(new BorderLayout());

        panel.setLayout(new BorderLayout());
        panel.setPreferredSize(new Dimension(width, 100));   // Give it height

        label.setBackground(Color.BLACK);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Times New Roman", Font.PLAIN, 80));
        label.setOpaque(true);
        label.setHorizontalAlignment(SwingConstants.RIGHT);
        label.setText("Check");
        buttonPanel.setLayout(new GridLayout(5,4,5,5));
        for(String t:buttons){
            JButton button1=new JButton(t);
            button1.addActionListener(e->{
                String val=button1.getText();
                System.out.println(val);
            });
            buttonPanel.add(button1);
        }


        panel.add(label, BorderLayout.CENTER);

        jframe.add(panel, BorderLayout.NORTH);
        jframe.add(buttonPanel,BorderLayout.CENTER);
        jframe.setVisible(true);
    }
}