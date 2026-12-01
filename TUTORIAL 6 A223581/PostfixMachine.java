import java.util.*;
 
public class PostfixMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
 
        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }
 
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (String t : line.split("\\s+")) {
            if (t.equals(";")) break;
            if (t.matches("\\d+")) {
                stack.push(Integer.parseInt(t));
            } else {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                switch (t) {
                    case "+": stack.push(operand1 + operand2); break;
                    case "-": stack.push(operand1 - operand2); break;
                    case "*": stack.push(operand1 * operand2); break;
                    case "/": stack.push(operand1 / operand2); break;
                }
            }
        }
        System.out.println(stack.pop());
    }
}
