import java.util.Scanner;
import java.util.Stack;

public class PostfixEvaluation {

  // approach
  // if number then push into the stack
  // if operator then pob the second element and pop the first operand and
  // calculte a and b with operator
  // the then return the result
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();
    Stack<Integer> stack = new Stack<>();
    for (int i = 0; i < str.length(); i++) {
      char ch = str.charAt(i);
      if (Character.isDigit(ch)) {
        stack.push(ch - '0');
      } else {
        int b = stack.pop();
        int a = stack.pop();
        switch (ch) {
          case '+':
            stack.push(a + b);
            break;
          case '-':
            stack.push(a - b);
            break;
          case '*':
            stack.push(a * b);
            break;
          case '/':
            stack.push(a / b);
            break;
        }
      }
    }
    int res = stack.pop();
    System.out.println(res);
  }
}
