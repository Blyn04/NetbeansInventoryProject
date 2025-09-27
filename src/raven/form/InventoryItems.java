package raven.form;

import com.formdev.flatlaf.FlatClientProperties;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;
import raven.alerts.MessageAlerts;
import raven.tabbed.TabbedForm;
import raven.component.table.TableGradientCell;
import raven.database.DBConnection;
import raven.popup.component.PopupCallbackAction;
import raven.popup.component.PopupController;
import raven.toast.Notifications;

/**
 *
 * @author RAVEN
 */
public class InventoryItems extends TabbedForm {

    public InventoryItems() {
        initComponents();
        tableInventoryItems.setDefaultRenderer(Object.class, new TableGradientCell());
        jPanel1.putClientProperty(FlatClientProperties.STYLE, ""
                + "border:1,1,1,1,$TableHeader.bottomSeparatorColor,,10");
        tableInventoryItems.getTableHeader().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverBackground:null;"
                + "pressedBackground:null;"
                + "separatorColor:$TableHeader.background");
        scroll.putClientProperty(FlatClientProperties.STYLE, ""
                + "border:3,0,3,0,$Table.background,10,10");
        scroll.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverTrackColor:null");
        updateDB();
    }
    
    // Update table From DB
    public void updateDB() {
        DBConnection dbConnect = new DBConnection();
        Connection conn;
        ResultSet rs;
        PreparedStatement pst;
        int q, i;
        
        try {
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement("SELECT * FROM INVENTORY_ITEMS");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableInventoryItems.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("INVENTORY_ID"));
                    columnData.add(rs.getString("PRODUCT_ID"));
                    columnData.add(rs.getString("INVENTORY_QUANTITY"));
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
        scroll = new javax.swing.JScrollPane();
        tableInventoryItems = new javax.swing.JTable();
        deleteBtn = new raven.component.Button();
        updateBtn = new raven.component.Button();
        txtSearchIcon = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();

        tableInventoryItems.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Inventory_ID", "Product_ID", "Inventory_Quantity"
            }
        ));
        scroll.setViewportView(tableInventoryItems);

        deleteBtn.setForeground(new java.awt.Color(15, 45, 132));
        deleteBtn.setText("DELETE");
        deleteBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });

        updateBtn.setForeground(new java.awt.Color(15, 45, 132));
        updateBtn.setText("UPDATE");
        updateBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        updateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateBtnActionPerformed(evt);
            }
        });

        txtSearchIcon.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtSearchIcon.setForeground(new java.awt.Color(16, 153, 214));
        txtSearchIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/raven/image/search.png"))); // NOI18N
        txtSearchIcon.setText("Search");

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(scroll, javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(41, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtSearchIcon)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(639, 639, 639))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(109, 109, 109))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(82, 82, 82)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtSearchIcon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    // Search
    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
    String tf=txtSearch.getText();
        
    DBConnection dbConnect = new DBConnection();
    Connection conn;
    ResultSet rs = null;
    PreparedStatement pst = null;
     try {
         conn = dbConnect.establishConnection();
         pst = conn.prepareStatement("SELECT INVENTORY_ID, PRODUCT_ID, INVENTORY_QUANTITY FROM INVENTORY_ITEMS WHERE INVENTORY_ID LIKE '%"+tf+"%' OR PRODUCT_ID LIKE '%"+tf+"%'");
         rs=pst.executeQuery();
         tableInventoryItems.setModel(DbUtils.resultSetToTableModel(rs));        
     } catch (Exception e) {
         JOptionPane.showMessageDialog(null, e);
     } finally {
         try {
             if(pst!=null) {
                 rs.close();
                 pst.close();
             }
         } catch (Exception e) {
             
         }
    }
    }//GEN-LAST:event_txtSearchKeyReleased

    
    // Update Quantity from inventory
    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableInventoryItems.getModel();
        int SelectedRows = tableInventoryItems.getSelectedRow();
        
        try {                  
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            
            Connection conn = new DBConnection().establishConnection();
            PreparedStatement pst = conn.prepareStatement("UPDATE INVENTORY_ITEMS SET INVENTORY_QUANTITY=? WHERE INVENTORY_ID=?"); 
            
            pst.setString(1, RecordTable.getValueAt(SelectedRows, 2).toString());
            pst.setInt(2, ID);
             
            pst.executeUpdate();
            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Update Complete!");
            updateDB();
        } catch (Exception e) {
            System.out.println(e);
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    // Delete 
    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableInventoryItems.getModel();
        int SelectedRows = tableInventoryItems.getSelectedRow();
        
        try {      
            Connection conn = new DBConnection().establishConnection();
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            
            MessageAlerts.getInstance().showMessage("Warning!", "Are you sure you want to Delete this?", MessageAlerts.MessageType.WARNING, MessageAlerts.YES_NO_OPTION, new PopupCallbackAction() {
            @Override
             public void action(PopupController pc, int i) {
                    if (i == MessageAlerts.OK_OPTION) {
                        System.out.println("Click ok");
                        
                        try {
                        PreparedStatement pst = conn.prepareStatement("DELETE FROM INVENTORY_ITEMS WHERE INVENTORY_ID=?"); 
            
                        pst.setInt(1, ID);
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
    }//GEN-LAST:event_deleteBtnActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private raven.component.Button deleteBtn;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tableInventoryItems;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel txtSearchIcon;
    private raven.component.Button updateBtn;
    // End of variables declaration//GEN-END:variables
}
