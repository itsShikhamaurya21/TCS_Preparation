
import java.util.Scanner;

public class FibonacciSeries {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int f0 = 0;
    int f1 = 1;
    for (int i = 1; i <= n; i++) {
      System.out.print(f0 + " ");
      int f2 = f0 + f1;

      f0 = f1;
      f1 = f2;
    }
  }
}
