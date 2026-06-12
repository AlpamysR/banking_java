import java.util.Scanner;
class adaw {
    static Scanner scan = new Scanner(System.in);
    static void showBalance(double balance){
        System.out.printf("$%.2f", balance);
        System.out.println("");
    }
    static double deposit(){
        double amount;
        System.out.print("Amount for Deposit: ");
        amount = scan.nextDouble();
        if(amount<0){
            System.out.println("Amount cannot be negative!");
            return 0;
        }
        else{
            return amount;
        }
    }
    static double withdraw(double balance){
        double amount;
        System.out.print("Amount to withdraw: ");
        amount = scan.nextDouble();
        if(amount<0 || amount>balance){
            System.out.println("Unreal!");
            return 0;
        }
        else{
            return amount;
        }
    }
    static double interests(double balance){
        
    }
}