public class TestAccount2 {
    public static void main() {

        Account[] accounts = new Account[5];
        accounts[0] = new Account("Ram", 20000);
        accounts[1] = new Account("Sita", 30000);
        accounts[2] = new Account("Shyam", 40000);
        accounts[3] = new Account("Lata", 50000);
        accounts[4]= new Account("Sneha", 60000);
//        System.out.println(myAccount1.getBalance() + " " + myAccount1.getName());

//        Account.setInterestRate(2);
//        myAccount1.addInterest();
//        System.out.println(myAccount1.getBalance() + " " + myAccount1.getName());
//        myAccount1.withdraw(30000);
//        System.out.println(myAccount1.getBalance() + " " + myAccount1.getName());
//        myAccount1.withdraw(15000);
//        System.out.println(myAccount1.getBalance() + " " + myAccount1.getName());

        for (int i = 0; i < accounts.length; i++) {
            System.out.println("Account: " + accounts[i]);
            accounts[i].addInterest();
            System.out.println("Balance after interest: " + accounts[i].getBalance());
            System.out.println();
        }

        System.out.println(accounts[2].equals(accounts[3]) ? "account 2 and 3 are equal" : "account 2 and 3 are not equal");
        System.out.println(accounts[2].equals(accounts[4]) ? "account 2 and 4 are equal" : "account 2 and 4 are not equal");



    }
}
