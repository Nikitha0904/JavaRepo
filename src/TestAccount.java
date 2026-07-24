public class TestAccount {


    public static void main() {
        Account myAccount = new Account();
//        myAccount.setBalance(10000);
//        myAccount.setName("Nikitha");

        System.out.println(myAccount.getBalance() + " " + myAccount.getName());

        myAccount.addInterest();
        System.out.println(myAccount.getBalance() + " " + myAccount.getName());




    }
}
