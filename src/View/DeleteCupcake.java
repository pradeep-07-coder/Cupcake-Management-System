
package View;

import Controller.CupcakeController;
import Model.Cupcake;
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




public class DeleteCupcake extends javax.swing.JFrame {

    /**
     * Creates new form DeleteCupcake
     */
    private String origin;
    
    public DeleteCupcake(String origin) {
        this.origin = origin;
        initComponents();
        styleTable();
        setLocationRelativeTo(null);
        refreshCupcakeTable();
    }
    
    private void refreshCupcakeTable(){
        CupcakeController controller = new CupcakeController();
        List <Cupcake> cupcakeList = controller.getAllCupcakes();
        insertCupcakeTable(cupcakeList);
    }
    
    
    
    private void insertCupcakeTable(List <Cupcake> cupcakeList){
        DefaultTableModel model = (DefaultTableModel) tblCupcakes.getModel();
        model.setRowCount(0);
        for(Cupcake c: cupcakeList){
            model.addRow(new Object[]{c.getId(),c.getName(),c.getCategory(),c.getPrice(),c.getQuantity()});
        }
    }
    
    private void styleTable(){
        JTable table = tblCupcakes;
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

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtDeleteId = new javax.swing.JTextField();
        cmdDelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCupcakes = new javax.swing.JTable();
        cmdBack = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Delete Cupcake");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 40, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        jLabel2.setText("Enter ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 120, -1, -1));

        txtDeleteId.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        getContentPane().add(txtDeleteId, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 120, 176, 40));

        cmdDelete.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdDelete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Delete icon.png"))); // NOI18N
        cmdDelete.setText("Delete");
        cmdDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdDeleteActionPerformed(evt);
            }
        });
        getContentPane().add(cmdDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 120, -1, -1));

        tblCupcakes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Category", "Price", "Quantity"
            }
        ));
        jScrollPane1.setViewportView(tblCupcakes);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 190, 461, 170));

        cmdBack.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Back Icon 2.png"))); // NOI18N
        cmdBack.setText("Back");
        cmdBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdBackActionPerformed(evt);
            }
        });
        getContentPane().add(cmdBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 380, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Cherry Cupcake (1).png"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmdDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdDeleteActionPerformed
        String id = txtDeleteId.getText();
        boolean success = new CupcakeController().deleteCupcake(id);
        if (success) {
            JOptionPane.showMessageDialog(null, "Cupcake deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "Cupcake not found.");
        }
        refreshCupcakeTable();
    }//GEN-LAST:event_cmdDeleteActionPerformed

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
    private javax.swing.JButton cmdDelete;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblCupcakes;
    private javax.swing.JTextField txtDeleteId;
    // End of variables declaration//GEN-END:variables
}
