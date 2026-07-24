import java.util.Objects;



public class Account {

    public enum AccountType{
        CHECKING, SAVING, CREDIT_CARD
    }



    @Override
    public String toString() {
        return "Account{" +
                "balance=" + balance +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Double.compare(balance, account.balance) == 0 && Objects.equals(name, account.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(balance, name);
    }

    Account(String name, double bal){
        this.name = name;
        this.balance = bal;
    }

    Account(){
        this.name = "Nikitha";
        this.balance = 50;
    }
    static double interestRate = 1.1;
    private double balance;
    private String name;

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static double getInterestRate() {
        return interestRate;
    }

    public static void setInterestRate(double interestRate) {
        Account.interestRate = interestRate;
    }

    public void addInterest(){
        balance *= interestRate;
    }

    public boolean withdraw(double amount){
        if(balance >= amount){
            balance -= amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(){
        if(balance >= 20){
            balance -= 20;
            return true;
        }
        return false;
    }




}
