import java.util.Scanner;

public class Question4 {
  public static void printMatrix(int arr[][], int n, int m) {
    for (int i = 0; i < n; i++) {
      if (i % 2 != 0) {
        for (int j = m - 1; j >= 0; j--) {
          System.out.print(arr[i][j] + " ");
        }
      } else {
        for (int j = 0; j < m; j++) {
          System.out.print(arr[i][j] + " ");
        }
      }
    }

  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    int arr[][] = new int[n][m];
    for (int i = 0; i < n; i++) {

      for (int j = 0; j < m; j++) {
        arr[i][j] = sc.nextInt();
      }
    }
    System.out.println("The matrix is:");
    printMatrix(arr, n, m);
  }
}
