import java.util.Scanner;

public class MaxSum {
  public static void maxSum(int arr[]) {
    int max = 0;
    for (int i = 0; i < arr.length - 1; i++) {
      int sum = 0;
      for (int j = i; j <= (i + 1); j++) {
        sum = sum + arr[j];
        max = Math.max(max, sum);
      }

    }
    System.out.println(max);
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int x = sc.nextInt();
    int arr[] = new int[x];
    for (int i = 0; i < x; i++) {
      arr[i] = sc.nextInt();
    }
    maxSum(arr);
  }

}
