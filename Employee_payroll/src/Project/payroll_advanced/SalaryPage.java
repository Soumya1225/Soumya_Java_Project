package Project.payroll_advanced;
import javax.swing.*; import java.awt.event.*;
public class SalaryPage extends JFrame implements ActionListener{
    JTextField id,b,h,d,n; SalaryDAO dao=new SalaryDAOImpl();
    public SalaryPage(){
        setSize(300,300); setLayout(null);
        id=new JTextField(); id.setBounds(100,20,100,25);
        b=new JTextField(); b.setBounds(100,60,100,25);
        h=new JTextField(); h.setBounds(100,100,100,25);
        d=new JTextField(); d.setBounds(100,140,100,25);
        n=new JTextField(); n.setBounds(100,180,100,25);
        JButton calc=new JButton("Calc & Save"); calc.setBounds(80,220,150,30);
        add(id); add(b); add(h); add(d); add(n); add(calc);
        calc.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e){
        double net=Double.parseDouble(b.getText())+Double.parseDouble(h.getText())-Double.parseDouble(d.getText());
        n.setText(String.valueOf(net));
        dao.saveSalary(new Salary(Integer.parseInt(id.getText()),net));
        JOptionPane.showMessageDialog(this,"Saved");
    }
}