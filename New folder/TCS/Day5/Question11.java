import java.util.Scanner;

public class Question11 {
  public static int sumofprime(int n, int m) {
    int sum = 0;
    for (int i = n; i <= n + m; i++) {
      if (i < 2) {
        continue;
      }
      boolean isPrime = true;
      for (int j = 2; j <= Math.sqrt(i); j++) {
        if (i % j == 0) {
          isPrime = false;
          break;
        }
      }
      if (isPrime) {
        sum += i;
      }
    }
    return sum;
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    System.out.println(sumofprime(n, m));

  }
}
