import java.util.Scanner;
public class GetUserName {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String userName = SafeInput.getNonZeroLenString(in, "Enter your username");
        System.out.println("Your user name is: " + userName);
    }
}
