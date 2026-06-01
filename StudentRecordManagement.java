import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main class for Student Record Management CRUD CLI System.
 */
public class StudentRecordManagement {
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-populate with some sample records for a premium, ready-to-test experience
        students.add(new Student(101, "Aarav Sharma", 20, "Computer Science", 88.5));
        students.add(new Student(102, "Ishita Patel", 21, "Electrical Eng", 92.0));
        students.add(new Student(103, "Rohan Das", 22, "Mechanical Eng", 38.0));
        students.add(new Student(104, "Ananya Sen", 19, "Data Science", 74.5));

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice (1-7): ", 1, 7);
            System.out.println();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    viewStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    viewStatistics();
                    break;
                case 7:
                    running = false;
                    System.out.println("==================================================");
                    System.out.println("   Thank you for using Student Record System!   ");
                    System.out.println("==================================================");
                    break;
            }
            if (running) {
                System.out.println("\nPress Enter to return to the main menu...");
                scanner.nextLine(); // Wait for user acknowledgment
            }
        }
        scanner.close();
    }

    /**
     * Prints the primary application menu.
     */
    private static void printMainMenu() {
        System.out.println("\n==================================================");
        System.out.println("       STUDENT RECORD MANAGEMENT SYSTEM          ");
        System.out.println("==================================================");
        System.out.println("  1. Add New Student");
        System.out.println("  2. View All Students");
        System.out.println("  3. View Student by ID");
        System.out.println("  4. Update Student Record");
        System.out.println("  5. Delete Student Record");
        System.out.println("  6. View Statistics & Reports");
        System.out.println("  7. Exit Application");
        System.out.println("==================================================");
    }

    /**
     * Adds a new student record with inputs validated robustly.
     */
    private static void addStudent() {
        System.out.println("--------------------------------------------------");
        System.out.println("               ADD NEW STUDENT                    ");
        System.out.println("--------------------------------------------------");

        int id;
        while (true) {
            id = readInt("Enter Student ID (Positive integer): ", 1, Integer.MAX_VALUE);
            if (findStudentById(id) != null) {
                System.out.println("Error: A student with ID " + id + " already exists. Try again.");
            } else {
                break;
            }
        }

        String name = readString("Enter Student Name: ", false);
        int age = readInt("Enter Age (16-100): ", 16, 100);
        String department = readString("Enter Department: ", false);
        double marks = readDouble("Enter Marks (0.0-100.0): ", 0.0, 100.0);

        Student newStudent = new Student(id, name, age, department, marks);
        students.add(newStudent);

        System.out.println("\nSUCCESS: Student record successfully created!");
        displayStudentDetails(newStudent);
    }

    /**
     * Displays all student records in a beautiful, formatted ASCII table.
     */
    private static void viewAllStudents() {
        System.out.println("--------------------------------------------------");
        System.out.println("               ALL STUDENT RECORDS                ");
        System.out.println("--------------------------------------------------");

        if (students.isEmpty()) {
            System.out.println("No records found in the database.");
            return;
        }

        // Print table header
        String border = "+--------+----------------------+-----+-----------------+---------+-------+";
        System.out.println(border);
        System.out.printf("| %-6s | %-20s | %-3s | %-15s | %-7s | %-5s |\n", 
                "ID", "Name", "Age", "Department", "Marks", "Grade");
        System.out.println(border);

        for (Student s : students) {
            System.out.printf("| %-6d | %-20s | %-3d | %-15s | %-7.2f | %-5s |\n",
                    s.getId(),
                    truncate(s.getName(), 20),
                    s.getAge(),
                    truncate(s.getDepartment(), 15),
                    s.getMarks(),
                    s.getGrade());
        }
        System.out.println(border);
        System.out.println("Total Records: " + students.size());
    }

    /**
     * Searches and displays a student record based on user-input ID.
     */
    private static void viewStudentById() {
        System.out.println("--------------------------------------------------");
        System.out.println("              VIEW STUDENT BY ID                  ");
        System.out.println("--------------------------------------------------");

        int id = readInt("Enter Student ID to view: ", 1, Integer.MAX_VALUE);
        Student s = findStudentById(id);

        if (s == null) {
            System.out.println("Error: Student with ID " + id + " was not found.");
        } else {
            displayStudentDetails(s);
        }
    }

    /**
     * Updates an existing student record. Allows selective field editing.
     */
    private static void updateStudent() {
        System.out.println("--------------------------------------------------");
        System.out.println("             UPDATE STUDENT RECORD                ");
        System.out.println("--------------------------------------------------");

        int id = readInt("Enter Student ID to update: ", 1, Integer.MAX_VALUE);
        Student s = findStudentById(id);

        if (s == null) {
            System.out.println("Error: Student with ID " + id + " was not found.");
            return;
        }

        System.out.println("\nStudent Found. Leave input blank (press ENTER) to keep the existing value.");
        System.out.println("--------------------------------------------------");

        // Update Name
        System.out.print("Enter Name [" + s.getName() + "]: ");
        String nameInput = scanner.nextLine().trim();
        if (!nameInput.isEmpty()) {
            s.setName(nameInput);
        }

        // Update Age
        while (true) {
            System.out.print("Enter Age [" + s.getAge() + "]: ");
            String ageInput = scanner.nextLine().trim();
            if (ageInput.isEmpty()) {
                break;
            }
            try {
                int age = Integer.parseInt(ageInput);
                if (age >= 16 && age <= 100) {
                    s.setAge(age);
                    break;
                } else {
                    System.out.println("Age must be between 16 and 100.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        // Update Department
        System.out.print("Enter Department [" + s.getDepartment() + "]: ");
        String deptInput = scanner.nextLine().trim();
        if (!deptInput.isEmpty()) {
            s.setDepartment(deptInput);
        }

        // Update Marks
        while (true) {
            System.out.print("Enter Marks [" + s.getMarks() + "]: ");
            String marksInput = scanner.nextLine().trim();
            if (marksInput.isEmpty()) {
                break;
            }
            try {
                double marks = Double.parseDouble(marksInput);
                if (marks >= 0.0 && marks <= 100.0) {
                    s.setMarks(marks);
                    break;
                } else {
                    System.out.println("Marks must be between 0.0 and 100.0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid decimal number.");
            }
        }

        System.out.println("\nSUCCESS: Student record successfully updated!");
        displayStudentDetails(s);
    }

    /**
     * Deletes a student record with confirmation.
     */
    private static void deleteStudent() {
        System.out.println("--------------------------------------------------");
        System.out.println("             DELETE STUDENT RECORD                ");
        System.out.println("--------------------------------------------------");

        int id = readInt("Enter Student ID to delete: ", 1, Integer.MAX_VALUE);
        Student s = findStudentById(id);

        if (s == null) {
            System.out.println("Error: Student with ID " + id + " was not found.");
            return;
        }

        System.out.println("Confirm deleting student record:");
        System.out.println("  ID  : " + s.getId());
        System.out.println("  Name: " + s.getName());
        System.out.print("\nAre you absolutely sure you want to delete this record? (y/N): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if (confirmation.equals("y") || confirmation.equals("yes")) {
            students.remove(s);
            System.out.println("\nSUCCESS: Student record deleted successfully.");
        } else {
            System.out.println("\nOperation cancelled. Student record was not deleted.");
        }
    }

    /**
     * Computes and prints class-wide statistics and metrics.
     */
    private static void viewStatistics() {
        System.out.println("==================================================");
        System.out.println("             CLASS STATISTICS & REPORT            ");
        System.out.println("==================================================");

        if (students.isEmpty()) {
            System.out.println("No records found to compute statistics.");
            return;
        }

        int totalCount = students.size();
        double sum = 0.0;
        int passCount = 0;

        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {
            double m = s.getMarks();
            sum += m;

            if (m >= 40.0) {
                passCount++;
            }
            if (m > highest.getMarks()) {
                highest = s;
            }
            if (m < lowest.getMarks()) {
                lowest = s;
            }
        }

        double average = sum / totalCount;
        double passPercentage = ((double) passCount / totalCount) * 100.0;

        System.out.printf("Total Enrolled Students : %d\n", totalCount);
        System.out.printf("Class Average Score     : %.2f%%\n", average);
        System.out.printf("Highest Academic Score  : %.2f%% (%s, ID: %d)\n", 
                highest.getMarks(), highest.getName(), highest.getId());
        System.out.printf("Lowest Academic Score   : %.2f%% (%s, ID: %d)\n", 
                lowest.getMarks(), lowest.getName(), lowest.getId());
        System.out.printf("Overall Passing Rate    : %.2f%% (%d of %d passed)\n", 
                passPercentage, passCount, totalCount);
        System.out.println("==================================================");
    }

    /**
     * Helper to print student details as a single card view.
     */
    private static void displayStudentDetails(Student s) {
        System.out.println("--------------------------------------------------");
        System.out.println("  ID         : " + s.getId());
        System.out.println("  Name       : " + s.getName());
        System.out.println("  Age        : " + s.getAge());
        System.out.println("  Department : " + s.getDepartment());
        System.out.println("  Marks      : " + String.format("%.2f", s.getMarks()) + "%");
        System.out.println("  Grade      : " + s.getGrade());
        System.out.println("--------------------------------------------------");
    }

    /**
     * Searches the ArrayList for a student with the given ID.
     */
    private static Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    /**
     * Helper to truncate a string to fit column widths cleanly.
     */
    private static String truncate(String text, int length) {
        if (text == null) return "";
        if (text.length() <= length) return text;
        return text.substring(0, length - 3) + "...";
    }

    /**
     * Robust integer input validation.
     */
    private static int readInt(String prompt, int min, int max) {
        int val;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                val = Integer.parseInt(input);
                if (val >= min && val <= max) {
                    return val;
                }
                System.out.printf("Input must be between %d and %d.\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter an integer.");
            }
        }
    }

    /**
     * Robust double input validation.
     */
    private static double readDouble(String prompt, double min, double max) {
        double val;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                val = Double.parseDouble(input);
                if (val >= min && val <= max) {
                    return val;
                }
                System.out.printf("Input must be between %.2f and %.2f.\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter a decimal number.");
            }
        }
    }

    /**
     * Robust string input validation.
     */
    private static String readString(String prompt, boolean allowEmpty) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty() && !allowEmpty) {
                System.out.println("Input cannot be empty. Please enter a valid text.");
            } else {
                return input;
            }
        }
    }
}
