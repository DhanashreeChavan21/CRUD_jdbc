import java.sql.*;
import java.util.Scanner;
public class JDBC {
    public static void main(String[] args){
        try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sybsc", "root", "root");
                System.out.println("1.create \n2.insert \n3.update \n4.delete \n5.read \n6.exit");
                System.out.println("Enter operation number:");
                Scanner sc = new Scanner(System.in);
                int operation = sc.nextInt();
                Statement stmt = con.createStatement();

                switch (operation) {
                    case 1:
                        String createQuery = "CREATE TABLE department (eid INT, dept VARCHAR(20), deptno INT)";
                        stmt.execute(createQuery);
                        System.out.println("Table created successfully");
                        break;

                    case 2:
                        String insertQuery = "INSERT INTO department (eid, dept, deptno) VALUES (1, 'HR', 102)";
                        int noOfInsert = stmt.executeUpdate(insertQuery);
                        System.out.println(noOfInsert + "records inserted");
                        break;

                    case 3:
                        String updateQuery = "UPDATE department SET dept = 'IT', deptno = 105 WHERE eid = 1";
                        int noOfUpdate = stmt.executeUpdate(updateQuery);
                        System.out.println(noOfUpdate + " record(s) updated");
                        break;

                    case 4:
                        String deleteQuery = "DELETE FROM department WHERE eid = 1";
                        int noOfDelete = stmt.executeUpdate(deleteQuery);
                        System.out.println(noOfDelete + " record(s) deleted");
                        break;

                    case 5:
                        String selectQuery = "SELECT * FROM department";
                        ResultSet rs = stmt.executeQuery(selectQuery);
                        while (rs.next()) {
                            int id = rs.getInt("eid");
                            String dName = rs.getString("dept");
                            int dNo = rs.getInt("deptno");
                            System.out.println(id + " | " + dName + " | " + dNo);
                        }
                        break;

                    case 6:
                        break;

                    default:
                        System.out.println("Invalid operation");
                }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
