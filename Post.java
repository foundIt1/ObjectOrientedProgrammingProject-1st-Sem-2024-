import java.util.Scanner;

/**
 *
 * @author tripl
 */

public class Post {
    private String title;
    private String content;
    private String Q1;
    private String Q2;
    private int Ans1;
    private int Ans2;
    private int UserAns1;
    private int UserAns2;

    static Scanner scanner = new Scanner(System.in);
    static display dp = new display();

    public Post(String title, String content, String quiz1, String quiz2, int ans1, int ans2) {
        this.title = title;
        this.content = content;
        this.Q1 = quiz1;
        this.Q2 = quiz2;
        this.Ans1 = ans1;
        this.Ans2 = ans2;
    }

    public Post() {
    }

    public void storeUserAns1(int ans) {
        this.UserAns1 = ans; // stores the user's answer for Q1
    }

    public void storeUserAns2(int ans) {
        this.UserAns2 = ans; // stores the user's answer for Q2
    }

    public void overallMarks() {
        int overall = 0;
        if (this.UserAns1 == this.Ans1) {
            overall += 1;
        }
        if (this.UserAns2 == this.Ans2) {
            overall += 1;
        }
        System.out.println("You got: " + overall + "/2"); // calculates the marks user got for the quiz
    }

    static void addPost(database db) {
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Text: ");
        String content = scanner.nextLine();
        System.out.print("Enter Quiz1: ");
        String quiz1 = scanner.nextLine();
        System.out.print("Enter the answer in int: ");
        int ans1 = scanner.nextInt();
        while (ans1 < 1 || ans1 > 3) {
            System.out.print("Invalid number! Reenter: "); // if invalid number is entered, ask admin to reenter a valid
                                                           // one
            ans1 = scanner.nextInt();
        }
        System.out.print("Enter quiz2: ");
        scanner.nextLine();
        String quiz2 = scanner.nextLine();
        System.out.print("Enter answer for last quiz: ");
        int ans2 = scanner.nextInt();
        while (ans2 < 1 || ans2 > 3) {
            System.out.print("Invalid number! Reenter: ");
            ans2 = scanner.nextInt();
        }

        db.storePost(new Post(title, content, quiz1, quiz2, ans1, ans2)); // stores the new post in database as an array
        System.out.println("Post added successfully!");
    }

    static void editPost(database db, int editPost) {

        Post p = db.getPostAt(editPost);

        scanner.nextLine();
        System.out.print("Enter new title: ");
        String title = scanner.nextLine();
        System.out.print("Enter new content: ");
        String content = scanner.nextLine();
        System.out.print("Enter new question 1: ");
        String ques1 = scanner.nextLine();
        System.out.print("Enter new question 2: ");
        String ques2 = scanner.nextLine();
        System.out.print("Enter new answer 1: ");
        int ans1 = scanner.nextInt();
        System.out.print("Enter new answer 2: ");
        int ans2 = scanner.nextInt();

        db.updatePost(editPost, new Post(title, content, ques1, ques2, ans1, ans2));
        System.out.println("Post updated successfully!");

    }

    static void deletePost(database db, int deletePost) {
        db.deletePost(deletePost);
        System.out.println("Post deleted successfully!");
    }

    public String getTitle() {
        return this.title;
    }

    public String getContent() {
        return this.content;
    }

    public String getQ1() {
        return this.Q1;
    }

    public String getQ2() {
        return this.Q2;
    }

}