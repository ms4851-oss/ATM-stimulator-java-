import java.util.Scanner;

public class ATM {
    private User user;
    private Scanner sc = new Scanner(System.in);

    public ATM(User user) {
        this.user = user;
    }

    public void start() {
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (!user.validatePin(pin)) {
            System.out.println("❌ Invalid PIN!");
            return;
        }

        while (true) {
            System.out.println("\nWelcome " + user.getName());
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("💰 Balance: ₹" + user.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    user.deposit(dep);
                    System.out.println("✅ Deposited Successfully!");
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double amt = sc.nextDouble();
                    if (user.withdraw(amt))
                        System.out.println("✅ Withdrawn Successfully!");
                    else
                        System.out.println("❌ Insufficient Balance!");
                    break;
                case 4:
                    System.out.println("Thank you for using our ATM!");
                    return;
                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
