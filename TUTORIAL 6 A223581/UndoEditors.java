import java.util.*;

class UndoEditor {
    private ArrayDeque<String> textStack;
    private ArrayDeque<String> undoStack;

    public UndoEditor() {
        textStack = new ArrayDeque<>();
        undoStack = new ArrayDeque<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    public String undo() {
        if (textStack.isEmpty()) return null;
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = undoStack.descendingIterator();   // oldest first
        while (it.hasNext()) sb.append(it.next()).append(" ");
        System.out.println(sb.toString().trim());
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = textStack.descendingIterator();   // oldest first
        while (it.hasNext()) sb.append(it.next()).append(" ");
        System.out.println(sb.toString().trim());
    }
}

public class UndoEditors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (sc.hasNextLine()) {
            String word = sc.nextLine().trim();
            if (word.equals("EXIT")) break;
            if (word.equalsIgnoreCase("undo")) {
                if (editor.undo() == null) System.out.println("Nothing to undo.");
            } else if (!word.isEmpty()) {
                editor.addText(word);
            }
        }
        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}