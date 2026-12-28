import java.util.*;

public class Question3 {
  public static boolean ArraySorted(int arr[]) {
    int count = 0;
    for (int i = 1; i < arr.length; i++) {
      if (arr[i - 1] > arr[i]) {
        count++;
      }
    }
    if (arr[arr.length - 1] > arr[0]) {
      count++;
    }
    return count <= 1;
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();

    }
    System.out.println(ArraySorted(arr));
  }
}
