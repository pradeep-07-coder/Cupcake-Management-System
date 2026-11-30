package View;
import Model.User;
import Model.Manager;

public class ManagerPanel extends javax.swing.JFrame {

    public ManagerPanel() {
        initComponents();
        setLocationRelativeTo(null);
    }
    public ManagerPanel(User user) {
        initComponents();
        setLocationRelativeTo(null);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmdAddCashier = new javax.swing.JButton();
        cmdUpdateCashier = new javax.swing.JButton();
        cmdRemoveCashier = new javax.swing.JButton();
        cmdViewCashier = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        cmdOrderList = new javax.swing.JButton();
        cmdAddCupcake = new javax.swing.JButton();
        cmdLogout = new javax.swing.JButton();
        cmdUpdateCupcake = new javax.swing.JButton();
        cmdDeleteCupcake = new javax.swing.JButton();
        cmdSearchCupcake = new javax.swing.JButton();
        cmdViewCupcake = new javax.swing.JButton();
        cmdPlaceOrder = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(750, 550));
        setMinimumSize(new java.awt.Dimension(750, 550));
        setSize(new java.awt.Dimension(750, 550));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        cmdAddCashier.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdAddCashier.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Add Cashier.png"))); // NOI18N
        cmdAddCashier.setText("Add Cashier");
        cmdAddCashier.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdAddCashier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdAddCashierActionPerformed(evt);
            }
        });
        getContentPane().add(cmdAddCashier, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 80, 239, -1));

        cmdUpdateCashier.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdUpdateCashier.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Update Cashier.png"))); // NOI18N
        cmdUpdateCashier.setText("Update Cashier");
        cmdUpdateCashier.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdUpdateCashier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdUpdateCashierActionPerformed(evt);
            }
        });
        getContentPane().add(cmdUpdateCashier, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 140, 239, -1));

        cmdRemoveCashier.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdRemoveCashier.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Remove Cashier.png"))); // NOI18N
        cmdRemoveCashier.setText("Remove Cashier");
        cmdRemoveCashier.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdRemoveCashier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdRemoveCashierActionPerformed(evt);
            }
        });
        getContentPane().add(cmdRemoveCashier, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 200, -1, -1));

        cmdViewCashier.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdViewCashier.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/View Cashier List.png"))); // NOI18N
        cmdViewCashier.setText("View Cashier");
        cmdViewCashier.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdViewCashier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdViewCashierActionPerformed(evt);
            }
        });
        getContentPane().add(cmdViewCashier, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 260, 239, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Manager Panel");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 20, -1, -1));

        cmdOrderList.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdOrderList.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/OrderList.png"))); // NOI18N
        cmdOrderList.setText("Order List");
        cmdOrderList.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdOrderList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdOrderListActionPerformed(evt);
            }
        });
        getContentPane().add(cmdOrderList, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 330, 239, -1));

        cmdAddCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdAddCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Add Cupcake.png"))); // NOI18N
        cmdAddCupcake.setText("Add Cupcake");
        cmdAddCupcake.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdAddCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdAddCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdAddCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, 245, -1));

        cmdLogout.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdLogout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Logout.png"))); // NOI18N
        cmdLogout.setText(" Logout");
        cmdLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdLogoutActionPerformed(evt);
            }
        });
        getContentPane().add(cmdLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 400, 239, -1));

        cmdUpdateCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdUpdateCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Update Cupcake.png"))); // NOI18N
        cmdUpdateCupcake.setText("Update Cupcake");
        cmdUpdateCupcake.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdUpdateCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdUpdateCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdUpdateCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 140, -1, -1));

        cmdDeleteCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdDeleteCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Delete Cupcake.png"))); // NOI18N
        cmdDeleteCupcake.setText("Delete Cupcake");
        cmdDeleteCupcake.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdDeleteCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdDeleteCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdDeleteCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 200, 245, -1));

        cmdSearchCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdSearchCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Search Cupcake.png"))); // NOI18N
        cmdSearchCupcake.setText("Search Cupcake");
        cmdSearchCupcake.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdSearchCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdSearchCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdSearchCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 260, 245, -1));

        cmdViewCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdViewCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/View Cupcake List.png"))); // NOI18N
        cmdViewCupcake.setText("View Cupcake");
        cmdViewCupcake.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdViewCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdViewCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdViewCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 330, 245, -1));

        cmdPlaceOrder.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdPlaceOrder.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/PlaceOrder.png"))); // NOI18N
        cmdPlaceOrder.setText("Place Order");
        cmdPlaceOrder.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdPlaceOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdPlaceOrderActionPerformed(evt);
            }
        });
        getContentPane().add(cmdPlaceOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 400, 245, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/red Foster Cupcake (1).png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 750, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmdAddCashierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdAddCashierActionPerformed
        new AddCashier().setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdAddCashierActionPerformed

    private void cmdUpdateCashierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdUpdateCashierActionPerformed
        new UpdateCashier().setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdUpdateCashierActionPerformed

    private void cmdRemoveCashierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdRemoveCashierActionPerformed
        new DeleteCashier().setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdRemoveCashierActionPerformed

    private void cmdViewCashierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdViewCashierActionPerformed
        new ViewCashier().setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdViewCashierActionPerformed

    private void cmdOrderListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdOrderListActionPerformed
        new OrderList("Manager").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdOrderListActionPerformed

    private void cmdAddCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdAddCupcakeActionPerformed
        new AddCupcake("Manager").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdAddCupcakeActionPerformed

    private void cmdLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdLogoutActionPerformed
        new StartPage().setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdLogoutActionPerformed

    private void cmdUpdateCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdUpdateCupcakeActionPerformed
        new UpdateCupcake("Manager").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdUpdateCupcakeActionPerformed

    private void cmdDeleteCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdDeleteCupcakeActionPerformed
        new DeleteCupcake("Manager").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdDeleteCupcakeActionPerformed

    private void cmdSearchCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdSearchCupcakeActionPerformed
        new SearchCupcake("Manager").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdSearchCupcakeActionPerformed

    private void cmdViewCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdViewCupcakeActionPerformed
        new ViewCupcake("Manager").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdViewCupcakeActionPerformed

    private void cmdPlaceOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdPlaceOrderActionPerformed
        new PlaceOrder("Manager").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdPlaceOrderActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cmdAddCashier;
    private javax.swing.JButton cmdAddCupcake;
    private javax.swing.JButton cmdDeleteCupcake;
    private javax.swing.JButton cmdLogout;
    private javax.swing.JButton cmdOrderList;
    private javax.swing.JButton cmdPlaceOrder;
    private javax.swing.JButton cmdRemoveCashier;
    private javax.swing.JButton cmdSearchCupcake;
    private javax.swing.JButton cmdUpdateCashier;
    private javax.swing.JButton cmdUpdateCupcake;
    private javax.swing.JButton cmdViewCashier;
    private javax.swing.JButton cmdViewCupcake;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
