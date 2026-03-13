import java.util.Scanner;
public class CheckOut {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double price = 0.00;
        boolean done = false;
        do{
            price = price + SafeInput.getRangedDouble(in, "Enter the item price", 0.5, 10);
            done = !SafeInput.getYNConfirm(in, "Would you like to enter the price of another item?");
            System.out.printf("With the item added, your total is: $%.2f%n", price);
        }while(!done);
        System.out.printf("Your final total is: $%.2f%n", price);
    }
}
