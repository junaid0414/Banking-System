import java.util.Scanner;

public class banking_system_one {
    private static String username = "home";
    private static String password = "123";
    private static double c_balance = 5000.00;

    public void deposit(double amount) {
        c_balance += amount;
        System.out.println("Balance: " + c_balance);
    }
    
    public void withdraw(double amount) {
        if (amount > c_balance) {
            System.out.println("Insufficient balance");
            return;
        }
        c_balance -= amount;
        System.out.println("Balance: " + c_balance);
    }
    
    public void miniStatement() {
        System.out.println("====== ATM ======");
        System.out.println("User name: " + username);
        System.out.println("Balance: " + c_balance);
        System.out.println("Thanks for visiting");
        System.out.println("================");
    }

    // public void updatePassword(Scanner scanner) {
    //     System.out.println("Enter the current password: ");
    //     String currentPass = scanner.nextLine();
        
    //     if (!currentPass.equals(password)) {
    //         System.out.println("Incorrect current password. Password update failed.");
    //         return;
    //     }

    //     System.out.println("Enter the new password: ");
    //     password = scanner.nextLine();
    //     System.out.println("Password updated successfully.");
    // }

    public void updatePassword(Scanner scanner) {
        System.out.println("Enter the current password: ");
        String currentPass = scanner.nextLine();
        
        if (currentPass.equals(password)) {
            // System.out.println("Incorrect current password. Password update failed.");
            // return;
            System.out.println("Enter the new password: ");
            password = scanner.nextLine();
            System.out.println("Password updated successfully.");
        }
        else{
            return ;
        }

        
    }



    public void menu() {
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Mini statement");
        System.out.println("4. Update Password");
        System.out.println("5. Exit");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter username: home  password: 123");
        System.out.print("Enter username: ");
        String c_name = scanner.nextLine();
        if (!c_name.equals(username)) {
            System.out.println("Invalid Username!");
            scanner.close();
            return;
        }

        System.out.print("Enter password: ");
        String c_pass = scanner.nextLine();
        if (!c_pass.equals(password)) {
            System.out.println("Invalid Password!");
            scanner.close();
            return;
        }

        System.out.println("Your current balance is: " + c_balance);

        banking_system_one atm = new banking_system_one();

        while (true) {
            atm.menu();
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline left after nextInt()

            switch (choice) {
                case 1:
                    System.out.print("Enter the amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    atm.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter the amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    atm.withdraw(withdrawAmount);
                    break;
                case 3:
                    atm.miniStatement();
                    break;
                case 4:
                    atm.updatePassword(scanner);
                    break;
                case 5:
                    System.out.println("Thank you for visiting us 😊");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
