package loginandregister;

public class login {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellphone;

    // ================== CONSTRUCTORS ==================
    public login(String firstName, String lastName, String username, String password, String cellphone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellphone = cellphone;
    }

    public login() {
        this.firstName = "";
        this.lastName = "";
        this.username = "";
        this.password = "";
        this.cellphone = "";
    }

    // ================== GETTERS ==================
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getCellphone() {
        return cellphone;
    }

    // ================== SETTERS ==================
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setCellphone(String cellphone) {
        this.cellphone = cellphone;
    }

    // ================== VALIDATION METHODS ==================
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*\\d.*") &&
               password.matches(".*[@#$%^&+=!].*");
    }

    public boolean checkCellPhoneNumber() {
        // South Africa: must start with +27 and then 9 digits max
        return cellphone.startsWith("+27") && cellphone.length() == 12 && cellphone.matches("\\+27\\d{9}");
    }

    // ================== REGISTRATION ==================
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted";
        }
        if (!checkCellPhoneNumber()) {
            return "Cellphone number incorrectly formatted";
        }
        return "User registered successfully!";
    }

    // ================== LOGIN ==================
    public boolean loginUser(String enteredUser, String enteredPass) {
        return enteredUser.equals(username) && enteredPass.equals(password);
    }

    public String returnLoginStatus(String enteredUser, String enteredPass) {
        if (loginUser(enteredUser, enteredPass)) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you";
        } else {
            return "Username or password incorrect, please try again";
        }
    }

    // ================== TOSTRING ==================
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
