import java.util.*;

public class Question4 {
  public static void FirstSecondLargest(int arr[]) {
    int max = Integer.MIN_VALUE;
    int secMax = Integer.MIN_VALUE;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] > max) {
        secMax = max;
        max = arr[i];
      } else if (arr[i] > secMax && arr[i] != max) {
        secMax = arr[i];
      }
    }
    int sum = max + secMax;
    System.out.println("First largest and sec largest sum  is " + sum);
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];
    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }
    FirstSecondLargest(arr);
  }
}
