import java.util.Scanner;
public class palindrome {
    public static void main() {
        System.out.println("Enter a number:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int num1 = num;
        int sum = 0;
        while (num != 0) {
            int rem = num % 10;
            sum = (sum * 10 + rem) ;
            num = num / 10;
        }
        System.out.println("Reverse of the entered number is "+ sum);
        int flag = 0;
        if (sum == num1){
            System.out.println("The entered number is Palindrome");
            flag = 1;
        }
        if (flag == 0){
            System.out.println("The entered number is not Palindrome");
        }
    }
}
