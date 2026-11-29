package StudentArrayListManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class StudentDAO {

    // ArrayList to store student objects
    ArrayList<Student> studentList = new ArrayList<>();

    // SELECT - Retrieve all students from MySQL
    public ArrayList<Student> getAllStudents() {

        studentList.clear();

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );

                // Store object in ArrayList
                studentList.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return studentList;
    }

    // INSERT - Add student to MySQL and ArrayList
    public void insertStudent(Student s) {

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());
            ps.setDouble(5, s.getMarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                studentList.add(s);

                System.out.println("Student Inserted Successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display all students using enhanced for loop
    public void displayStudents() {

        System.out.println("\n----- ALL STUDENTS -----");

        for (Student s : studentList) {

            s.displayDetails();
        }
    }

    // Search student using student ID
    public void searchStudent(int studentId) {

        boolean found = false;

        for (Student s : studentList) {

            if (s.getStudentId() == studentId) {

                System.out.println("\n----- STUDENT FOUND -----");

                s.displayDetails();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }

    // Display students by department
    public void displayByDepartment(String department) {

        boolean found = false;

        System.out.println("\n----- " + department + " STUDENTS -----");

        for (Student s : studentList) {

            if (s.getDepartment().equalsIgnoreCase(department)) {

                s.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Students Found in This Department!");
        }
    }

    // UPDATE - Update marks in MySQL and ArrayList
    public void updateMarks(int studentId, double marks) {

        String sql =
            "UPDATE students SET marks = ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, marks);
            ps.setInt(2, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                for (Student s : studentList) {

                    if (s.getStudentId() == studentId) {

                        s.setMarks(marks);
                        break;
                    }
                }

                System.out.println("Student Marks Updated Successfully!");

            } else {
                System.out.println("Student Not Found in Database!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE - Delete from MySQL first, then ArrayList
    public void deleteStudent(int studentId) {

        String sql =
            "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                studentList.removeIf(
                    s -> s.getStudentId() == studentId
                );

                System.out.println("Student Deleted Successfully!");

            } else {
                System.out.println("Student Not Found in Database!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display total students using size()
    public void displayTotalStudents() {

        System.out.println(
            "\nTotal Students: " + studentList.size()
        );
    }
}
