import java.util.*;
 
public class BalanceSymbol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
 
        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }
 
        ArrayDeque<Character> stack = new ArrayDeque<>();
        boolean balanced = true;
        for (char ch : line.toCharArray()) {
            if (ch == '(' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']') {
                if (stack.isEmpty()) { balanced = false; break; }
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == ']' && open != '[')) {
                    balanced = false; break;
                }
            }                                    // other characters are ignored
        }
        if (!stack.isEmpty()) balanced = false;
        System.out.println(balanced ? "Balance" : "Unbalance");
    }
}
