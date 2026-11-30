package View;
import Model.User;
import Model.Cashier;

public class CashierPanel extends javax.swing.JFrame {

    public CashierPanel() {
        initComponents();
        setLocationRelativeTo(null);
    }
    public CashierPanel(User user) {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cmdViewCupcake = new javax.swing.JButton();
        cmdPlaceOrder = new javax.swing.JButton();
        cmdAddCupcake = new javax.swing.JButton();
        cmdUpdateCupcake = new javax.swing.JButton();
        cmdDeleteCupcake = new javax.swing.JButton();
        cmdSearchCupcake = new javax.swing.JButton();
        cmdOrderList = new javax.swing.JButton();
        cmdLogout = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(780, 560));
        setMinimumSize(new java.awt.Dimension(740, 520));
        setPreferredSize(new java.awt.Dimension(770, 540));
        setSize(new java.awt.Dimension(770, 540));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Cashier Panel");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 40, -1, -1));

        cmdViewCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdViewCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/View Cupcake List.png"))); // NOI18N
        cmdViewCupcake.setText("View Cupcake ");
        cmdViewCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdViewCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdViewCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 100, -1, -1));

        cmdPlaceOrder.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdPlaceOrder.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/PlaceOrder.png"))); // NOI18N
        cmdPlaceOrder.setText("Place Order");
        cmdPlaceOrder.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdPlaceOrder.setIconTextGap(10);
        cmdPlaceOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdPlaceOrderActionPerformed(evt);
            }
        });
        getContentPane().add(cmdPlaceOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 180, 225, -1));

        cmdAddCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdAddCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Add Cupcake.png"))); // NOI18N
        cmdAddCupcake.setText("Add Cupcake");
        cmdAddCupcake.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdAddCupcake.setIconTextGap(8);
        cmdAddCupcake.setMargin(new java.awt.Insets(1, 14, 3, 14));
        cmdAddCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdAddCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdAddCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 100, 245, -1));

        cmdUpdateCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdUpdateCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Update Cupcake.png"))); // NOI18N
        cmdUpdateCupcake.setText("Update Cupcake");
        cmdUpdateCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdUpdateCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdUpdateCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 180, -1, -1));

        cmdDeleteCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdDeleteCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Delete Cupcake.png"))); // NOI18N
        cmdDeleteCupcake.setText("Delete Cupcake");
        cmdDeleteCupcake.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdDeleteCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdDeleteCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdDeleteCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 260, 245, -1));

        cmdSearchCupcake.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdSearchCupcake.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Search Cupcake.png"))); // NOI18N
        cmdSearchCupcake.setText("Search Cupcake");
        cmdSearchCupcake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdSearchCupcakeActionPerformed(evt);
            }
        });
        getContentPane().add(cmdSearchCupcake, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 340, 245, -1));

        cmdOrderList.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdOrderList.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/OrderList.png"))); // NOI18N
        cmdOrderList.setText("Order List");
        cmdOrderList.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        cmdOrderList.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        cmdOrderList.setIconTextGap(10);
        cmdOrderList.setInheritsPopupMenu(true);
        cmdOrderList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdOrderListActionPerformed(evt);
            }
        });
        getContentPane().add(cmdOrderList, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 260, 225, -1));

        cmdLogout.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdLogout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Logout.png"))); // NOI18N
        cmdLogout.setText("  Logout");
        cmdLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdLogoutActionPerformed(evt);
            }
        });
        getContentPane().add(cmdLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 340, 225, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/WhiteCream Cupcake (1).png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmdViewCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdViewCupcakeActionPerformed
        new ViewCupcake("Cashier").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdViewCupcakeActionPerformed

    private void cmdPlaceOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdPlaceOrderActionPerformed
        new PlaceOrder("Cashier").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdPlaceOrderActionPerformed

    private void cmdAddCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdAddCupcakeActionPerformed
        new AddCupcake("Cashier").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdAddCupcakeActionPerformed

    private void cmdUpdateCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdUpdateCupcakeActionPerformed
        new UpdateCupcake("Cashier").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdUpdateCupcakeActionPerformed

    private void cmdDeleteCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdDeleteCupcakeActionPerformed
        new DeleteCupcake("Cashier").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdDeleteCupcakeActionPerformed

    private void cmdSearchCupcakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdSearchCupcakeActionPerformed
        new SearchCupcake("Cashier").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdSearchCupcakeActionPerformed

    private void cmdOrderListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdOrderListActionPerformed
        new OrderList("Cashier").setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdOrderListActionPerformed

    private void cmdLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdLogoutActionPerformed
        new StartPage().setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdLogoutActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cmdAddCupcake;
    private javax.swing.JButton cmdDeleteCupcake;
    private javax.swing.JButton cmdLogout;
    private javax.swing.JButton cmdOrderList;
    private javax.swing.JButton cmdPlaceOrder;
    private javax.swing.JButton cmdSearchCupcake;
    private javax.swing.JButton cmdUpdateCupcake;
    private javax.swing.JButton cmdViewCupcake;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
