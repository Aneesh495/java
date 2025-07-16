//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
private String username;
private int pin:
        private double balance;
public User (Stirng username, String pin, double balance)
        {
            this.username = username;
            this.pin = pin;
            this.balacne = balance;
        }
        public boolean validatePin(String inputPin) {
    return this.pin.equals(inputPin);
        }
        public String getUsername() {
    return this.username;

    public void changePin(String oldPin, String newPin) {
        if(validatePin(oldPin)) {
            this.pin = newPin;
            System.out.println("Pin was changed.");
        } else {
            System.out.println("Old pin is incorrect")
        }
            }
            public void viewAccountDetails() {
        System.out.println("Username: " + this.username);
        System.out.println("Balance : " + this.balance);
        System.out.println("PIN : " + this.pin);
            }
            public double getBalance() {
        return this.balance;
            }
            public void deposit(double amount) {
        if(amount< 0)
        {
            System.out.println("Invalid amount");
        } else {
            balance += amount;
            System.out.println("Successfully deposited " + amount);
        }
            }
            public boolean withdraw(double amount) {
        if(amount > 0 && amount <= this.balance) {
            balance -= amount;
            System.out.println("successfully withdrew " + amount);
            return true;
        }
            }
        }
    }
}