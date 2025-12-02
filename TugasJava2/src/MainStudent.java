import java.util.Scanner;

public class MainStudent {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentRepository repo = new StudentRepository();

        while (true) {
            System.out.println("\n=== Student Menu ===");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Find Student by NPM");
            System.out.println("4. Find Students by GPA");
            System.out.println("5. Show All Students");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("NPM: ");
                    String npm = input.nextLine();
                    System.out.print("Name: ");
                    String name = input.nextLine();
                    System.out.print("GPA: ");
                    double gpa = input.nextDouble();
                    repo.add(new Student(npm, name, gpa));
                }

                case 2 -> {
                    System.out.print("Enter NPM to remove: ");
                    String npm = input.nextLine();
                    repo.remove(npm);
                    System.out.println("Removed!");
                }

                case 3 -> {
                    System.out.print("Enter NPM: ");
                    String npm = input.nextLine();
                    Student s = repo.findByNpm(npm);
                    if (s != null) s.display();
                    else System.out.println("Not Found!");
                }

                case 4 -> {
                    System.out.print("Min GPA: ");
                    double min = input.nextDouble();
                    for (Student s : repo.getStudentsByGpa(min)) {
                        s.display();
                    }
                }

                case 5 -> repo.displayAll();
                case 6 -> {
                    System.out.println("Goodbye!");
                    return;
                }
            }
        }
    }
}
