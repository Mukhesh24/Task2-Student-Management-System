/**
 * Represents a Student record with basic fields and grade calculation.
 */
public class Student {
    private int id;
    private String name;
    private int age;
    private String department;
    private double marks;

    /**
     * Constructor to initialize all student fields.
     * 
     * @param id         Unique student identifier.
     * @param name       Name of the student.
     * @param age        Age of the student.
     * @param department Academic department.
     * @param marks      Academic marks (0.0 to 100.0).
     */
    public Student(int id, String name, int age, String department, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    /**
     * Calculates the letter grade of the student based on their marks.
     * 
     * @return Letter grade as a String.
     */
    public String getGrade() {
        if (marks >= 90.0) {
            return "A";
        } else if (marks >= 80.0) {
            return "B";
        } else if (marks >= 70.0) {
            return "C";
        } else if (marks >= 60.0) {
            return "D";
        } else if (marks >= 50.0) {
            return "E";
        } else {
            return "F";
        }
    }
}
