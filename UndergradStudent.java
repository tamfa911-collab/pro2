public class UndergradStudent extends Student {

    public UndergradStudent(String studentName, String studentId, double marks) {
        super(studentName, studentId, marks);
    }

    @Override
    public boolean isPass() {
        return getMarks() >= 60;
    }

    @Override
    public void displayInfo() {
        System.out.println("Undergraduate Student:");
        super.displayInfo();
        System.out.println("Passing Status: " + (isPass() ? "Passed" : "Failed"));
        System.out.println("-----------------------------------");
    }
}
