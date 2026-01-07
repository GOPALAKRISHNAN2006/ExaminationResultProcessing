import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Examination Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Exam");
            System.out.println("4. View Exams");
            System.out.println("5. Register Student for Exam");
            System.out.println("6. View Registrations");
            System.out.println("7. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    StudentDAO.addStudent(name, email);
                    break;

                case 2:
                    StudentDAO.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter subject: ");
                    String subject = sc.nextLine();
                    System.out.print("Enter exam date (yyyy-mm-dd): ");
                    String date = sc.nextLine();
                    ExamDAO.addExam(subject, date);
                    break;

                case 4:
                    ExamDAO.viewExams();
                    break;

                case 5:
                    System.out.print("Enter student ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Enter exam ID: ");
                    int eid = sc.nextInt();
                    RegistrationDAO.register(sid, eid);
                    break;

                case 6:
                    RegistrationDAO.viewRegistrations();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}
