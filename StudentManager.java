import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StudentManager {
    private List<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.run();
    }

    public void run() {
        while (true) {
            System.out.println("\n--- Student Record Manager ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option! Try again.");
            }
        }
    }

    private void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (findStudentById(id).isPresent()) {
            System.out.println("Student with this ID already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        students.add(new Student(id, name, age, email));
        System.out.println("Student added successfully.");
    }

    private void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\nStudent Records:");
        students.forEach(System.out::println);
    }

    private void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        Optional<Student> optionalStudent = findStudentById(id);
        if (optionalStudent.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }

        Student student = optionalStudent.get();

        System.out.print("Enter new name (current: " + student.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.isBlank()) {
            student.setName(name);
        }

        System.out.print("Enter new age (current: " + student.getAge() + "): ");
        String ageInput = scanner.nextLine();
        if (!ageInput.isBlank()) {
            student.setAge(Integer.parseInt(ageInput));
        }

        System.out.print("Enter new email (current: " + student.getEmail() + "): ");
        String email = scanner.nextLine();
        if (!email.isBlank()) {
            student.setEmail(email);
        }

        System.out.println("Student updated successfully.");
    }

    private void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        Optional<Student> optionalStudent = findStudentById(id);
        if (optionalStudent.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(optionalStudent.get());
        System.out.println("Student deleted successfully.");
    }

    private Optional<Student> findStudentById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }
}
