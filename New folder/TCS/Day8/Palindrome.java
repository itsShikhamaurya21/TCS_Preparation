import java.util.Scanner;

public class Palindrome {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    int N = n;
    int rev = 0;
    while (N > 0) {
      rev = rev * 10 + N % 10;
      N = N / 10;
    }
    if (rev == n) {
      System.out.println("Palindrome");
    } else {
      System.out.println("Not Palindrome");
    }
  }
}
