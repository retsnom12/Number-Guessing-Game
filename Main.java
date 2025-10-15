
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args){
        JFrame frm=new JFrame();
        frm.setBackground(Color.black);
        frm.setTitle("number guessing game");
        frm.setSize(300,300);
        frm.setVisible(true);
        frm.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);


        frm.setLayout(null);

        JLabel msj=new JLabel("Enter your guess:");
        msj.setBounds(110,30,80,40);
        frm.add(msj);


        JTextField guess=new JTextField();
        guess.setBounds(110,70,80,30);
        frm.add(guess);

        JButton oktab=new JButton();
        oktab.setText("ok");
        oktab.setBounds(110,100,80,30);
        frm.add(oktab);
        oktab.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int num=(int) (Math.random()*100);
                System.out.println(num);
                if(Integer.parseInt(guess.getText())==num)
                    frm.getContentPane().setBackground(Color.GREEN);
                //if guess is true the background color will be green
                else//if guess is false the background color will be red
                    frm.getContentPane().setBackground(Color.RED);
            }});


        frm.setResizable(false);
    }
}