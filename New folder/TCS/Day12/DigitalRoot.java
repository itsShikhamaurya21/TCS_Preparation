import java.util.Scanner;

public class DigitalRoot {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int N = n;
    int sum = 0;
    while (n >= 10) {
      N = n;
      sum = 0;
      while (N > 0) {
        int di = N % 10;
        sum = sum + di;
        N = N / 10;
      }
      n = sum;
    }
    System.out.println(sum);
  }
}
