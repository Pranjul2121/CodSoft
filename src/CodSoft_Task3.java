import java.util.Scanner;
class BankAccount{
    double balance;
    public BankAccount(double initialBalance){
        balance=initialBalance;
    }
    public void checkBalance(){
        System.out.println("Current balance:" + balance);
    }
    public void withdraw(double amount){
        if(amount>balance){
            System.out.println("Insufficient balance!");
        }
        else{
            balance-=amount;
            System.out.println("Withdraw:" + amount);
        }
    }
    public void deposit(double amount){
        balance += amount ;
        System.out.println("Deposited:" + amount);
    }
}
public class CodSoft_Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the initial balance: ");
        BankAccount b = new BankAccount(sc.nextDouble());

        int choice;
        do {
            System.out.println("\nATM Menu:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.print("Enter amount to deposit: ");
                    b.deposit(sc.nextDouble());
                }
                case 2 -> {
                    System.out.print("Enter amount to withdraw: ");
                    b.withdraw(sc.nextDouble());
                }
                case 3 -> b.checkBalance();
                case 4 -> System.out.println("Thank you for using the ATM!");
                default -> System.out.println("Invalid choice!");
            }
        }while(choice != 4);
    }
}