import java.util.Scanner;

public class Main {

static String[][] students = new String[50][8];
static int studentCount = 0;

public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
        int choice;
        
        printPattern('=', 25);
        System.out.println("Advanced Student Management System");
        printPattern('=', 25);
        
        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Enter Marks & Calculate Percentage");
            System.out.println("7. View Class Average");
            System.out.println("8. Find Class Topper");
            System.out.println("9. Result Analysis Report");
            System.out.println("10. Exit");
            
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent(sc);
                    break;
                case 4:
                    updateStudent(sc);
                    break;
                case 5:
                    deleteStudent(sc);
                    break;
                case 6:
                    enterMarks(sc);
                    calculatePercentageAndAssignGrade();
                    break;
                case 7:
                    viewClassAverage();
                    break;
                case 8:
                    findClassTopper();
                    break;
                case 9:
                    resultAnalysisReport();
                    break;
                case 10:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
            
        } while (choice != 10);
    }
}

public static void printPattern(char ch, int n) {
    for (int i = 0; i < n; i++) {
        System.out.print(ch);
    }
    System.out.println();
}

public static void addStudent(Scanner sc) {

    if (studentCount >= 50) {
        System.out.println("Memory Full!");
        return;
    }

    System.out.print("Enter Student ID: ");
    String id = sc.nextLine();

    for (int i = 0; i < studentCount; i++) {
        if (students[i][0].equals(id)) {
            System.out.println("ID already exists!");
            return;
        }
    }

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Age: ");
    String age = sc.nextLine();

    System.out.print("Enter Course: ");
    String course = sc.nextLine();

    students[studentCount][0] = id;
    students[studentCount][1] = name;
    students[studentCount][2] = age;
    students[studentCount][3] = course;
    students[studentCount][4] = "0";
    students[studentCount][5] = "0";
    students[studentCount][6] = "0";
    students[studentCount][7] = "0";

    studentCount++;

    System.out.println("Student Added Successfully!");
}

public static void viewStudents() {

    if (studentCount == 0) {
        System.out.println("No Students Found!");
        return;
    }

    for (int i = 0; i < studentCount; i++) {

        System.out.println(
                students[i][0] + " | " +
                students[i][1] + " | " +
                students[i][2] + " | " +
                students[i][3] + " | " +
                students[i][7] + "%");
    }
}

public static void searchStudent(Scanner sc) {

    System.out.print("Enter Student ID: ");
    String id = sc.nextLine();

    for (int i = 0; i < studentCount; i++) {

        if (students[i][0].equals(id)) {

            System.out.println("Student Found");
            System.out.println("Name: " + students[i][1]);
            return;
        }
    }

    System.out.println("Student Not Found!");
}

public static void updateStudent(Scanner sc) {

    System.out.print("Enter Student ID: ");
    String id = sc.nextLine();

    for (int i = 0; i < studentCount; i++) {

        if (students[i][0].equals(id)) {

            System.out.print("Enter New Name: ");
            students[i][1] = sc.nextLine();

            System.out.print("Enter New Age: ");
            students[i][2] = sc.nextLine();

            System.out.print("Enter New Course: ");
            students[i][3] = sc.nextLine();

            System.out.println("Updated Successfully!");
            return;
        }
    }

    System.out.println("Student Not Found!");
}

public static void deleteStudent(Scanner sc) {

    System.out.print("Enter Student ID: ");
    String id = sc.nextLine();

    int foundIndex = -1;

    for (int i = 0; i < studentCount; i++) {

        if (students[i][0].equals(id)) {
            foundIndex = i;
            break;
        }
    }

    if (foundIndex == -1) {
        System.out.println("Student Not Found!");
        return;
    }

    for (int i = foundIndex; i < studentCount - 1; i++) {
        System.arraycopy(students[i + 1], 0, students[i], 0, 8);
    }

    studentCount--;

    System.out.println("Deleted Successfully!");
}

public static void enterMarks(Scanner sc) {

    System.out.print("Enter Student ID: ");
    String id = sc.nextLine();

    for (int i = 0; i < studentCount; i++) {

        if (students[i][0].equals(id)) {

            System.out.print("Subject 1 Marks: ");
            students[i][4] = sc.nextLine();

            System.out.print("Subject 2 Marks: ");
            students[i][5] = sc.nextLine();

            System.out.print("Subject 3 Marks: ");
            students[i][6] = sc.nextLine();

            System.out.println("Marks Saved!");
            return;
        }
    }

    System.out.println("Student Not Found!");
}

public static void calculatePercentageAndAssignGrade() {

    for (int i = 0; i < studentCount; i++) {

        double m1 = Double.parseDouble(students[i][4]);
        double m2 = Double.parseDouble(students[i][5]);
        double m3 = Double.parseDouble(students[i][6]);

        double percentage = (m1 + m2 + m3) / 3.0;

        students[i][7] = String.format("%.2f", percentage);
    }

    System.out.println("Percentage Calculated!");
}

public static void viewClassAverage() {

    if (studentCount == 0) return;

    double total = 0;

    for (int i = 0; i < studentCount; i++) {
        total += Double.parseDouble(students[i][7]);
    }

    System.out.println("Class Average = " + (total / studentCount));
}

public static void findClassTopper() {

    if (studentCount == 0) return;

    int topper = 0;
    double max = Double.parseDouble(students[0][7]);

    for (int i = 1; i < studentCount; i++) {

        double current = Double.parseDouble(students[i][7]);

        if (current > max) {
            max = current;
            topper = i;
        }
    }

    System.out.println("Topper: " + students[topper][1]);
    System.out.println("Percentage: " + students[topper][7]);
}

public static void resultAnalysisReport() {

    int passed = 0;
    int failed = 0;

    for (int i = 0; i < studentCount; i++) {

        double percentage =
                Double.parseDouble(students[i][7]);

        if (percentage >= 33) {
            passed++;
        } else {
            failed++;
        }
    }

    System.out.println("Passed: " + passed);
    System.out.println("Failed: " + failed);
}
}
