package StudentArrayListManagement;


public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Retrieve students from MySQL into ArrayList
        dao.getAllStudents();

        // Display all students
        dao.displayStudents();

        // Search student by ID
        dao.searchStudent(102);

        // Display CSE department students
        dao.displayByDepartment("CSE");

        // INSERT a new student
        Student s6 = new Student(
            106, "Vijay", "CSE", 21, 80.0
        );

        dao.insertStudent(s6);

        // UPDATE student marks
        dao.updateMarks(102, 90.0);

        // Display students after update
        dao.searchStudent(102);

        // DELETE student
        dao.deleteStudent(105);

        // Display students after deletion
        dao.displayStudents();

        // Display total students
        dao.displayTotalStudents();
    }
}
