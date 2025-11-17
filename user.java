public class user {
   String password;
   int accntID;
   String name;

   public user(String password, int accntID, String name) {
      this.password = password;
      this.accntID = accntID;
      this.name = name;
   }

   public void chgPass(String password) {
      this.password = password;
   }

   public String getPass() {
      return this.password;
   }

   public int getID() {
      return this.accntID;
   }
}