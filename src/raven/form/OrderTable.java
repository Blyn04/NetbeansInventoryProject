package raven.form;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;
import raven.alerts.MessageAlerts;
import raven.database.DBConnection;
import raven.login.Login;
import raven.popup.component.PopupCallbackAction;
import raven.popup.component.PopupController;
import raven.tabbed.TabbedForm;
import raven.toast.Notifications;

public class OrderTable extends TabbedForm {

    public OrderTable() {
        initComponents();
        updateDB();
    }
    
    // Coagulates info from orders and payments based on the customer
    public void updateDB() {
        DBConnection dbConnect = new DBConnection();
        int q, i;
        Connection conn;
        ResultSet rs;
        PreparedStatement pst;
        
        try {
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement(" SELECT * FROM ORDERS WHERE CUSTOMER_ID = ?");
            
            pst.setString(1, String.valueOf(Login.ids));
            rs = pst.executeQuery();

            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableOrder.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("ORDER_ID"));
                    columnData.add(rs.getString("CUSTOMER_ID"));
                    columnData.add(rs.getString("PRODUCT_ID"));
                    columnData.add(rs.getString("ORDER_QUANTITY"));
                }
                
                RecordTable.addRow(columnData);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableOrder = new javax.swing.JTable();
        txtSearchIcon = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();

        tableOrder.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Order_ID", "Customer_ID", "Product_ID", "Order_Quantity"
            }
        ));
        jScrollPane2.setViewportView(tableOrder);

        txtSearchIcon.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtSearchIcon.setForeground(new java.awt.Color(16, 153, 214));
        txtSearchIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/raven/image/search.png"))); // NOI18N
        txtSearchIcon.setText("Search");

        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(txtSearchIcon)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 953, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearchIcon)
                    .addComponent(txtSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 524, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
    String tf=txtSearch.getText();
    
    DBConnection dbConnect = new DBConnection();
    Connection conn;
    ResultSet rs = null;
    PreparedStatement pst = null;
     try {
         conn = dbConnect.establishConnection();
         pst = conn.prepareStatement("SELECT ORDER_ID, CUSTOMER_ID, PRODUCT_ID, "
                + "ORDER_QUANTITY FROM ORDERS WHERE ORDER_ID LIKE '%"+tf+"%'");
         rs=pst.executeQuery();
         tableOrder.setModel(DbUtils.resultSetToTableModel(rs));
         
     }
     catch (Exception e) {
         JOptionPane.showMessageDialog(null, e);
     }
     finally {
         try {
             if(pst!=null) {
                 rs.close();
                 pst.close();
             }
         } catch (Exception e) {         
         }
     }
    }//GEN-LAST:event_txtSearchKeyReleased


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tableOrder;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel txtSearchIcon;
    // End of variables declaration//GEN-END:variables
}
