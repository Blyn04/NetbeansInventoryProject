package raven.form;

import com.formdev.flatlaf.FlatClientProperties;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;
import raven.tabbed.TabbedForm;
import raven.component.table.TableGradientCell;
import raven.database.DBConnection;
import raven.login.Login;

/**
 *
 * @author RAVEN
 */
public class InventoryStaff extends TabbedForm {

    public InventoryStaff() {
        initComponents();
        tableInventoryStaff.setDefaultRenderer(Object.class, new TableGradientCell());
        jPanel1.putClientProperty(FlatClientProperties.STYLE, ""
                + "border:1,1,1,1,$TableHeader.bottomSeparatorColor,,10");
        tableInventoryStaff.getTableHeader().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverBackground:null;"
                + "pressedBackground:null;"
                + "separatorColor:$TableHeader.background");
        scroll.putClientProperty(FlatClientProperties.STYLE, ""
                + "border:3,0,3,0,$Table.background,10,10");
        scroll.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverTrackColor:null");
        updateDB();
    }
    
    public void updateDB() {
        DBConnection dbConnect = new DBConnection();
        Connection conn;
        ResultSet rs, rs1;
        PreparedStatement pst, pst1;
        int q, i;
        
        try {
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement("SELECT INVENTORY_STAFF.INVENTORY_ID, INVENTORY_STAFF.STAFF_ID, INVENTORY_STAFF.INVENTORY_STAFF_ROLE, STAFFS.STAFF_FNAME, STAFFS.STAFF_LNAME\n" +
            "FROM INVENTORY_STAFF\n" +
            "INNER JOIN STAFFS ON INVENTORY_STAFF.STAFF_ID = STAFFS.STAFF_ID WHERE INVENTORY_ID = ?");
            pst1 = conn.prepareCall("SELECT INVENTORY_ID FROM INVENTORY_STAFF WHERE STAFF_ID = ?");
           
            pst1.setString(1, String.valueOf(Login.ids));
            rs1 = pst1.executeQuery();
            
            if(rs1.next()) {
                pst.setInt(1, rs1.getInt("INVENTORY_ID"));
            }
            
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableInventoryStaff.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("INVENTORY_ID"));
                    columnData.add(rs.getString("STAFF_ID"));
                    columnData.add(rs.getString("INVENTORY_STAFF_ROLE"));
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
        tableInventoryStaff = new javax.swing.JTable();
        txtSearchIcon = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();

        tableInventoryStaff.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Inventory_ID", "Staff_ID", "Inventory_Staff_Role"
            }
        ));
        scroll.setViewportView(tableInventoryStaff);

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
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(txtSearchIcon)
                .addGap(25, 25, 25)
                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(636, 636, 636))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 955, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(120, 120, 120)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearchIcon)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(224, 224, 224))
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

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
    String tf=txtSearch.getText();
        
    DBConnection dbConnect = new DBConnection();
    Connection conn;
    ResultSet rs = null;
    PreparedStatement pst = null;
     try {
         conn = dbConnect.establishConnection();
         pst = conn.prepareStatement("SELECT INVENTORY_ID, STAFF_ID, INVENTORY_STAFF_ROLE FROM INVENTORY_STAFF WHERE INVENTORY_ID LIKE '%"+tf+"%' OR STAFF_ID LIKE '%"+tf+"%'");
         rs=pst.executeQuery();
         tableInventoryStaff.setModel(DbUtils.resultSetToTableModel(rs));        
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tableInventoryStaff;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel txtSearchIcon;
    // End of variables declaration//GEN-END:variables
}
