import java.util.Scanner;

/**
 *
 * @author tripl
 */
public class main {
    static int currId = 5;

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        database db = new database(); // creating database class
        display dp = new display(); // creating display class
        Post post = new Post();
        searchbar sb = new searchbar();

        user Peter = new user("thisalegitpassword", 00001, "Peter"); // making account
        db.storeUser(Peter); // storing account in database as an array
        user Jane = new user("ILoveFortNite", 00002, "Jane"); // making account
        db.storeUser(Jane); // storing account in database as an array
        user Arthur = new user("IPlayRdr2", 00003, "Arthur"); // making user account
        db.storeUser(Arthur); // storing account in database as an array
        user Shawn = new admin("whyareyougay", 00004, "Shawn"); // making admin account
        db.storeUser(Shawn); // storing account in database as an array

        Post janice = new Post("Cloud geoengineering could push heatwaves from US to Europe",
                "Oh the cloud is going north blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah",
                "What is janice doing?\n1. Saving the world\n2. Saving the planet\n3. Saving the trees",
                "what does janice want?\n1. The world to be saved\n2. the planet to be saved\n3. the trees to be alive",
                1, 2); // making an article
        db.storePost(janice); // storing article in database as an array

        Post jean = new Post("qw",
                "Oh the cloud is going north blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah blah",
                "What is janice doing?\n1. Saving the world\n2. Saving the planet\n3. Saving the trees",
                "what does janice want?\n1. The world to be saved\n2. the planet to be saved\n3. the trees to be alive",
                1, 2); // making an article
        db.storePost(jean); // storing article in database as an array

        boolean temp = true;
        boolean temp2 = false;
        boolean isAccntExist = false;
        user userAccnt = null;
        boolean fs = true;

