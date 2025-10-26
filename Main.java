public class Main {
    public static void main(String[] args) {
        User user = new User("Shalini", 1234, 5000.0);
        ATM atm = new ATM(user);
        atm.start();
    }
}
