import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Parol kiriting: ");
        String pass = sc.nextLine();

        if(pass.length() >= 8 && pass.matches(".*[0-9].*") && pass.matches(".*[A-Z].*"))
            System.out.println("Parol kuchli");
        else
            System.out.println("Parol zaif");
    }
}