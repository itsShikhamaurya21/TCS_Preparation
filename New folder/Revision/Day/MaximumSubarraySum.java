import java.util.Scanner;

public class MaximumSubarraySum {
  public static int maxSubArraySum(int arr[], int k) {

    int max = 0;
    for (int i = 0; i < arr.length; i++) {
      int sum = 0;
      for (int j = i; j < arr.length; j++) {
        sum = sum + arr[j];

        if (sum == k) {
          max = Math.max(max, j - i + 1);
        }
      }
    }
    return max;
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int k = sc.nextInt();
    int arr[] = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }
    // maxSubArraySum(arr, k);
    System.out.println(maxSubArraySum(arr, k));
  }
}
