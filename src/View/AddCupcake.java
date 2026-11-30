
package View;
import Model.Cupcake;
import Controller.CupcakeController;
import javax.swing.JOptionPane;


public class AddCupcake extends javax.swing.JFrame {

    private String origin;
    
    
    public AddCupcake(String origin) {
        this.origin = origin;
        initComponents();
        setLocationRelativeTo(null);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtCupcakeId = new javax.swing.JTextField();
        txtCupcakeName = new javax.swing.JTextField();
        txtCupcakeCategory = new javax.swing.JTextField();
        txtCupcakePrice = new javax.swing.JTextField();
        txtCupcakeQuantity = new javax.swing.JTextField();
        cmdAdd = new javax.swing.JButton();
        cmdBack = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Add Cupcake");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 30, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel2.setText("ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 100, 95, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel3.setText("Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 150, 95, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel4.setText("Category");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 210, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel5.setText("Price");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 260, 95, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel6.setText("Quantity");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 320, 95, -1));

        txtCupcakeId.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        getContentPane().add(txtCupcakeId, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 100, 197, -1));

        txtCupcakeName.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        getContentPane().add(txtCupcakeName, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 150, 197, -1));

        txtCupcakeCategory.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        getContentPane().add(txtCupcakeCategory, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 210, 197, -1));

        txtCupcakePrice.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        getContentPane().add(txtCupcakePrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 260, 197, -1));

        txtCupcakeQuantity.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        getContentPane().add(txtCupcakeQuantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 320, 197, -1));

        cmdAdd.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdAdd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Add icon 2.png"))); // NOI18N
        cmdAdd.setText("Add");
        cmdAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdAddActionPerformed(evt);
            }
        });
        getContentPane().add(cmdAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 390, -1, 47));

        cmdBack.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Back Icon 2.png"))); // NOI18N
        cmdBack.setText("Back");
        cmdBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdBackActionPerformed(evt);
            }
        });
        getContentPane().add(cmdBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 390, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Cherry Cupcake (1).png"))); // NOI18N
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmdAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdAddActionPerformed
        String id = txtCupcakeId.getText();
        String name = txtCupcakeName.getText();
        String category = txtCupcakeCategory.getText();
        double price = Double.parseDouble(txtCupcakePrice.getText());
        int quantity = Integer.parseInt(txtCupcakeQuantity.getText());
        
        Cupcake c1 = new Cupcake(id,name,category,price,quantity);
        CupcakeController cc1 = new CupcakeController();
        cc1.addCupcake(c1);
        JOptionPane.showMessageDialog(null, "Cupcake added successfully!");
        txtCupcakeId.setText("");
        txtCupcakeName.setText("");
        txtCupcakeCategory.setText("");
        txtCupcakePrice.setText("");
        txtCupcakeQuantity.setText("");
        
    }//GEN-LAST:event_cmdAddActionPerformed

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
    private javax.swing.JButton cmdAdd;
    private javax.swing.JButton cmdBack;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField txtCupcakeCategory;
    private javax.swing.JTextField txtCupcakeId;
    private javax.swing.JTextField txtCupcakeName;
    private javax.swing.JTextField txtCupcakePrice;
    private javax.swing.JTextField txtCupcakeQuantity;
    // End of variables declaration//GEN-END:variables
}
