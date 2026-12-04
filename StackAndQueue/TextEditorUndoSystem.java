import java.util.Stack;

/*
 * Scenario: Text Editor Undo System
 *
 * A text editor allows users to undo previous text modifications.
 *
 * Requirements:
 * 1. Use Stack to maintain previous text states.
 * 2. Save the current text before every modification.
 * 3. Use pop() to restore the previous state.
 * 4. Display the current text.
 * 5. Handle situations where no undo operation is possible.
 */

class TextEditor {

    private String currentText = "";

    private Stack<String> undoStack = new Stack<>();

    // Add new text to the editor.
    public void writeText(String newText) {

        // Save the previous state before modifying the text.
        undoStack.push(currentText);

        currentText += newText;

        System.out.println("Text Updated: " + currentText);
    }

    // Restore the previous text.
    public void undo() {

        if (!undoStack.isEmpty()) {

            currentText = undoStack.pop();

            System.out.println("Undo Successful!");
        } else {
            System.out.println("Nothing to undo.");
        }
    }

    // Display current text.
    public void displayText() {
        System.out.println("Current Text: " + currentText);
    }
}

public class TextEditorUndoSystem {

    public static void main(String[] args) {

        TextEditor editor = new TextEditor();

        editor.writeText("Hello ");
        editor.writeText("World");
        editor.writeText(" Java");

        System.out.println("\nCurrent Document:");
        editor.displayText();

        System.out.println("\nPerforming Undo:");
        editor.undo();

        editor.displayText();

        System.out.println("\nPerforming Another Undo:");
        editor.undo();

        editor.displayText();
    }
}