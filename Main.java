import java.sql.*;
import java.util.Scanner;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/employee_db";
    static String user = "root";
    static String password = "mysql123#";

    static Scanner sc = new Scanner(System.in);

    public static void addEmployee() {

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            String query = "INSERT INTO employee VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nEmployee Added Successfully");
                displayEmployees();
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void columnDetail() {

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Column Name: ");

            String colName = sc.next();

            String sql = "SELECT " + colName + " FROM employee";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nColumn " + colName + " is displayed:");

            while (rs.next()) {

                System.out.println(rs.getString(1));
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public static void displayEmployees() {

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String query = "SELECT * FROM employee";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n----- Employee Records -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "ID: " + rs.getInt("id")
                                + " | Name: " + rs.getString("name")
                                + " | Salary: " + rs.getDouble("salary"));
            }

            if (!found) {
                System.out.println("No Employees Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void updateSalary() {

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            String query = "UPDATE employee SET salary=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("\nSalary Updated Successfully");

                displayEmployees();

            } else {

                System.out.println("Employee Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void deleteEmployee() {

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM employee WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("\nEmployee Deleted Successfully");

                displayEmployees();

            } else {

                System.out.println("Employee Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n=================================");
            System.out.println(" EMPLOYEE MANAGEMENT SYSTEM ");
            System.out.println("=================================");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Update Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Column Details");
            System.out.println("6. Exit");

            System.out.print("\nEnter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    displayEmployees();
                    break;

                case 3:
                    updateSalary();
                    break;

                case 4:
                    deleteEmployee();
                    break;

                case 5:
                    columnDetail();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}