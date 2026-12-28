import java.util.*;

public class Swap {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    System.out.print("Before Swapping " + n + " " + m + "\n");
    int temp = n;
    n = m;
    m = temp;
    System.out.print("After Swapping " + n + " " + m);
  }

}
