import java.util.*;

public class ArmStrong {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int N = n;
    int sum = 0;
    while (N > 0) {
      int di = N % 10;
      sum = sum + di * di * di;
      N = N / 10;
    }
    if (sum == n) {
      System.out.println("ArmStromg");
    } else {
      System.out.println("Not ArmStrong");
    }
  }
}
