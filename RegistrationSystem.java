import java.util.ArrayList;

public class RegistrationSystem {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void modifyMarks(String studentId, double newMarks) {
        for (Student s : students) {
            if (s.getStudentId().equals(studentId)) {
                s.setMarks(newMarks);
                System.out.println("Marks updated successfully for " + s.getStudentName());
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public void showAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
        } else {
            for (Student s : students) {
                s.displayInfo();
            }
        }
    }
}
