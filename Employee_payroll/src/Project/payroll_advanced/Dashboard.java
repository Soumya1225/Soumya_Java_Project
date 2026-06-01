package Project.payroll_advanced;
import javax.swing.*; import java.awt.event.*;
public class Dashboard extends JFrame implements ActionListener{
    JButton emp,att,sal,pdf;
    public Dashboard(){
        setTitle("Dashboard"); setSize(400,300); setLayout(null);
        emp=new JButton("Employee"); emp.setBounds(100,30,200,30);
        att=new JButton("Attendance"); att.setBounds(100,80,200,30);
        sal=new JButton("Salary"); sal.setBounds(100,130,200,30);
        pdf=new JButton("Generate Payslip"); pdf.setBounds(100,180,200,30);
        add(emp); add(att); add(sal); add(pdf);
        emp.addActionListener(this); att.addActionListener(this);
        sal.addActionListener(this); pdf.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==emp) new EmployeePage().setVisible(true);
        if(e.getSource()==att) new AttendancePage().setVisible(true);
        if(e.getSource()==sal) new SalaryPage().setVisible(true);
        if(e.getSource()==pdf) JOptionPane.showMessageDialog(this,"Generate from Salary Page");
    }
}