package Controller;

import Model.Cupcake;
import java.io.*;
import java.util.*;
import javax.swing.JOptionPane;

public class CupcakeController {

    public void addCupcake(Cupcake c) {

        try (FileWriter fw = new FileWriter("Cupcake.txt", true); BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(c.getId() + "," + c.getName() + "," + c.getCategory() + "," + c.getPrice() + "," + c.getQuantity());
            bw.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public List<Cupcake> getAllCupcakes() {

        List<Cupcake> cupcakes = new ArrayList<>();

        try (FileReader fr = new FileReader("Cupcake.txt"); BufferedReader br = new BufferedReader(fr)) {
            String line;
            while ((line = br.readLine()) != null) {
                String cupcakeData[] = line.split(",");
                if (cupcakeData.length == 5) {
                    Cupcake c = new Cupcake(cupcakeData[0], cupcakeData[1], cupcakeData[2], Double.parseDouble(cupcakeData[3]), (int) Double.parseDouble(cupcakeData[4]));
                    cupcakes.add(c);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return cupcakes;
    }

    public boolean updateCupcake(Cupcake c) {
        List<Cupcake> cupcakeList = getAllCupcakes();
        boolean found = false;

        for (Cupcake c1 : cupcakeList) {
            if (c1.getId().equals(c.getId())) {
                c1.setName(c.getName());
                c1.setCategory(c.getCategory());
                c1.setPrice(c.getPrice());
                c1.setQuantity(c.getQuantity());
                found = true;
                break;
            }
        }

        if (found) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("Cupcake.txt"))) {
                for (Cupcake c2 : cupcakeList) {
                    bw.write(c2.getId() + "," + c2.getName() + "," + c2.getCategory() + "," + c2.getPrice() + "," + c2.getQuantity());
                    bw.newLine();
                }
                JOptionPane.showMessageDialog(null, "Cupcake Updated Successfully!");
            } catch (IOException e) {
                e.printStackTrace();
            }
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Cupcake ID not Exist!");
            return false;
        }
    }

    public boolean deleteCupcake(String id) {
        List<Cupcake> cupcakeList = getAllCupcakes();
        boolean removed = cupcakeList.removeIf(c -> c.getId().equals(id));

        if (removed) {
            try (BufferedWriter writter = new BufferedWriter(new FileWriter("Cupcake.txt"))) {
                for (Cupcake c1 : cupcakeList) {
                    writter.write(c1.getId() + "," + c1.getName() + "," + c1.getCategory() + "," + c1.getPrice() + "," + c1.getQuantity());
                    writter.newLine();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }

        }

        return removed;

    }

    public List<Cupcake> searchCupcake(String keyword) {
        List<Cupcake> cupcakeList = getAllCupcakes();
        List<Cupcake> filteredCupcakeList = new ArrayList<>();

        for (Cupcake c : cupcakeList) {
            if (c.getCategory().toLowerCase().contains(keyword.toLowerCase())) {
                filteredCupcakeList.add(c);
            }
        }
        return filteredCupcakeList;
    }

}
