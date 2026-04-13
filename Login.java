public class Login {

    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;

    public Login() {
    }

    public Login(String firstName, String lastName, String username, String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setUserName(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setCellPhoneNumber(String cellPhoneNumber) {
        this.cellPhoneNumber = cellPhoneNumber;
    }

    public boolean checkUserName() {
        if (username == null) {
            return false;
        }

        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasCapitalLetter = false;
        boolean hasNumber = false;
        boolean hasSpecialCharacter = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasCapitalLetter = true;
            } else if (Character.isDigit(ch)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(ch)) {
                hasSpecialCharacter = true;
            }
        }

        return hasCapitalLetter && hasNumber && hasSpecialCharacter;
    }

    public boolean checkCellPhoneNumber() {
        if (cellPhoneNumber == null) {
            return false;
        }

        // Reference used for regex:
        // https://docs.oracle.com/javase/8/docs/api/java/util/regex/Pattern.html
        return cellPhoneNumber.matches("^(?:\\+?\\d{1,3})\\d{1,10}$");
    }

    public String checkUserNameMessage() {
        if (checkUserName()) {
            return "Username successfully captured.";
        }

        return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
    }

    public String checkPasswordMessage() {
        if (checkPasswordComplexity()) {
            return "Password successfully captured.";
        }

        return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
    }

    public String checkCellPhoneNumberMessage() {
        if (checkCellPhoneNumber()) {
            return "Cell number successfully captured.";
        }

        return "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
    }

    public String registerUser() {
        if (!checkUserName()) {
            return checkUserNameMessage();
        }

        if (!checkPasswordComplexity()) {
            return checkPasswordMessage();
        }

        if (!checkCellPhoneNumber()) {
            return checkCellPhoneNumberMessage();
        }

        return "User has been registered successfully.";
    }

    public boolean loginUser(String enteredUserName, String enteredPassword) {
        return username != null
                && password != null
                && username.equals(enteredUserName)
                && password.equals(enteredPassword);
    }

    public String returnLoginStatus(String enteredUserName, String enteredPassword) {
        if (loginUser(enteredUserName, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        }

        return "Username or password incorrect, please try again.";
    }
}
