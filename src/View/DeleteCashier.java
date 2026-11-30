/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import Controller.UserController;
import Model.Cashier;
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

public final class DeleteCashier extends javax.swing.JFrame {

    public DeleteCashier() {
        initComponents();
        styleTable();
        setLocationRelativeTo(null);
        refreshCashierTable();
    }
    
    
    public void refreshCashierTable(){
        List <Cashier> cashierList = new UserController().getAllCashiers();
        insertCashierTable(cashierList);
    }
    
    public void insertCashierTable(List <Cashier> cashierList){
        DefaultTableModel model = (DefaultTableModel) tblCashiers.getModel();
        model.setRowCount(0);
        for(Cashier c: cashierList){
            model.addRow(new Object[]{c.getId(),c.getUsername()});
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtDeleteId = new javax.swing.JTextField();
        cmdDelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCashiers = new javax.swing.JTable();
        cmdBack = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Delete Cashier");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 30, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel2.setText("Enter ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 100, -1, -1));

        txtDeleteId.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        txtDeleteId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDeleteIdActionPerformed(evt);
            }
        });
        getContentPane().add(txtDeleteId, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 100, 140, -1));

        cmdDelete.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdDelete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Delete icon.png"))); // NOI18N
        cmdDelete.setText("Delete");
        cmdDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdDeleteActionPerformed(evt);
            }
        });
        getContentPane().add(cmdDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 90, -1, -1));

        tblCashiers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name"
            }
        ));
        jScrollPane1.setViewportView(tblCashiers);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(194, 180, 410, 170));

        cmdBack.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Back Icon 2.png"))); // NOI18N
        cmdBack.setText("Back");
        cmdBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdBackActionPerformed(evt);
            }
        });
        getContentPane().add(cmdBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 380, 130, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Rainbow Cupcake (1).png"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmdDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdDeleteActionPerformed
        int cashierId = Integer.parseInt(txtDeleteId.getText());
        boolean success = new UserController().deleteCashier(cashierId);
        
        if (success) {
            JOptionPane.showMessageDialog(null, "Cashier deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "Cashier not found.");
        }
        refreshCashierTable();
    }//GEN-LAST:event_cmdDeleteActionPerformed

    private void cmdBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdBackActionPerformed
        new ManagerPanel().setVisible(true);
        dispose();
    }//GEN-LAST:event_cmdBackActionPerformed

    private void txtDeleteIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDeleteIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDeleteIdActionPerformed

    private void styleTable(){
        JTable table = tblCashiers;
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
    private javax.swing.JButton cmdDelete;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblCashiers;
    private javax.swing.JTextField txtDeleteId;
    // End of variables declaration//GEN-END:variables
}
