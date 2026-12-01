import java.util.*;
import java.util.regex.*;
 
public class BalanceHTML {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
 
        Matcher m = Pattern.compile("<(/?)([pbiu])>", Pattern.CASE_INSENSITIVE).matcher(text);
        ArrayDeque<String> stack = new ArrayDeque<>();
        boolean balanced = true;
 
        while (m.find()) {
            String tag = m.group(2).toLowerCase();
            if (m.group(1).isEmpty()) {
                stack.push(tag);                                  // opening tag
            } else if (stack.isEmpty() || !stack.pop().equals(tag)) {
                balanced = false; break;                          // closing tag mismatch
            }
        }
        if (!stack.isEmpty()) balanced = false;
        System.out.println(balanced ? "Balance" : "Not balance");
    }
}
