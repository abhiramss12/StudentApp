import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentDAO.initializeDatabase();

        while (true) {
            System.out.println("\n==== Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Grade: ");
                    sc.nextLine();
                    String grade = sc.nextLine();
                    Student s1 = new Student(name, age, grade);
                    StudentDAO.addStudent(s1);
                    break;

                case 2:
                    StudentDAO.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter New Name: ");
                    sc.nextLine();
                    String uname = sc.nextLine();
                    System.out.print("Enter New Age: ");
                    int uage = sc.nextInt();
                    System.out.print("Enter New Grade: ");
                    sc.nextLine();
                    String ugrade = sc.nextLine();
                    Student s2 = new Student(uid, uname, uage, ugrade);
                    StudentDAO.updateStudent(s2);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    StudentDAO.deleteStudent(did);
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
