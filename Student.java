public abstract class Student {
    private String studentName;
    private String studentId;
    private double marks;

    public Student(String studentName, String studentId, double marks) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.marks = marks;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Abstract method for different pass criteria
    public abstract boolean isPass();

    public void displayInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
    }
}
