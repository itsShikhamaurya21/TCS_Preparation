import java.util.Scanner;

public class Question2 {
  public static int minMatrix(int arr[][], int m, int n) {

    int min = arr[0][0];
    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[i].length; j++) {
        if (arr[i][j] < min) {
          min = arr[i][j];
        }
      }
    }
    return min;

  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int m = sc.nextInt();
    int n = sc.nextInt();
    int arr[][] = new int[m][n];
    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        arr[i][j] = sc.nextInt();
      }
    }
    if (m == 0 || n == 0) {
      System.out.print("Invalid Input");
    } else {
      System.out.print(minMatrix(arr, m, n));
      ;
    }
  }

}
