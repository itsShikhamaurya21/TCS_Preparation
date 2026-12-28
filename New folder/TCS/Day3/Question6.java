import java.util.Scanner;

public class Question6 {
  public static int findfrequency(int arr[]) {
    if (arr.length < 2) {
      System.out.println("NON");
      return 0;
    }
    int diff = arr[1] - arr[0];
    for (int i = 1; i < arr.length; i++) {
      if (arr[i] - arr[i - 1] != diff) {
        System.out.println("NON");
        return 0;
      }
    }
    return diff;
  }cd

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];
    for (int i = 0; i < n; i++) {

      arr[i] = sc.nextInt();
      if (arr[i] < 0) {
        System.out.println("Invalid Input");
        return;
      }
    }
    System.out.println(findfrequency(arr));
  }
}
