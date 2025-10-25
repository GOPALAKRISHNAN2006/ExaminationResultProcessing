import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ResultProcessor rp = new ResultProcessor();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n====== Examination Result Processing System ======");
            System.out.println("1. Add Student Record");
            System.out.println("2. Display All Records");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Update Student Record");
            System.out.println("5. Delete Student Record");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter number of subjects: ");
                    int n = sc.nextInt();
                    int[] marks = new int[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("Enter marks for subject " + (i + 1) + ": ");
                        marks[i] = sc.nextInt();
                    }
                    Student student = new Student(name, roll, marks);
                    rp.addStudent(student);
                    break;

                case 2:
                    rp.displayAll();
                    break;

                case 3:
                    System.out.print("Enter Roll Number to search: ");
                    int searchRoll = sc.nextInt();
                    rp.searchStudent(searchRoll);
                    break;

                case 4:
                    System.out.print("Enter Roll Number to update: ");
                    int updateRoll = sc.nextInt();
                    System.out.print("Enter number of subjects: ");
                    int m = sc.nextInt();
                    int[] newMarks = new int[m];
                    for (int i = 0; i < m; i++) {
                        System.out.print("Enter new marks for subject " + (i + 1) + ": ");
                        newMarks[i] = sc.nextInt();
                    }
                    rp.updateStudent(updateRoll, newMarks);
                    break;

                case 5:
                    System.out.print("Enter Roll Number to delete: ");
                    int deleteRoll = sc.nextInt();
                    rp.deleteStudent(deleteRoll);
                    break;

                case 6:
                    exit = true;
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}
