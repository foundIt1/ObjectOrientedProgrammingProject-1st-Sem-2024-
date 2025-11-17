public class searchbar {
    Post[] searchReturn;

    public searchbar() {
    }

    public Post[] searchReturn(Post[] posts, String keyword) {
        this.searchReturn = null;
        for (int i = 0; i < posts.length; i++) {
            String title = posts[i].getTitle();
            String[] words = title.split(" ");
            for (int j = 0; j < words.length; j++) {
                if (words[j].equalsIgnoreCase(keyword)) {
                    if (this.searchReturn == null) {
                        this.searchReturn = new Post[1];
                        this.searchReturn[0] = posts[i];
                    } else {
                        Post[] tempArray = new Post[this.searchReturn.length + 1];
                        for (int x = 0; x < this.searchReturn.length; x++) {
                            tempArray[x] = this.searchReturn[x];
                        }
                        tempArray[this.searchReturn.length] = posts[i];
                        this.searchReturn = tempArray;
                    }
                }
            }
        }
        return this.searchReturn;
    }
}
