
package View;


import Controller.OrderController;
import Model.Order;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;


public class OrderList extends javax.swing.JFrame {

   
    private String origin;
    
    public OrderList(String origin) {
        this.origin = origin;
        initComponents();
        styleTable();
        setLocationRelativeTo(null);
        refreshOrderList();
    }
    
    private void refreshOrderList(){
        List <Order> orderList = new OrderController().getAllOrders();
        insertOrderTable(orderList);
    }
    
    private void insertOrderTable(List <Order> orderList){
        DefaultTableModel model = (DefaultTableModel) tblOrders.getModel();
        model.setRowCount(0);
        for(Order o: orderList){
            model.addRow(new Object[]{o.getOrderId(),o.getCupcakeName(),o.getCategory(),o.getPricePerQuantity(),o.getQuantity(),o.getTotal(),o.getTimestamp()});
        }
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblOrders = new javax.swing.JTable();
        cmdBack = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Order List");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 50, -1, -1));

        tblOrders.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Order ID", "Name", "Category", "Price", "Quantity", "Total", "Time"
            }
        ));
        jScrollPane1.setViewportView(tblOrders);
        if (tblOrders.getColumnModel().getColumnCount() > 0) {
            tblOrders.getColumnModel().getColumn(6).setResizable(false);
            tblOrders.getColumnModel().getColumn(6).setPreferredWidth(150);
        }

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 120, 530, 219));

        cmdBack.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Back Icon 2.png"))); // NOI18N
        cmdBack.setText("Back");
        cmdBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdBackActionPerformed(evt);
            }
        });
        getContentPane().add(cmdBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 380, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Strawberry Cupcake (1).png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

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

    
    private void styleTable(){
        JTable table = tblOrders;
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif",Font.PLAIN,14));
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("SansSerif",Font.BOLD,16));
        header.setBackground(new Color(230,230,250));
        header.setForeground(Color.DARK_GRAY);
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(JLabel.CENTER);
        
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected,
                                                       boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                c.setBackground(row % 2 == 0 ? new Color(245, 245, 245) : Color.WHITE);
                setHorizontalAlignment(JLabel.CENTER);
                return c;
            }
        }); 
  
    }
   


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cmdBack;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblOrders;
    // End of variables declaration//GEN-END:variables
}
