import java.sql.*;
import java.util.*;
import java.io.*;

public class AdmissionSystem {

    static Connection con;

    public static void connectDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/admission_system",
                    "root",
                    "password");

            System.out.println("Database Connected");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void registerStudent() {
        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            String query = "INSERT INTO Students(name,marks) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setDouble(2, marks);

            ps.executeUpdate();

            System.out.println("Student Registered");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void applyCourse() {
        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter Student ID: ");
            int sid = sc.nextInt();

            System.out.print("Enter Course ID: ");
            int cid = sc.nextInt();

            String query = "INSERT INTO Applications(student_id,course_id,status) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, sid);
            ps.setInt(2, cid);
            ps.setString(3, "Pending");

            ps.executeUpdate();

            System.out.println("Application Submitted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void calculateMerit() {

        try {

            String query = "UPDATE Applications a " +
                    "JOIN Students s ON a.student_id=s.student_id " +
                    "JOIN Courses c ON a.course_id=c.course_id " +
                    "SET a.status='Approved' " +
                    "WHERE s.marks >= c.cutoff";

            Statement st = con.createStatement();

            st.executeUpdate(query);

            System.out.println("Merit Calculated");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void generateCSV() {

        try {

            String query = "SELECT s.name,c.course_name,a.status " +
                    "FROM Applications a " +
                    "JOIN Students s ON a.student_id=s.student_id " +
                    "JOIN Courses c ON a.course_id=c.course_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            FileWriter writer = new FileWriter("admission_list.csv");

            writer.write("Name,Course,Status\n");

            while (rs.next()) {

                writer.write(rs.getString(1) + "," +
                        rs.getString(2) + "," +
                        rs.getString(3) + "\n");
            }

            writer.close();

            System.out.println("CSV File Generated");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void viewStudents() {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM Students");

            System.out.println("\nStudent List");

            while (rs.next()) {

                System.out.println(
                        rs.getInt(1) + " " +
                        rs.getString(2) + " " +
                        rs.getDouble(3));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String args[]) {

        connectDB();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- College Admission System ---");
            System.out.println("1 Register Student");
            System.out.println("2 Apply Course");
            System.out.println("3 Calculate Merit");
            System.out.println("4 View Students");
            System.out.println("5 Generate CSV");
            System.out.println("6 Exit");

            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    registerStudent();
                    break;

                case 2:
                    applyCourse();
                    break;

                case 3:
                    calculateMerit();
                    break;

                case 4:
                    viewStudents();
                    break;

                case 5:
                    generateCSV();
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
