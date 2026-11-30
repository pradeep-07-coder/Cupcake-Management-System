package Model;

public class Cashier extends User {

    public Cashier(String username, String password) {
        super(username, password);
    }

    public Cashier(int id, String username, String password) {
        super(id, username, password);
    }

    public Cashier(int id, String username, String password, String role) {
        super(id, username, password);
        role = "Cashier";
    }

    public String getRole() {
        return "Cashier";
    }

}
