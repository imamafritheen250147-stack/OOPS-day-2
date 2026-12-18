
public class Main {
    public static void main(String[] args) {
        String email = "student@gmail.com";

        String pattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if (email.matches(pattern)) {
            System.out.println("Valid Email Format");
        } else {
            System.out.println("Invalid Email Format");
        }
    }
}
