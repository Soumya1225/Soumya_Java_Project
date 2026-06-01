package Project.payroll_advanced;
import javax.swing.*; 
import java.awt.event.*;
public class MainApp extends JFrame implements ActionListener{
    JTextField u; JPasswordField p;
    public MainApp(){
        setSize(300,200); setLayout(null);
        u=new JTextField(); u.setBounds(100,30,120,25);
        p=new JPasswordField(); p.setBounds(100,70,120,25);
        JButton l=new JButton("Login"); l.setBounds(100,110,100,30);
        add(u); add(p); add(l); l.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e){
        new Dashboard().setVisible(true); dispose();
    }
    public static void main(String[] args){ new MainApp().setVisible(true); }
}