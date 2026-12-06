import java.util.Scanner;

public class Question5 {
  public static int TowerOfHanoi(int n) {
    if (n == 0)
      return 0;
    return (int) Math.pow(2, n) - 1;
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    System.out.println(TowerOfHanoi(n));
  }
}
