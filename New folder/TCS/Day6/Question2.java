
// input=arr[]=[1,2,3,4,5]
// arr2[]=[1,2,3]
// output arr[]=[1,2,3]

import java.util.*;

public class Question2 {
  public static void Matching(int arr1[], int arr2[]) {
    Set<Integer> set = new HashSet<>();

    for (int i = 0; i < arr1.length; i++) {
      set.add(arr1[i]);
    }
    for (int i = 0; i < arr2.length; i++) {
      set.add(arr2[i]);
    }
    for (int i : set) {
      System.out.print(i + " ");
    }
    System.out.println("count is " + set.size());
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    int arr1[] = new int[n];
    int arr2[] = new int[m];
    for (int i = 0; i < n; i++) {
      arr1[i] = sc.nextInt();
    }
    for (int i = 0; i < m; i++) {
      arr2[i] = sc.nextInt();
    }
    Matching(arr1, arr2);
  }
}
