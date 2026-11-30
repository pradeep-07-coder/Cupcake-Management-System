package Model;

public class Manager extends User {

    public Manager(int id, String username, String password) {
        super(id, username, password);
    }

    public Manager(String username, String password) {
        super(username, password);
    }

    public String getRole() {
        return "Manager";
    }

}
