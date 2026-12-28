import java.util.Arrays;
import java.util.Scanner;
import java.util.HashMap;

public class RankTransform {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }
    HashMap<Integer, Integer> map = new HashMap<>();
    int arr1[] = arr.clone();
    Arrays.sort(arr1);
    int rank = 1;
    for (int i = 0; i < n; i++) {
      if (!map.containsKey(arr1[i])) {
        map.put(arr1[i], rank);
        rank++;
      }
    }

    for (int i = 0; i < arr.length; i++) {
      arr[i] = map.get(arr[i]);
    }
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
  }
}
