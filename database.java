import java.util.ArrayList;

/**
 *
 * @author tripl
 */
public class database {
    private ArrayList<user> users = new ArrayList<>();
    private ArrayList<Post> posts = new ArrayList<>();

    public void storeUser(user newUser) {
        users.add(newUser); // stores user in users array
    }

    public user getUser(int i) {
        return users.get(i); // returns the user using an index number
    }

    public user[] getUserList() {
        user[] userList = new user[users.size()];
        for (int i = 0; i < users.size(); i++) {
            userList[i] = users.get(i);
        }
        return userList; // returns the list of users
    }

    public void storePost(Post newPost) {
        posts.add(newPost); // stores the posts in the array
    }

    public Post getPostAt(int i) {
        return posts.get(i); // returns the post using an index number
    }

    public Post[] getPostArray() {
        Post[] postArray = new Post[posts.size()];
        for (int i = 0; i < posts.size(); i++) {
            postArray[i] = posts.get(i);
        }
        return postArray; // returns the array of posts
    }

    public void storeAns(int newAns, int postNum, int qNum) {
        if (qNum == 0) {
            posts.get(postNum).storeUserAns1(newAns); // stores the user's answer for Q1 in the post
        } else if (qNum == 1) {
            posts.get(postNum).storeUserAns2(newAns); // stores the user's answer for Q2 in the post
        }
    }

    public void updatePost(int index, Post updatedPost) {
        posts.set(index, updatedPost); // updates the post at a specific index
    }

    public void deletePost(int index) {
        posts.remove(index); // removes the post at a specific index
    }
}