package labs.lab1;
/**
 * Implement a bank account class, and make all test cases pass
 * You could supply necessary methods to make test cases pass
 *
 * the balance is always an integer
 *
 * 1. The initial balance of a new bank account is a fixed number: 200
 *
 * 2. When a new BankAccount is created, customer's first and last name must be
 supplied;
 *
 * 3. All bank accounts share the same ID, which is "DEH12345"
 *
 * 4. When we invoke "getFullName" method on a BankAccount object, we can get the
 bank account's owner's full name
 *
 * 5. we can deposit an amount of money into the bank account
 *
 * 6. We can retrieve an amount of money from the bank account
 * If the balance is not enough, return false and do nothing to the balance;
 * If there is enough money in the account, return true, and process the
 transaction
 *
 * 7. when getSummary method is invoked, we get a summary of the bank account,
 * The output is similar to this: "This account is for: Hang Du, they still have
 300 in their bank account."
 *
 * 8. when generateInterest method is invoked, we applied a specific interest rate
 to the bank account
 * interest rate can be a value with fractional part
 * round the generated interest to the closest integer
 * For example, when we apply an 5.23% interest rate to an account with 100 in
 balance
 * The balance value is 105 (0.23 is rounded out)
 *
 */

public class BankAccount{
    private static final String ID = "DEH12345";
    private String Firstname;
    private String Lastname;
    private int balance;

    public BankAccount(String FirstName, String Lastname) {
        this.FirstName = FirstName;
        this.Lastname = Lastname;
        this.funds = 200; // Default balance is set to 200
    }

    public static String fetchAccountID() {
        return ID;
    }

    public String GetFullName() {
        return Lastname + " " + Lastname;
    }

    public int checkBalance() {
        return funds;
    }

    public void Deposit(int amount) {
        if (amount > 0) {
            funds += amount;
        }
    }

    public boolean Retrieve(int amount) {
        if (amount <= funds && amount > 0) {
            funds -= amount;
            return true;
        }
        return false;
    }

    public String getSummary() {
        return "This account is for: " + obtainFullName() + ", they still have " + funds + " in their bank account.";
    }

    public void generateInterest(double ratePercentage) {
        double interest = (funds * ratePercentage) / 100;
        funds += Math.round(interest);
    }
}