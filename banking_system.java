import java.util.Scanner;

public class banking_system {
    static String username = "home";
    static String password = "123";
    static double c_balance = 5000.00;

    public void deposit(double d) {
        c_balance = c_balance+d;
        System.out.println("Balance: " + c_balance);
    }
    
    public void withdraw(double w) {
        if (w > c_balance) {
            System.out.println("Insufficient money");
            return;
        }
        c_balance -= w;
        System.out.println("Balance: " + c_balance);
    }
    

    public void miniStatement() {
        System.out.println("======ATM======");
        System.out.println("User name: " + username);
        System.out.println("Balance: " + c_balance);
        System.out.println("Thanks for visiting");
        System.out.println("================");
    }

    public void menu() {
        System.out.println("1. Deposit\n2. Withdraw\n3. Mini statement\n4. Exit");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter username: home  password: 123");
        System.out.print("Enter username: ");
        String c_name = scanner.nextLine();
        if(!c_name.equals(username)){
            System.out.println("Invalid Username!");
            scanner.close();
            return;
            
        }
        System.out.print("Enter password: ");
        String c_pass = scanner.nextLine();
        if(!c_pass.equals(password)){
            System.out.println("Invalid Password!");
            scanner.close();
            return;
        }
        System.out.println("your current balance is: "+c_balance);
        if (!username.equals(c_name) || !password.equals(c_pass)) {
            System.out.println("Wrong password!!!\nExiting...");
            System.exit(0);
        }

        banking_system atm = new banking_system();

        while (true) {
            atm.menu();
            System.out.print("Enter your choice: ");
            int ch = scanner.nextInt();
            switch (ch) {
                case 1:
                    System.out.print("Enter the amount: ");
                    double d = scanner.nextDouble();
                    atm.deposit(d);
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: ");
                    double w = scanner.nextDouble();
                    atm.withdraw(w);
                    break;
                case 3:
                    atm.miniStatement();
                    break;
                case 4:
                System.out.println("Thanks for visiting us 😊");
                    System.exit(0);
                default:
                    System.out.println("Wrong choice");
            }
        }
    }
}





