public class Student {
    private String name;
    private int rollNumber;
    private int[] marks;
    private int total;
    private double percentage;
    private String grade;

    // Constructor
    public Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
        calculateResult();
    }

    // Calculate total, percentage, and grade
    private void calculateResult() {
        total = 0;
        for (int mark : marks) {
            total += mark;
        }
        percentage = total / (double) marks.length;
        grade = calculateGrade(percentage);
    }

    // Grade based on percentage
    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else return "F";
    }

    // Getters
    public String getName() { return name; }
    public int getRollNumber() { return rollNumber; }
    public int[] getMarks() { return marks; }
    public int getTotal() { return total; }
    public double getPercentage() { return percentage; }
    public String getGrade() { return grade; }

    // Display student result
    public void displayResult() {
        System.out.println("Roll No: " + rollNumber + ", Name: " + name);
        System.out.print("Marks: ");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.println("\nTotal: " + total + ", Percentage: " + percentage + "%, Grade: " + grade);
        System.out.println("-------------------------------------------------");
    }
}
