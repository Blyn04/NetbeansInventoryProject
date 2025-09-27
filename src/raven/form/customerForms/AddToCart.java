package raven.form.customerForms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import raven.form.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import raven.alerts.MessageAlerts;
import raven.component.table.TableGradientCell;
import raven.database.DBConnection;
import raven.login.Login;
import raven.popup.component.PopupCallbackAction;
import raven.popup.component.PopupController;
import raven.tabbed.TabbedForm;
import raven.tabbed.WindowsTabbed;
import raven.toast.Notifications;

/**
 *
 * @author RAVEN
 */
public class AddToCart extends TabbedForm {
    public AddToCart() {
        initComponents();
        tableAddToCart.setDefaultRenderer(Object.class, new TableGradientCell());
        updateDB();
    }

    public void updateDB() {
        DBConnection dbConnect = new DBConnection();
        Connection conn;
        ResultSet rs;
        PreparedStatement pst;
        int q, i;
        
        try {
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement("SELECT CARTS.PRODUCT_ID, PRODUCT_INFO.PRODUCT_NAME, PRODUCT_INFO.PRODUCT_DESCRIPTION, PRODUCT_INFO.PRODUCT_COST,  CARTS.ITEM_QUANTITY\n" +
            "FROM PRODUCT_INFO\n" +
            "INNER JOIN CARTS ON PRODUCT_INFO.PRODUCT_ID = CARTS.PRODUCT_ID WHERE CARTS.CUSTOMER_ID = ?");
            
            pst.setString(1, String.valueOf(Login.ids));
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableAddToCart.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("PRODUCT_ID"));
                    columnData.add(rs.getString("PRODUCT_NAME"));
                    columnData.add(rs.getString("PRODUCT_DESCRIPTION"));
                    columnData.add(rs.getString("PRODUCT_COST"));
                    columnData.add(rs.getString("ITEM_QUANTITY"));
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

        jScrollPane1 = new javax.swing.JScrollPane();
        tableAddToCart = new javax.swing.JTable();
        orderBtn = new raven.component.Button();
        removeBtn = new raven.component.Button();

        tableAddToCart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product_ID", "Product_Name", "Product_Description", "Product_Cost", "Item_Quantity"
            }
        ));
        jScrollPane1.setViewportView(tableAddToCart);

        orderBtn.setForeground(new java.awt.Color(15, 45, 132));
        orderBtn.setText("Pay");
        orderBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        orderBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderBtnActionPerformed(evt);
            }
        });

        removeBtn.setForeground(new java.awt.Color(15, 45, 132));
        removeBtn.setText("Remove");
        removeBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        removeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(50, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 652, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(orderBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39)
                        .addComponent(removeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(50, 50, 50))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(removeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(orderBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void removeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeBtnActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableAddToCart.getModel();
        int SelectedRows = tableAddToCart.getSelectedRow();
        
        try {      
            Connection conn = new DBConnection().establishConnection();
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            
            MessageAlerts.getInstance().showMessage("Warning!", "Are you sure you want to Remove this?", MessageAlerts.MessageType.WARNING, MessageAlerts.YES_NO_OPTION, new PopupCallbackAction() {
            @Override
             public void action(PopupController pc, int i) {
                    if (i == MessageAlerts.OK_OPTION) {
                        System.out.println("Click ok");
                        
                        try {
                        PreparedStatement pst = conn.prepareStatement("DELETE FROM CARTS WHERE PRODUCT_ID=? AND CUSTOMER_ID=?"); 
            
                        pst.setInt(1, ID);
                        pst.setString(2, String.valueOf(Login.ids));
                        pst.executeUpdate();
                        Notifications.getInstance().show(Notifications.Type.SUCCESS, "Delete Complete!");  
                        updateDB();                        
                                               
                        } catch (Exception e) {
                            System.out.println(e);
                        } 
                    }
                }
            });         
        } catch (Exception e) {
            System.out.println(e);
        }
    }//GEN-LAST:event_removeBtnActionPerformed

    private void orderBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderBtnActionPerformed
        WindowsTabbed.getInstance().removeAllTabbe(this);
        WindowsTabbed.getInstance().addTab("Payment", new PayOrder());   
    }//GEN-LAST:event_orderBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private raven.component.Button orderBtn;
    private raven.component.Button removeBtn;
    private javax.swing.JTable tableAddToCart;
    // End of variables declaration//GEN-END:variables
}
