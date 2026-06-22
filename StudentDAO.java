
package home;
import java.sql.*;

public class StudentDAO {

    public Connection getConnection()
            throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school",
                "root",
                "root");
    }

    public void insertStudent(Student s)
            throws Exception {

        Connection con = getConnection();

        String sql =
                "INSERT INTO student(name,email,course,fee) VALUES(?,?,?,?)";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getCourse());
        ps.setDouble(4, s.getFee());

        ps.executeUpdate();

        System.out.println("Student Inserted");

        con.close();
    }

    public void viewAllStudents()
            throws Exception {

        Connection con = getConnection();

        String sql = "SELECT * FROM student";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("id") + " "
                    + rs.getString("name") + " "
                    + rs.getString("email") + " "
                    + rs.getString("course") + " "
                    + rs.getDouble("fee"));
        }

        con.close();
    }

    public void updateStudent(Student s)
            throws Exception {

        Connection con = getConnection();

        String sql =
        "UPDATE student SET name=?,email=?,course=?,fee=? WHERE id=?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getCourse());
        ps.setDouble(4, s.getFee());
        ps.setInt(5, s.getId());

        ps.executeUpdate();

        System.out.println("Student Updated");

        con.close();
    }

    public void deleteStudent(int id)
            throws Exception {

        Connection con = getConnection();

        String sql =
                "DELETE FROM student WHERE id=?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

        System.out.println("Student Deleted");

        con.close();
    }

    public void searchByEmail(String email)
            throws Exception {

        Connection con = getConnection();

        String sql =
                "SELECT * FROM student WHERE email=?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, email);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("id") + " "
                    + rs.getString("name") + " "
                    + rs.getString("email") + " "
                    + rs.getString("course") + " "
                    + rs.getDouble("fee"));
        }

        con.close();
    }


