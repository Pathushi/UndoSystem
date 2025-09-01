


import java.util.Stack;

public class TextEditor {
    private StringBuilder text;
    private Stack<String> history;

    public TextEditor() {
        text = new StringBuilder();
        history = new Stack<>();
    }

    // Add text and save current state to history
    public void addText(String newText) {
        history.push(text.toString());
        text.append(newText);
    }

    // Undo last action
    public void undo() {
        if (!history.isEmpty()) {
            text = new StringBuilder(history.pop());
        } else {
            System.out.println("Nothing to undo!");
        }
    }

    // Display current text
    public void showText() {
        System.out.println("Current Text: " + text);
    }
}
