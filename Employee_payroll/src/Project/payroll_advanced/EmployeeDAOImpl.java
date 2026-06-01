package Project.payroll_advanced;
import java.sql.*; import java.util.*;
public class EmployeeDAOImpl implements EmployeeDAO {
    public EmployeeDAOImpl(){
        try{
            Connection c=DBConnection.getConnection();
            c.createStatement().execute("CREATE TABLE IF NOT EXISTS emp(id INTEGER,name TEXT,salary REAL)");
        }catch(Exception e){e.printStackTrace();}
    }
    public void addEmployee(Employee e){
        try{
            Connection c=DBConnection.getConnection();
            PreparedStatement ps=c.prepareStatement("INSERT INTO emp VALUES(?,?,?)");
            ps.setInt(1,e.id); ps.setString(2,e.name); ps.setDouble(3,e.salary);
            ps.executeUpdate();
        }catch(Exception ex){ex.printStackTrace();}
    }
    public List<Employee> getAllEmployees(){
        List<Employee> list=new ArrayList<>();
        try{
            ResultSet rs=DBConnection.getConnection().createStatement().executeQuery("SELECT * FROM emp");
            while(rs.next()){
                list.add(new Employee(rs.getInt(1),rs.getString(2),rs.getDouble(3)));
            }
        }catch(Exception e){e.printStackTrace();}
        return list;
    }
}