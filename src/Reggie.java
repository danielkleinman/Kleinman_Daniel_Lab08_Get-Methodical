import java.util.Scanner;
public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String SSN = SafeInput.getRegExString(in, "Enter your social security number", "^\\d{3}-\\d{2}-\\d{4}$");
        String UCID = SafeInput.getRegExString(in, "Enter your UC ID" , "^(M|m)\\d{5}$");
        String menu = SafeInput.getRegExString(in, "Enter menu choice (Open, Save, View, Quit (OSVQ))", "^[OoSsVvQq]");
    }
}
