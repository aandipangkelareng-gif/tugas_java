public class Main {
    public static void main(String[] args) {
        StudentRepository repo = new StudentRepository();
        StudentService service = new StudentService(repo);
        StudentController controller = new StudentController(service, repo);

        controller.start();
    }
}
