import java.util.Scanner;
public class print {
    public static void main() {
        System.out.println("Enter your name:");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println("Enter your Roll number");
        int roll = sc.nextInt();
        System.out.println("Enter your section");
        String section = sc.next();
        System.out.println("Enter your branch");
        String branch = sc.next();
        System.out.println("My Name is "+ name);
        System.out.println("My Roll number is "+ roll);
        System.out.println("My Section is "+ section);
        System.out.println("My Branch is "+ branch);
    }
}
