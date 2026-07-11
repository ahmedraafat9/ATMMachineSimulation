//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner scanner = new Scanner(System.in);

    final int correctPIN = 1234;
    double balance = 2500.75;

    int userEnteredPin;
    int attempts = 0;
    boolean logIn = false;

    while (attempts <3){
        System.out.println("Enter the 4 digit pin: ");
        userEnteredPin = scanner.nextInt();

        if (userEnteredPin == correctPIN){
            System.out.println("You have successfully logged in!");
            logIn = true;
            break;
        }else {
            attempts++;
            if (attempts<3){
                System.out.println("Incorrect PIN, You have "+ (3 - attempts)+" attempts left.");
            }
        }

    }

    if (!logIn){
        System.out.println("Your account has been locked.");
        scanner.close();
        return;
    }


    int choice;
    do {
        System.out.println("\n------------------- ATM -------------------");
        System.out.println("1. CHECK BALANCE");
        System.out.println("2. DEPOSIT");
        System.out.println("3. WITHDRAW");
        System.out.println("4. SHOW ACCOUNT STATUS");
        System.out.println("5. EXIT");
        System.out.println("-----------------------------------------------");

        System.out.println("What would you like to do?");
        choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("your current balance is: " + balance);
                break;

            case 2:
                System.out.println("Enter the deposit amount: ");
                double deposit = scanner.nextDouble();

                if(deposit > 0){
                    balance += deposit;
                    System.out.println("successfully deposited. Your new balance is: " + balance);
                }else {
                    System.out.println("Invalid deposit amount");
                }
                break;
            case 3:
                System.out.println("Enter the withdraw amount: ");
                double withdraw = scanner.nextDouble();

                if(withdraw <= 0){
                    System.out.println("Invalid withdraw amount");
                }else if (withdraw > balance){
                    System.out.println("Insufficient balance to withdraw");
                }else {
                    balance -= withdraw;
                    System.out.println("successfully withdraw. Your new balance is: " + balance);
                }
                break;
            case 4:
                System.out.println("Account status: ");

                if(balance >= 5000){
                    System.out.println("VIP Customer");
                } else if (balance >= 1000) {
                    System.out.println("Regular Customer");
                }else {
                    System.out.println("Low Balance");
                }
                break;
            case 5:
                System.out.println("Thank you for using our ATM.");
                break;


            default:
                System.out.println("Invalid choice");
        }
    }
    while (choice!= 5);

    scanner.close();

}
