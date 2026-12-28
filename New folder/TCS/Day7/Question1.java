
import java.util.Scanner;
import java.util.Stack;

public class Question1 {
  public static Stack<Integer> reverseRecursion(int arr[]) {
    Stack<Integer> st = new Stack<>();
    for (int i = arr.length - 1; i >= 0; i--) {

      st.push(arr[i]);

    }
    return st;
  }

  public static void main(String rargs[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }
    System.out.println(reverseRecursion(arr));
  }
}
