// input=arr[]=[1,2,3,4,5]
// arr2[]=[1,2,3]
// output arr[]=[1,2,3]

import java.util.*;

public class Question1 {
  public static void Matching(int arr1[], int arr2[]) {
    Map<Integer, Integer> map = new HashMap<>();
    ArrayList<Integer> list = new ArrayList<>();
    for (int i = 0; i < arr1.length; i++) {
      if (map.containsKey(arr1[i])) {
        int freq = map.get(arr1[i]);
        map.put(arr1[i], freq + 1);
      } else {
        map.put(arr1[i], 1);
      }
    }
    int count = 0;
    for (int i = 0; i < arr2.length; i++) {
      if (map.containsKey(arr2[i])) {
        count++;
        list.add(arr2[i]);

      }
    }
    for (int i = 0; i < list.size(); i++) {
      System.out.print(list.get(i) + " ");
    }
    System.out.println("count is " + count);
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
