package Project.payroll_advanced;
import java.sql.*;
public class SalaryDAOImpl implements SalaryDAO {
    public SalaryDAOImpl(){
        try{
            DBConnection.getConnection().createStatement()
            .execute("CREATE TABLE IF NOT EXISTS salary(empId INTEGER,net REAL)");
        }catch(Exception e){e.printStackTrace();}
    }
    public void saveSalary(Salary s){
        try{
            PreparedStatement ps=DBConnection.getConnection()
            .prepareStatement("INSERT INTO salary VALUES(?,?)");
            ps.setInt(1,s.empId); ps.setDouble(2,s.net);
            ps.executeUpdate();
        }catch(Exception e){e.printStackTrace();}
    }
}