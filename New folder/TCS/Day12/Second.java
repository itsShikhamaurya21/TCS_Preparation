import java.util.*;

public class Second {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int max = Integer.MIN_VALUE;
    int secMax = Integer.MIN_VALUE;
    int arr[] = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }
    for (int i = 0; i < n; i++) {
      if (arr[i] > max) {
        secMax = max;
        max = arr[i];
      } else if (arr[i] > secMax && max != arr[i]) {
        secMax = arr[i];
      }
    }
    System.out.println("Maximum " + max);
    System.out.println("Second maximum " + secMax);
  }
}
