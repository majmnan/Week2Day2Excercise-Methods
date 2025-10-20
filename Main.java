import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            //display menu of questions
            System.out.print("1- smallest of three numbers.\n" +
                    "2- Sign checker.\n" +
                    "3- Password checker.\n" +
                    "**else** to exit.\n" +
                    "Choose the question from above: ");

            //go to question depending on the input
            switch (in.nextInt()) {
                //Question1 case:-------------------------------------------------------------------------------------
                case 1 -> {
                    System.out.print("Enter first number: ");
                    int n1 = in.nextInt();
                    System.out.print("Enter second number: ");
                    int n2 = in.nextInt();
                    System.out.print("Enter third number: ");
                    int n3 = in.nextInt();
                    System.out.println("The smallest number is: " + smallestOfThree(n1, n2, n3));
                }

                //Question2 case -------------------------------------------------------------------------------------
                case 2 -> {
                    System.out.print("Enter a number to check its sign: ");
                    signChecker(in.nextInt());
                }

                //Question3 case -------------------------------------------------------------------------------------
                case 3 -> {
                    System.out.println("Conditions of password:\n" +
                            "-must have at least 8 characters.\n" +
                            "-must contains only letters and digits.\n" +
                            "-must contain at least two digits.");
                    System.out.print("Enter a password to check validity: ");
                    in.nextLine();
                    passwordChecker(in.nextLine());
                }

                //Exit case ------------------------------------------------------------------------------------------
                default -> {
                    System.out.println("Goodbye!");
                    System.exit(0);
                }
            }//Switch end
            System.out.println("=========================================================================");
        }//While loop end
    }//main function end


    public static double smallestOfThree(int n1, int n2, int n3){
        int min = n1;
        if(n2 < min)
            min = n2;
        if(n3 < min)
            min = n3;
        return min;
    }

    public static void signChecker(int n){
        if(n>0){
            System.out.println(n + " is positive");
        }
        else if (n == 0){
            System.out.println(n + " is zero");
        }
        else {
            System.out.println(n + " is negative");
        }
    }

    public static void passwordChecker(String password){
        //check conditions
        boolean isValid = true;
        boolean onlyLettersDgits = true;
        int digitsCounter = 0;
        for(char c : password.toCharArray()){
            if(!(Character.isDigit(c) || Character.isLetter(c))){
                onlyLettersDgits = false;
            } else if(Character.isDigit(c)){
                digitsCounter ++;
            }
        }

        //display not followed conditions
        if(password.length()<8) {
            System.out.println("**Password is too short, should be at least 8 chars.");
            isValid = false;
        }
        if(!onlyLettersDgits){
            System.out.println("**The password should contains only letters and digits.");
            isValid = false;
        }
        if(digitsCounter < 2){
            System.out.println("**The password should contains at least two digits.");
            isValid = false;
        }

        //print if valid
        if(isValid){
            System.out.println("Congrats! your password is valid.");
        }
    }
}