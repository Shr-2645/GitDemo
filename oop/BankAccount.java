package oop;

public class BankAccount {
    //Properties/Attributes
    String accountNumber;
    String accountHolderName;
    String bankName;
    String branch;
    Double amount;
    String type;
    Boolean isActive;

    //Below Default constructor will call this function:
    public BankAccount() {}

    //compiler le thapauxa kun call garne vanera, hamle 2 ota variable pathayo vane tala ko linxa but 4 ota pathayo vane tala ko call garxa
    public BankAccount(String accNumber, String accHolderName) {
        this.accountNumber = accNumber;
        this.accountHolderName = accHolderName;
    }

    // suppose dui ota nai xa function ma vane datatype herera thapauxa
    public BankAccount(String accNumber, Double amt) {
        this.accountNumber = accNumber;
        this.amount = amt;
    }

    BankAccount acc = new BankAccount("asfd", "asfd");

    // Below Parametrized constructor will call this function:
    public BankAccount(String bName, String fullName, Double amt, String type) {
        this.bankName = bName;
        this.accountHolderName = fullName;
        this.amount = amt;
        this.type = type;

    }

    public void createNewAccount() {}

    public void closeAccount() {
        this.isActive = false;
    }

    public void deposit(double amt) {
        this.amount += amt;
    }
    public void withdraw(Double amt) {
        if(amt > this.amount) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Please collect money");
            this.amount -= amt;
        }
    }
    public void fundTransfer() {}

    public static void main(String[] args) {
        //Parameterized constructor
        BankAccount bishalAccount = new BankAccount("Chase Bank","Bishal Shrestha",5000d,"Saving");
        System.out.println(bishalAccount.bankName);
        System.out.println(bishalAccount.accountHolderName);
        System.out.println("Before deposit "+bishalAccount.amount);
        bishalAccount.deposit(2000d);
        System.out.println("After deposit "+bishalAccount.amount);
        System.out.println(bishalAccount.type);
        bishalAccount.withdraw(6000d);
        System.out.println("After withdraw "+bishalAccount.amount);

        BankAccount benajilAccount = new BankAccount("TD Bank","Benajil Rai",7205.3d,"Checking");
        System.out.println(benajilAccount.bankName);
        System.out.println(benajilAccount.accountHolderName);
        System.out.println(benajilAccount.amount);
        System.out.println(benajilAccount.type);


        //Default constructor
      /* BankAccount bishalAccount = new BankAccount();
        bishalAccount.bankName = "Bank of America";
        bishalAccount.accountHolderName = "Bishal Shrestha";
        bishalAccount.amount = 5000d;
        System.err.println(bishalAccount.amount);*/
    }

}
