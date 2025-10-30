public class GradStudent extends Student {

    public GradStudent(String studentName, String studentId, double marks) {
        super(studentName, studentId, marks);
    }

    @Override
    public boolean isPass() {
        return getMarks() >= 80;
    }

    @Override
    public void displayInfo() {
        System.out.println("Graduate Student:");
        super.displayInfo();
        System.out.println("Passing Status: " + (isPass() ? "Passed" : "Failed"));
        System.out.println("-----------------------------------");
    }
}
