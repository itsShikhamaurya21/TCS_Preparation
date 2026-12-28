import java.util.*;

public class Question2 {
  public static void peak(int arr[]) {
    ArrayList<Integer> list = new ArrayList<>();
    for (int i = 1; i < arr.length; i++) {
      if (arr[i - 1] > arr[i]) {
        list.add(arr[i - 1]);
      }
    }
    for (int i = 0; i < list.size(); i++) {
      System.out.println(list.get(i));
    }

  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }
    peak(arr);
  }
}
