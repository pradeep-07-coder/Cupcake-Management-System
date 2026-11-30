package Controller;

import Model.Cupcake;
import Model.Order;
import java.io.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import javax.swing.JOptionPane;

public class OrderController {

    public void placeOrder(Order o) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String orderId = UUID.randomUUID().toString().substring(0, 5);

        List<Cupcake> cupcakeList = new CupcakeController().getAllCupcakes();
        boolean found = false;
        for (Cupcake c : cupcakeList) {
            if (c.getName().equalsIgnoreCase(o.getCupcakeName()) && c.getCategory().equalsIgnoreCase(o.getCategory())) {
                double price = c.getPrice();
                double total = o.getQuantity() * price;
                found = true;
                if (c.getQuantity() > o.getQuantity()) {
                    try (BufferedWriter writer = new BufferedWriter(new FileWriter("Order.txt", true))) {
                        writer.write(orderId + "," + o.getCupcakeName() + "," + o.getCategory() + "," + price + "," + o.getQuantity() + "," + total + "," + timestamp);
                        writer.newLine();

                        c.setQuantity(c.getQuantity() - o.getQuantity());

                        try (BufferedWriter writer1 = new BufferedWriter(new FileWriter("Cupcake.txt"))) {
                            for (Cupcake c1 : cupcakeList) {
                                writer1.write(c1.getId() + "," + c1.getName() + "," + c1.getCategory() + "," + c1.getPrice() + "," + c1.getQuantity());
                                writer1.newLine();

                            }

                        } catch (IOException ex) {
                            ex.printStackTrace();
                        }

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    JOptionPane.showMessageDialog(null, "Order placed successfully!");
                    return;

                } else {
                    JOptionPane.showMessageDialog(null, "Out Of Stock.");
                    return;
                }
            }
        }
        if (!found) {
            JOptionPane.showMessageDialog(null, "Cupcake not found.");
        }

    }

    public List<Order> getAllOrders() {
        List<Order> orderList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("Order.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String orderData[] = line.split(",");
                if (orderData.length == 7) {
                    orderList.add(new Order(orderData[0], orderData[1], orderData[2], Double.parseDouble(orderData[3]), (int) Double.parseDouble(orderData[4]), Double.parseDouble(orderData[5]), orderData[6]));
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return orderList;
    }

}
