public class display {

    public display() {
    }

    public void printLogin() {
        String login = "Login Page";
        System.out.println("==================");
        System.out.printf("|%13s   |\n", login);
        System.out.println("==================");
    }

    public void printPosts(Post[] postArray) {
        System.out.println("PNo   Title");
        System.out.println("--------------------------------");
        for (int i = 0; i < postArray.length; i++) {
            System.out.printf("%3d    %-26s\n", (i + 1), postArray[i].getTitle()); // prints the list of posts
        }
        System.out.println("0. Back to Menu");
    }

    public void viewPost(Post p) {
        System.out.println("Title: " + p.getTitle() + "\n\n"); // prints the post's Title
        System.out.println("Content: " + p.getContent()); // prints the Content of the post
    }

    public void attemptQuiz(Post p, int qNum) {
        if (qNum == 0) {
            System.out.println(p.getQ1()); // prints the first question of the quiz
        } else if (qNum == 1) {
            System.out.println(p.getQ2()); // prints the second question of the quiz
        }
    }

    public void adminMenu() {
        System.out.println("\n~ADMIN MENU~");
        System.out.println("1. Create a Post");
        System.out.println("2. View Posts");
        System.out.println("3. Edit Post");
        System.out.println("4. Delete Post");
        System.out.println("\nSelct 0 to log out.");
        System.out.print("Choose: ");
    }

    public void printQuizForEdit(String[] quiz) {
        for (int i = 0; i < quiz.length; i++) {
            System.out.println((i + 1) + ". " + quiz[i]);
        }
    }

    public void printFirstDisplay(){
        System.out.println("1. Login");
        System.out.println("2. Register a new account");
        System.out.print("Choose what to do: ");
    }

    public void registerDisplay(int currId) {
        System.out.println("This is your ID, please remember, " + "\"" + currId + "\"");
        System.out.print("Please enter your password: ");
    }

    public void printUserMenu() {
        System.out.println("1. List of articles");
        System.out.println("2. Use search bar");
        System.out.println("3. \"How to use\"");
        System.out.println("0. LogOut");
    }
}