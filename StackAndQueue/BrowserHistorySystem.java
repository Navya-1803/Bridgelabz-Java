import java.util.Stack;

/*
 * Scenario: Browser History Management System
 *
 * A browser maintains the history of visited webpages.
 *
 * Requirements:
 * 1. Use Stack to store visited webpages.
 * 2. Push new webpages onto the stack.
 * 3. Pop the current webpage when the user goes back.
 * 4. Peek to display the current webpage.
 * 5. Display browsing history.
 * 6. Handle empty stack conditions.
 */

class BrowserHistory {

    private Stack<String> history = new Stack<>();

    // Add a webpage to browsing history.
    public void visitPage(String page) {
        history.push(page);
        System.out.println("Visited: " + page);
    }

    // Remove current page and return to previous page.
    public void goBack() {

        if (history.size() > 1) {
            System.out.println("Leaving: " + history.pop());
            System.out.println("Current Page: " + history.peek());
        } else {
            System.out.println("No previous webpage available.");
        }
    }

    // Display current webpage.
    public void currentPage() {

        if (!history.isEmpty()) {
            System.out.println("Current Page: " + history.peek());
        } else {
            System.out.println("No webpage visited.");
        }
    }

    // Display all browsing history.
    public void displayHistory() {
        System.out.println("Browsing History: " + history);
    }
}

public class BrowserHistorySystem {

    public static void main(String[] args) {

        BrowserHistory browser = new BrowserHistory();

        browser.visitPage("google.com");
        browser.visitPage("youtube.com");
        browser.visitPage("github.com");

        System.out.println();

        browser.currentPage();

        System.out.println("\nGoing Back:");
        browser.goBack();

        System.out.println("\nComplete History:");
        browser.displayHistory();
    }
}
