import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private String course;
    private double gpa;
public Student(int id, String name, String course, double gpa) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.gpa = gpa;
}
public int getId() { return id; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Name: %-18s | Course: %-12s | GPA: %.2f", id, name, course, gpa);
    }
}
class StudentManager {
    private List<Student> students;
    private final String FILE_NAME = "students.dat";

    public StudentManager() {
        this.students = loadFromFile();
    }

    public void addStudent(Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("Error: Student with ID " + student.getId() + " already exists.");
                return;
            }
        }
        students.add(student);
        saveToFile();
        System.out.println("Student added successfully!");
    }
 public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }
     public void updateStudent(int id, String newName, String newCourse, double newGpa) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(newName);
                s.setCourse(newCourse);
                s.setGpa(newGpa);
                saveToFile();
                System.out.println("Student record updated!");
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }
public void deleteStudent(int id) {
        // Using removeIf from Java Collections
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) {
            saveToFile();
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }
private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
@SuppressWarnings("unchecked")
    private List<Student> loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}

