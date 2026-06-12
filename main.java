
import java.util.Scanner;
public class main {
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args){
        double balance = 0;
        boolean IsRunning = true;
        int choice;

        while(IsRunning){
            System.out.println("1. Show Balance: ");
            System.out.println("2. Deposit: ");
            System.out.println("3. Withdraw: ");
            System.out.println("4. Interests calculator");
            System.out.println("5. Exit: ");

            choice = scan.nextInt();

            switch(choice) {
                case 1: System.out.print("Your balance: ");
                    adaw.showBalance(balance);
                    break;
                case 2: balance += adaw.deposit();
                    break;
                case 3: balance -= adaw.withdraw(balance);
                    break;
                case 4: System.out.printf("$%.2f\n", adaw.interests());
                    System.out.println("Calculated!!!");
                    break;
                case 5: System.out.println("Thanks for using me)))");
                    IsRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}