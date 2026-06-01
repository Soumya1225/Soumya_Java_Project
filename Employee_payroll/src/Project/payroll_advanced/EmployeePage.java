package Project.payroll_advanced;
import javax.swing.*; import java.awt.event.*;
public class EmployeePage extends JFrame implements ActionListener{
    JTextField id,name,sal; EmployeeDAO dao=new EmployeeDAOImpl();
    public EmployeePage(){
        setSize(300,300); setLayout(null);
        id=new JTextField(); id.setBounds(100,30,100,25);
        name=new JTextField(); name.setBounds(100,70,100,25);
        sal=new JTextField(); sal.setBounds(100,110,100,25);
        JButton add=new JButton("Add"); add.setBounds(100,150,100,30);
        add(id); add(name); add(sal); add(add);
        add.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e){
        dao.addEmployee(new Employee(Integer.parseInt(id.getText()),name.getText(),Double.parseDouble(sal.getText())));
        JOptionPane.showMessageDialog(this,"Saved");
    }
}