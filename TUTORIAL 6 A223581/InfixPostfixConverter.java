import java.util.*;
 
public class InfixPostfixConverter {
    static int prec(String op) {
        switch (op) {
            case "+": case "-": return 1;
            case "*": case "/": return 2;
            default: return 0;
        }
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().replace('–', '-').trim();   // handle en dash
        ArrayDeque<String> stack = new ArrayDeque<>();
        StringBuilder out = new StringBuilder();
 
        for (String t : line.split("\\s+")) {
            if (t.matches("\\d+")) {
                out.append(t).append(" ");
            } else if (t.equals("(")) {
                stack.push(t);
            } else if (t.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("("))
                    out.append(stack.pop()).append(" ");
                if (!stack.isEmpty()) stack.pop();               // remove "("
            } else {                                              // operator
                while (!stack.isEmpty() && !stack.peek().equals("(")
                        && prec(stack.peek()) >= prec(t))
                    out.append(stack.pop()).append(" ");
                stack.push(t);
            }
        }
        while (!stack.isEmpty()) out.append(stack.pop()).append(" ");
        System.out.println(out.toString().trim());
    }
}
