package Project.payroll_advanced;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class AttendancePage extends JFrame implements ActionListener{
    JTextField id; AttendanceDAO dao=new AttendanceDAOImpl();
    public AttendancePage(){
        setSize(300,200); setLayout(null);
        id=new JTextField(); id.setBounds(100,30,100,25);
        JButton p=new JButton("Present"); p.setBounds(50,80,100,30);
        JButton a=new JButton("Absent"); a.setBounds(160,80,100,30);
        add(id); add(p); add(a);
        p.addActionListener(this); a.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e){
        String status=e.getActionCommand();
        dao.markAttendance(new Attendance(Integer.parseInt(id.getText()),status));
        JOptionPane.showMessageDialog(this,"Saved");
    }
}