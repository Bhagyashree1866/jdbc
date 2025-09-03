package jdbc.com;

import java.sql.*;
import java.util.Scanner;


public class StudentRecordSystem {

    //Database connection details
    private static final String sql="select * from student;";
    private static final String URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Bhagya@123";

    // Scanner object for user input
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {

            System.out.println("\n----- Student Record System -----");
            System.out.println("1. Add Student Record");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Record");
            System.out.println("4. Delete Student Record");
            System.out.println("5. Search Student Record");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> searchStudent();
                case 6 -> {
                    System.out.println("👋 Exiting... Goodbye!");
                    scanner.close();
                    System.exit(0);
                }
                default -> System.out.println(" Invalid choice! Please try again.");
            }
        }
    }

    //  Get database connection
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    //  Add new student
    private static void addStudent() {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO student (student_id, name, age, course, email, contact_number) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            System.out.print("Enter Student ID: ");
            String id = scanner.next();
            scanner.nextLine(); // consume leftover newline

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Course: ");
            String course = scanner.nextLine();

            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter Contact Number: ");
            String contact = scanner.nextLine();

            ps.setString(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, course);
            ps.setString(5, email);
            ps.setString(6, contact);

            int rowsInserted = ps.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println(" Student record added successfully.");
            }

        } catch (SQLException e) {
            System.out.println(" Error adding student: " + e.getMessage());
        }
    }

    // View all student records
    private static void viewAllStudents() {
        try (Connection conn = getConnection()) {
            String sql = "SELECT * FROM student";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("select * from student");

            System.out.println("\n--- All Student Records ---");

            while (rs.next()) {
                System.out.println("ID: " + rs.getString("student_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Contact: " + rs.getString("contact_number"));
                System.out.println("------------------------------");
            }

        } catch (SQLException e) {
            System.out.println(" Error retrieving student records: " + e.getMessage());
        }
    }

    //  Update student info
    private static void updateStudent() {
        try (Connection conn = getConnection()) {
            System.out.print("Enter Student ID to update: ");
            String id = scanner.next();
            scanner.nextLine();

            System.out.print("Enter new Course: ");
            String course = scanner.nextLine();

            System.out.print("Enter new Contact Number: ");
            String contact = scanner.nextLine();

            String sql = "UPDATE student SET course = ?, contact_number = ? WHERE student_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, course);
            ps.setString(2, contact);
            ps.setString(3, id);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println(" Student record updated.");
            } else {
                System.out.println(" Student not found.");
            }

        } catch (SQLException e) {
            System.out.println(" Error updating student: " + e.getMessage());
        }
    }

    //  Delete student record
    private static void deleteStudent() {
        try (Connection conn = getConnection()) {
            System.out.print("Enter Student course to delete: ");
            String id = scanner.next();

            String sql = "DELETE FROM student WHERE student_course = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, id);
            int rowsDeleted = ps.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println(" Student record deleted.");
            } else {
                System.out.println(" Student not found.");
            }

        } catch (SQLException e) {
            System.out.println(" Error deleting student: " + e.getMessage());
        }
    }

    //  Search student by ID or name
    private static void searchStudent() {
        try (Connection conn = getConnection()) {
            System.out.println("Search by: 1. ID  2. Name");
            int option = scanner.nextInt();
            scanner.nextLine();

            String sql;
            PreparedStatement ps;

            if (option == 1) {
                System.out.print("Enter Student ID: ");
                String id = scanner.next();
                sql = "SELECT * FROM student WHERE student_id = ?";
                ps = conn.prepareStatement(sql);
                ps.setString(1, id);
            } else {
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                sql = "SELECT * FROM student WHERE name LIKE ?";
                ps = conn.prepareStatement(sql);
                ps.setString(1, "%" + name + "%");
            }

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Search Results ---");
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("ID: " + rs.getString("student_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Contact: " + rs.getString("contact_number"));
                System.out.println("------------------------------");
            }

            if (!found) {
                System.out.println(" No matching records found.");
            }

        } catch (SQLException e) {
            System.out.println(" Error searching student: " + e.getMessage());
        }
    }
}
