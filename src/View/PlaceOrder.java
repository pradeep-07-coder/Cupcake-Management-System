
package View;

import Controller.OrderController;
import Model.Order;


import javax.swing.JOptionPane;


public class PlaceOrder extends javax.swing.JFrame {

    /**
     * Creates new form PlaceOrder
     */
    private String origin;
    
    public PlaceOrder(String origin) {
        this.origin = origin;
        initComponents();
        setLocationRelativeTo(null);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        cmdOrder = new javax.swing.JButton();
        cmdBack = new javax.swing.JButton();
        txtName = new javax.swing.JTextField();
        txtCategory = new javax.swing.JTextField();
        txtQuantity = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Place Order");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 40, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel3.setText("Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 130, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel4.setText("Category");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 200, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel5.setText("Quantity");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 270, -1, -1));

        cmdOrder.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdOrder.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/PlaceOrder.png"))); // NOI18N
        cmdOrder.setText("Order");
        cmdOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdOrderActionPerformed(evt);
            }
        });
        getContentPane().add(cmdOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 370, -1, -1));

        cmdBack.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Back Icon 2.png"))); // NOI18N
        cmdBack.setText("Back");
        cmdBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdBackActionPerformed(evt);
            }
        });
        getContentPane().add(cmdBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 370, -1, -1));

        txtName.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        getContentPane().add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 130, 161, -1));

        txtCategory.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        getContentPane().add(txtCategory, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 200, 161, -1));

        txtQuantity.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        getContentPane().add(txtQuantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 270, 161, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Strawberry Cupcake (1).png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmdOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdOrderActionPerformed
        
        String cupcakeName = txtName.getText();
        String category = txtCategory.getText();
        int quantity = Integer.parseInt(txtQuantity.getText());
            
        if(cupcakeName.isEmpty() || category.isEmpty()){
            JOptionPane.showMessageDialog(null, "Please fill in all fields.");
        }
        
        new OrderController().placeOrder(new Order(cupcakeName,category,quantity));
        
        txtName.setText("");
        txtCategory.setText("");
        txtQuantity.setText("");
     
       
    }//GEN-LAST:event_cmdOrderActionPerformed

    private void cmdBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdBackActionPerformed
        dispose();
        if("Manager".equals(origin)){
            new ManagerPanel().setVisible(true);
        } else if("Cashier".equals(origin)){
            new CashierPanel().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null,"Unknown origin. Cannot redirect.");
        }
    }//GEN-LAST:event_cmdBackActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cmdBack;
    private javax.swing.JButton cmdOrder;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField txtCategory;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtQuantity;
    // End of variables declaration//GEN-END:variables
}
