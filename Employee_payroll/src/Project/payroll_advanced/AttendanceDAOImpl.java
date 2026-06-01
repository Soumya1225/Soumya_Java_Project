package Project.payroll_advanced;

import java.sql.PreparedStatement;

public class AttendanceDAOImpl implements AttendanceDAO {
    public AttendanceDAOImpl(){
        try{
            DBConnection.getConnection().createStatement()
            .execute("CREATE TABLE IF NOT EXISTS attendance(empId INTEGER,status TEXT)");
        }catch(Exception e){e.printStackTrace();}
    }
    public void markAttendance(Attendance a){
        try{
            PreparedStatement ps=DBConnection.getConnection()
            .prepareStatement("INSERT INTO attendance VALUES(?,?)");
            ps.setInt(1,a.empId); ps.setString(2,a.status);
            ps.executeUpdate();
        }catch(Exception e){e.printStackTrace();}
    }
}