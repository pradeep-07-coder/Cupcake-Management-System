package Controller;

import Model.Cashier;
import Model.Manager;
import Model.User;
import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.JOptionPane;

public class UserController {

    public User login(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader("Cashier.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String cashierData[] = line.split(",");
                if (cashierData[1].equalsIgnoreCase(username) && cashierData[2].equals(password)) {
                    return new Cashier(username, password);
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("Manager.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String managerData[] = line.split(",");
                if (managerData[1].equalsIgnoreCase(username) && managerData[2].equals(password)) {
                    return new Manager(username, password);
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void addCashier(User c) {
        boolean success = false;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Cashier.txt", true))) {
            writer.write(c.getId() + "," + c.getUsername() + "," + c.getPassword() + "," + c.getRole());
            writer.newLine();
            success = true;

        } catch (IOException e) {
            e.printStackTrace();
        }
        if (success) {
            JOptionPane.showMessageDialog(null, "Cashier Account Created Successfully!");
        }
    }

    public List<Cashier> getAllCashiers() {
        List<Cashier> cashierList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("Cashier.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String cashierArray[] = line.split(",");
                if (cashierArray.length == 4) {
                    Cashier c = new Cashier((int) Double.parseDouble(cashierArray[0]), cashierArray[1], cashierArray[2], cashierArray[3]);
                    cashierList.add(c);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return cashierList;
    }

    public boolean deleteCashier(int id) {
        List<Cashier> cashierList = getAllCashiers();
        boolean success = false;

        Iterator<Cashier> iterator = cashierList.iterator();
        while (iterator.hasNext()) {
            Cashier c = iterator.next();
            if (c.getId() == id) {
                iterator.remove();
                success = true;
                break;
            }
        }

        if (success) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("Cashier.txt"))) {
                for (Cashier c : cashierList) {
                    writer.write(c.getId() + "," + c.getUsername() + "," + c.getPassword() + "," + c.getRole());
                    writer.newLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return success;
    }

    public boolean updateCashier(User c) {
        List<Cashier> cashierList = getAllCashiers();
        boolean success = false;

        for (Cashier c1 : cashierList) {
            if (c1.getId() == c.getId()) {
                c1.setUsername(c.getUsername());
                c1.setPassword(c.getPassword());
                success = true;
                break;
            }
        }

        if (success) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("Cashier.txt"))) {
                for (Cashier c2 : cashierList) {
                    writer.write(c2.getId() + "," + c2.getUsername() + "," + c2.getPassword() + "," + c2.getRole());
                    writer.newLine();
                }
                JOptionPane.showMessageDialog(null, "Cashier Details Updated Successfully!");
            } catch (IOException e) {
                e.printStackTrace();
            }
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Cashier ID not Exist!");
            return false;
        }
    }

    public void registerManager(User c) {
        boolean success = false;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Manager.txt", true))) {
            writer.write(c.getId() + "," + c.getUsername() + "," + c.getPassword() + "," + c.getRole());
            writer.newLine();
            success = true;

        } catch (IOException e) {
            e.printStackTrace();
        }
        if (success) {
            JOptionPane.showMessageDialog(null, "Manager Registration Successfully!");
        }
    }

}
