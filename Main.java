import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login login = new Login();

        System.out.print("Enter first name: ");
        login.setFirstName(input.nextLine());

        System.out.print("Enter last name: ");
        login.setLastName(input.nextLine());

        System.out.print("Enter username: ");
        login.setUserName(input.nextLine());
        System.out.println(login.checkUserNameMessage());

        System.out.print("Enter password: ");
        login.setPassword(input.nextLine());
        System.out.println(login.checkPasswordMessage());

        System.out.print("Enter cell phone number: ");
        login.setCellPhoneNumber(input.nextLine());
        System.out.println(login.checkCellPhoneNumberMessage());

        System.out.println(login.registerUser());

        System.out.println();
        System.out.println("Login");

        System.out.print("Enter username again: ");
        String enteredUserName = input.nextLine();

        System.out.print("Enter password again: ");
        String enteredPassword = input.nextLine();

        System.out.println(login.returnLoginStatus(enteredUserName, enteredPassword));
        input.close();
    }
}
