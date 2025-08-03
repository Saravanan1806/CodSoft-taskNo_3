import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ATM extends UserAccount{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        UserAccount user = new UserAccount();


        int accNo;
        int pin;
        int ch;
        boolean valid=false;
        boolean escape=false;

        while(!valid) {


            System.out.println("Enter Account no:");
            accNo = input.nextInt();
            System.out.println("Enter PIN:");
            pin = input.nextInt();

            if (accNo == user.accNo && pin == user.pin) {
                valid = true;
                escape=true;
            }
            else {
                System.out.println("Invalid Account No & PIN");
            }
        }

        while(escape){

            System.out.println("**************************");
            System.out.println("Choose an option:");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.println("**************************");
            ch = input.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Enter Amount to withdraw:");
                    int withdraw = input.nextInt();
                    if(withdraw>user.balance) {
                        System.out.println("Insufficient funds!");
                    }
                    else {
                        user.balance-=withdraw;
                        System.out.println("Withdraw Successful!");
                    }
                    break;
                case 2:
                    System.out.println("Enter Amount to deposit:");
                    int deposit = input.nextInt();
                    user.balance+=deposit;
                    System.out.println("Deposit Successful!");
                    break;
                case 3:
                    System.out.println("Checking Balance");
                    System.out.println("BALANCE:₹"+user.balance);
                    break;
                case 4:
                    System.out.println("Exiting");
                    escape=false;



            }


        }








    }
}