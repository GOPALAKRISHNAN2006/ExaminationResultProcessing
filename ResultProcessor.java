import java.util.ArrayList;

public class ResultProcessor {
    private ArrayList<Student> students;

    public ResultProcessor() {
        students = new ArrayList<>();
    }

    // Add new student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    // Display all students
    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student student : students) {
            student.displayResult();
        }
    }

    // Search by roll number
    public void searchStudent(int rollNumber) {
        boolean found = false;
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                student.displayResult();
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Student with Roll No " + rollNumber + " not found.");
    }

    // Update student marks
    public void updateStudent(int rollNumber, int[] newMarks) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                Student updatedStudent = new Student(student.getName(), rollNumber, newMarks);
                students.set(students.indexOf(student), updatedStudent);
                System.out.println("Student marks updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // Delete student
    public void deleteStudent(int rollNumber) {
        students.removeIf(student -> student.getRollNumber() == rollNumber);
        System.out.println("Student deleted successfully (if existed).");
    }
}
