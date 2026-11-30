/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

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

/**
 *
 * @author smart
 */
public class SearchCupcake extends javax.swing.JFrame {

    
    private String origin;
    
    public SearchCupcake(String origin) {
        this.origin = origin;
        initComponents();
        styleTable();
        setLocationRelativeTo(null);
        refreshCupcakeTable();

    }
    
    private void refreshCupcakeTable(){
        CupcakeController cc = new CupcakeController();
        List <Cupcake> cupcakesList = cc.getAllCupcakes();
        cupcakesInsertTable(cupcakesList);    
    }
    
    private void cupcakesInsertTable(List<Cupcake> cupcakes){
        DefaultTableModel model = (DefaultTableModel) tblCupcakes.getModel();
        model.setRowCount(0);
        for(Cupcake c : cupcakes){
            model.addRow(new Object[]{c.getId(),c.getName(),c.getCategory(),c.getPrice(),c.getQuantity()});
        }   
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtSearchCategory = new javax.swing.JTextField();
        cmdSearch = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCupcakes = new javax.swing.JTable();
        cmdBack = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Search Cupcake");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 60, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel2.setText("Search By Category");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, -1, -1));

        txtSearchCategory.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        txtSearchCategory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchCategoryActionPerformed(evt);
            }
        });
        getContentPane().add(txtSearchCategory, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 130, 130, 30));

        cmdSearch.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdSearch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Search icon.png"))); // NOI18N
        cmdSearch.setText("Search");
        cmdSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdSearchActionPerformed(evt);
            }
        });
        getContentPane().add(cmdSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 130, -1, 30));

        tblCupcakes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Category", "Price", "Quantity"
            }
        ));
        jScrollPane1.setViewportView(tblCupcakes);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 190, 470, 170));

        cmdBack.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        cmdBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Back Icon 2.png"))); // NOI18N
        cmdBack.setText("Back");
        cmdBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmdBackActionPerformed(evt);
            }
        });
        getContentPane().add(cmdBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 380, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Cherry Cupcake (1).png"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmdSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmdSearchActionPerformed
        String category = txtSearchCategory.getText().trim();
        CupcakeController controller = new CupcakeController();
        List <Cupcake> filteredCupcakeList = controller.searchCupcake(category);
        
        DefaultTableModel filteredModel = (DefaultTableModel) tblCupcakes.getModel();
        filteredModel.setRowCount(0);
        
        for(Cupcake c: filteredCupcakeList){
            filteredModel.addRow(new Object[]{c.getId(),c.getName(),c.getCategory(),c.getPrice(),c.getQuantity()});
        }
        
        if(filteredCupcakeList.isEmpty()){
            JOptionPane.showMessageDialog(null, "No Cupcakes found in this Category!");
        }
             
    }//GEN-LAST:event_cmdSearchActionPerformed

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
    
    
    private void txtSearchCategoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchCategoryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchCategoryActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cmdBack;
    private javax.swing.JButton cmdSearch;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblCupcakes;
    private javax.swing.JTextField txtSearchCategory;
    // End of variables declaration//GEN-END:variables

}
