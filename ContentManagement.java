
import java.util.ArrayList;
import java.util.Scanner;

class Content {
    String title;
    String text;

    Content(String title, String text) {
        this.title = title;
        this.text = text;
    }

    // Override toString method to provide a string representation of content
    @Override
    public String toString() {
        return "Title: " + title + ", \n " + text;
    }
}

public class ContentManagement {
    static ArrayList<Content> contents = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    // Method to add content
    static void addContent() {
        System.out.print("Enter Title: ");
        String type = scanner.nextLine();
        System.out.print("Enter Text: ");
        String location = scanner.nextLine();

        // Add new content to the list
        contents.add(new Content(type, location));
        System.out.println("Content added successfully!");
    }

    // Method to add content
    static void updateContent() {
        System.out.println("Select Content to update:");
        // Display list of current contents with their indices
        for (int i = 0; i < contents.size(); i++) {
            System.out.println(i + 1 + ". " + contents.get(i));
        }

        // Read user input for content selection
        int index = scanner.nextInt() - 1;
        scanner.nextLine(); // Consume newline

        // Check if the selected index is valid
        if (index >= 0 && index < contents.size()) {
            System.out.print("Enter new title: ");
            String type = scanner.nextLine();
            System.out.print("Enter new text: ");
            String location = scanner.nextLine();

            // Update the content at the selected index
            contents.set(index, new Content(type, location));
            System.out.println("Content updated successfully!");
        } else {
            System.out.println("Invalid selection!");
        }
    }

    // Method to delete content
    static void deleteContent() {
        System.out.println("Select content to delete:");
        // Display list of current contents with their indices
        for (int i = 0; i < contents.size(); i++) {
            System.out.println(i + 1 + ". " + contents.get(i));
        }

        // Read user input for content selection
        int index = scanner.nextInt() - 1;
        scanner.nextLine(); // Consume newline

        // Check if the selected index is valid
        if (index >= 0 && index < contents.size()) {
            contents.remove(index);// Remove the content at the selected index
            System.out.println("Content deleted successfully!");
        } else {
            System.out.println("Invalid selection!");
        }
    }

    // Method to view content
    static void viewContent() {
        if (contents.isEmpty()) {
            System.out.println("No statuses available.");
        } else {
            // Iterate over each content and print its details
            for (Content content : contents) {
                System.out.println(content);
            }
        }
    }
}