        while (fs) {
            dp.printFirstDisplay();
            int lor = s.nextInt();
            while (lor < 1 || lor > 2) {
                System.out.print("Invalid number entered, please reenter: ");
                lor = s.nextInt();
            }
            if (lor == 1) {
                fs = false;
                while (temp) { // activates the portal
                    dp.printLogin();
                    System.out.print("Enter your ID: ");
                    int studentID = s.nextInt(); // user enters id

                    for (int i = 0; i < db.getUserList().length; i++) {
                        if (studentID == db.getUser(i).getID()) {
                            userAccnt = db.getUser(i); // checks if the account exists by using id that was entered
                            isAccntExist = true;
                            break;
                        }
                    }
                    if (isAccntExist) { // if the account exists
                        temp2 = true;
                        while (temp2) {
                            s.nextLine();
                            System.out.print("Please Enter Password(Cap sensitive): ");
                            String password = s.nextLine(); // prompts user to enter their password
                            if (userAccnt.getPass().equals(password)) { // checks if password is valid
                                System.out.println("You have logged in succesfully!"); // lets user know that they're
                                                                                       // now
                                                                                       // signed
                                                                                       // in
                                temp = false;
                                temp2 = false;
                                boolean temp3, temp4;
                                temp3 = true;

                                while (temp3) {
                                    if (userAccnt instanceof admin) { // if account is an admin account
                                        dp.adminMenu(); // displays the admin menu
                                        int option = s.nextInt();

                                        switch (option) {
                                            case 1:
                                                // create
                                                post.addPost(db);
                                                break;
                                            case 2:
                                                // view
                                                dp.printPosts(db.getPostArray()); // prints the list of posts/articles
                                                int choose = s.nextInt();
                                                if (choose != 0) {
                                                    while (choose > db.getPostArray().length || choose < 1) {
                                                        System.out.print("Invalid number entered! Reenter: "); // error
                                                                                                               // check
                                                                                                               // for
                                                                                                               // invalid
                                                                                                               // number
                                                        choose = s.nextInt();
                                                    }
                                                    choose -= 1;
                                                    dp.viewPost(db.getPostAt(choose)); // prints the post selected
                                                } else {
                                                    System.out.println("Back to menu.");
                                                }
                                                break;
                                            case 3:
                                                // edit
                                                dp.printPosts(db.getPostArray()); // prints the list of posts/articles
                                                System.out.print("Enter post to edit: ");
                                                choose = s.nextInt();
                                                if (choose != 0) {
                                                    while (choose > db.getPostArray().length || choose < 1) {
                                                        System.out.print("Invalid number entered! Reenter: "); // error
                                                                                                               // check
                                                                                                               // for
                                                                                                               // invalid
                                                                                                               // number
                                                        choose = s.nextInt();
                                                    }
                                                    choose -= 1;
                                                    post.editPost(db, choose);
                                                } else {
                                                    System.out.println("Back to menu.");
                                                }
                                                break;
                                            case 4:
                                                // delete
                                                dp.printPosts(db.getPostArray()); // prints the list of posts/articles
                                                System.out.print("Enter post to delete: ");
                                                choose = s.nextInt();
                                                if (choose != 0) {
                                                    while (choose > db.getPostArray().length || choose < 1) {
                                                        System.out.print("Invalid number entered! Reenter: "); // error
                                                                                                               // check
                                                                                                               // for
                                                                                                               // invalid
                                                                                                               // number
                                                        choose = s.nextInt();
                                                    }
                                                    choose -= 1;
                                                    post.deletePost(db, choose);
                                                } else {
                                                    System.out.println("Back to menu.");
                                                }
                                                break;
                                            case 0:
                                                // log out
                                                System.out.println("Logged Out.");
                                                temp3 = false;
                                                temp = true;
                                                break;
                                            default:
                                                // invalid option
                                                System.out.println("Unknown number!");
                                                temp3 = true; // error check for invalid number
                                                break;
                                        }
                                    } else { // if account is a normal user
                                        dp.printUserMenu();
                                        int userMenu = s.nextInt();
                                        while (userMenu < 0 || userMenu > 3) {
                                            System.out.print("Invalid number entered, please try again!: ");
                                            userMenu = s.nextInt();
                                        }
                                        if (userMenu == 1) {
                                            dp.printPosts(db.getPostArray()); // prints post in a list
                                            int selection = s.nextInt(); // gets the post that the user wants to
                                                                         // read/see
                                            while (selection < 1 || selection > db.getPostArray().length) { // checks if
                                                                                                            // the
                                                                                                            // selection
                                                                                                            // is
                                                                                                            // valid,
                                                                                                            // if not it
                                                                                                            // will
                                                                                                            // activate
                                                System.out.print("Invalid post entered, please reenter: ");
                                                selection = s.nextInt();
                                            }
                                            selection -= 1;
                                            temp = true;
                                            while (temp) {
                                                dp.viewPost(db.getPostAt(selection)); // prints the post that was
                                                                                      // selected
                                                                                      // by
                                                                                      // the
                                                                                      // user
                                                System.out.print("Attempt quiz? (Enter 1 to attempt, 0 to go back): "); // asks
                                                                                                                        // if
                                                                                                                        // user
                                                                                                                        // wants
                                                                                                                        // to
                                                                                                                        // attempt
                                                                                                                        // quiz
                                                                                                                        // or
                                                                                                                        // not
                                                int attemptQuiz = s.nextInt();
                                                while (attemptQuiz < 0 || attemptQuiz > 1) { // checks if entered number
                                                                                             // is
                                                                                             // valid
                                                    System.out.print("Invalid number, please reenter: ");
                                                    attemptQuiz = s.nextInt();
                                                }
                                                if (attemptQuiz == 0) { // if user doesn't want to attempt quiz it will
                                                                        // go
                                                                        // back
                                                                        // to
                                                                        // the main menu(printing post list)
                                                    temp = false;
                                                    temp3 = true;
                                                } else if (attemptQuiz == 1) { // if user attempts quiz, it enters into
                                                                               // this
                                                    dp.attemptQuiz(db.getPostAt(selection), 0); // gets the first
                                                                                                // question
                                                    int QuizAns = s.nextInt();
                                                    while (QuizAns < 1 || QuizAns > 3) { // checks if number entered is
                                                                                         // valid
                                                        System.out.print("Invalid answer entered, please reenter: ");
                                                        QuizAns = s.nextInt();
                                                    }
                                                    db.storeAns(QuizAns, selection, 0); // stores the answer given by
                                                                                        // user,
                                                                                        // go
                                                                                        // look
                                                                                        // at the method in database to
                                                                                        // know
                                                                                        // more
                                                    dp.attemptQuiz(db.getPostAt(selection), 1); // moves on to the 2nd
                                                                                                // question
                                                    QuizAns = s.nextInt(); // user's answer is entered here
                                                    while (QuizAns < 1 || QuizAns > 3) { // checks if answer is valid
                                                        System.out.print("Invalid answer entered, please reenter: ");
                                                        QuizAns = s.nextInt();
                                                    }
                                                    db.storeAns(QuizAns, selection, 1); // stores the answer given by
                                                                                        // user
                                                    db.getPostAt(selection).overallMarks(); // prints out the total
                                                                                            // marks of
                                                                                            // the
                                                                                            // user that attempted the
                                                                                            // quiz
                                                    System.out.print("If you'd like to continue press 1: "); // asks if
                                                                                                             // user
                                                                                                             // wants
                                                                                                             // to
                                                                                                             // continue
                                                                                                             // to
                                                                                                             // the
                                                                                                             // main
                                                                                                             // menu
                                                    int Continue = s.nextInt();
                                                    while (Continue != 1) { // if it is not valid, it will ask user to
                                                                            // enter
                                                                            // again
                                                        System.out.print("Invalid number! Please reenter: ");
                                                        Continue = s.nextInt();
                                                    }
                                                    if (Continue == 1) { // if user continues, the following occurs,
                                                                         // bringing
                                                                         // the
                                                                         // user back to the main menu
                                                        temp = false;
                                                        temp3 = true;
                                                    }
                                                }
                                            }
                                        } else if (userMenu == 2) {
                                            System.out.print("Enter the word you're searching for: ");
                                            s.nextLine();
                                            String search = s.nextLine();
                                            Post[] searches = sb.searchReturn(db.getPostArray(), search);
                                            if (searches != null) {
                                                dp.printPosts(searches);
                                                System.out.print("Enter selection: ");
                                                int selection = s.nextInt();
                                                while (selection < 1 || selection > db.getPostArray().length) {
                                                    System.out.print("Invalid post entered, please reenter: ");
                                                    selection = s.nextInt();
                                                }
                                                selection -= 1;
                                                temp = true;
                                                while (temp) {
                                                    dp.viewPost(db.getPostAt(selection));
                                                    System.out.print(
                                                            "Attempt quiz? (Enter 1 to attempt, 0 to go back): ");
                                                    int attemptQuiz = s.nextInt();
                                                    while (attemptQuiz < 0 || attemptQuiz > 1) {
                                                        System.out.print("Invalid number, please reenter: ");
                                                        attemptQuiz = s.nextInt();
                                                    }
                                                    if (attemptQuiz == 0) {
                                                        temp = false;
                                                        temp3 = true;
                                                    } else if (attemptQuiz == 1) {
                                                        dp.attemptQuiz(db.getPostAt(selection), 0);
                                                        int QuizAns = s.nextInt();
                                                        while (QuizAns < 1 || QuizAns > 3) {
                                                            System.out
                                                                    .print("Invalid answer entered, please reenter: ");
                                                            QuizAns = s.nextInt();
                                                        }
                                                        db.storeAns(QuizAns, selection, 0);
                                                        dp.attemptQuiz(db.getPostAt(selection), 1);
                                                        QuizAns = s.nextInt(); // user's answer is entered here
                                                        while (QuizAns < 1 || QuizAns > 3) { // checks if answer is
                                                                                             // valid
                                                            System.out
                                                                    .print("Invalid answer entered, please reenter: ");
                                                            QuizAns = s.nextInt();
                                                        }
                                                        db.storeAns(QuizAns, selection, 1);
                                                        db.getPostAt(selection).overallMarks();
                                                        System.out.print("If you'd like to continue press 1: ");
                                                        int Continue = s.nextInt();
                                                        while (Continue != 1) {
                                                            System.out.print("Invalid number! Please reenter: ");
                                                            Continue = s.nextInt();
                                                        }
                                                        if (Continue == 1) {
                                                            temp = false;
                                                            temp3 = true;
                                                        }
                                                    }
                                                }
                                            } else {
                                                System.out.println("No posts found");
                                                temp3 = true;
                                            }
                                        } else if (userMenu == 3) {
                                            TaskPage taskPage = new TaskPage();
                                            taskPage.TaskMenu();
                                        } else {
                                            temp3 = false;
                                            temp2 = false;
                                            isAccntExist = false;
                                            userAccnt = null;
                                            fs = true;
                                        }
                                    }

                                }
                            } else {
                                System.out.println("Password in invalid!"); // invalid password check
                                System.out.println("Please Reenter password");
                            }
                        }
                    } else {
                        System.out.println("The ID you have entered, does not exist!"); // if the ID does not exist in
                                                                                        // the
                                                                                        // database;
                        System.out.println("Please try again.");
                    }
                }
            } else {
                fs = false;
                dp.registerDisplay(currId);
                s.nextLine();
                String pword = s.nextLine();
                System.out.print("Please reenter your password: ");
                String reenterpword = s.nextLine();
                System.out.print("Lastly, please enter your name: ");
                String eName = s.nextLine();
                if (pword.equals(reenterpword)) {
                    user ruser = new user(pword, currId, eName);
                    db.storeUser(ruser);
                    currId++;
                    fs = true;
                } else {
                    System.out.println("Passwords are not the same!");
                    fs = true;
                }
            }
        }
    }
}