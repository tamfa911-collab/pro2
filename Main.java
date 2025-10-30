import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RegistrationSystem system = new RegistrationSystem();

        while (true) {
            System.out.println("\n===== Registration System Menu =====");
            System.out.println("1. Add Undergraduate Student");
            System.out.println("2. Add Graduate Student");
            System.out.println("3. Modify Student Marks");
            System.out.println("4. Show All Students");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String uname = input.nextLine();
                    System.out.print("Enter ID: ");
                    String uid = input.nextLine();
                    System.out.print("Enter marks: ");
                    double umarks = input.nextDouble();
                    system.addStudent(new UndergradStudent(uname, uid, umarks));
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    String gname = input.nextLine();
                    System.out.print("Enter ID: ");
                    String gid = input.nextLine();
                    System.out.print("Enter marks: ");
                    double gmarks = input.nextDouble();
                    system.addStudent(new GradStudent(gname, gid, gmarks));
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    String sid = input.nextLine();
                    System.out.print("Enter new marks: ");
                    double newMarks = input.nextDouble();
                    system.modifyMarks(sid, newMarks);
                    break;

                case 4:
                    system.showAllStudents();
                    break;

                case 5:
                    System.out.println("Exiting system... Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
