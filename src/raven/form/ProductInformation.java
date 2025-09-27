package raven.form;

import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;
import raven.alerts.MessageAlerts;
import raven.component.table.TableGradientCell;
import raven.database.DBConnection;
import raven.popup.component.PopupCallbackAction;
import raven.popup.component.PopupController;
import raven.tabbed.TabbedForm;
import raven.toast.Notifications;

/**
 *
 * @author RAVEN
 */
public class ProductInformation extends TabbedForm {

    public ProductInformation() {
        initComponents();
        updateDB();
        tableProdAvail.setDefaultEditor(Object.class, null);
        tableProdAvail.setDefaultRenderer(Object.class, new TableGradientCell());
    }

public void updateDB() {
        DBConnection dbConnect = new DBConnection();
        Connection conn;
        ResultSet rs;
        PreparedStatement pst;
        int q, i;
        
        try {
            conn = dbConnect.establishConnection();
                pst = conn.prepareStatement("SELECT PRODUCT_CATEGORY.CATEGORY_ID, \n" +
" PRODUCT_CATEGORY.CATEGORY_NAME,\n" +
" PRODUCTS.PRODUCT_ID,\n" +
" PRODUCT_INFO.PRODUCT_NAME, \n" +
" PRODUCT_INFO.PRODUCT_DESCRIPTION, \n" +
" PRODUCT_INFO.PRODUCT_COST\n" +
"\n" +
" FROM PRODUCTS \n" +
"INNER JOIN PRODUCT_INFO ON PRODUCTS.PRODUCT_ID = PRODUCT_INFO.PRODUCT_ID \n" +
"INNER JOIN PRODUCT_CATEGORY ON PRODUCTS.CATEGORY_ID = PRODUCT_CATEGORY.CATEGORY_ID;");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableProdAvail.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("CATEGORY_ID"));
                    columnData.add(rs.getString("CATEGORY_NAME"));
                    columnData.add(rs.getString("PRODUCT_ID"));
                    columnData.add(rs.getString("PRODUCT_NAME"));
                    columnData.add(rs.getString("PRODUCT_DESCRIPTION"));
                    columnData.add(rs.getString("PRODUCT_COST"));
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

        jScrollPane2 = new javax.swing.JScrollPane();
        tableProdAvail = new javax.swing.JTable(){
            public String getToolTipText( MouseEvent e ){
                int row = rowAtPoint( e.getPoint() );
                int column = columnAtPoint( e.getPoint() );

                Object value = getValueAt(row, column);
                return value == null ? null : value.toString();
            }
        }
        ;
        txtSearchProdAvail = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();

        tableProdAvail.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Category_ID", "Category_Name", "Product_ID", "Product_Name", "Product_Description", "Proudct_Cost"
            }
        ));
        jScrollPane2.setViewportView(tableProdAvail);
        if (tableProdAvail.getColumnModel().getColumnCount() > 0) {
            tableProdAvail.getColumnModel().getColumn(0).setPreferredWidth(5);
            tableProdAvail.getColumnModel().getColumn(2).setPreferredWidth(5);
            tableProdAvail.getColumnModel().getColumn(5).setPreferredWidth(5);
        }

        txtSearchProdAvail.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        txtSearchProdAvail.setForeground(new java.awt.Color(16, 153, 214));
        txtSearchProdAvail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/raven/image/search.png"))); // NOI18N
        txtSearchProdAvail.setText("Search");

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 731, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtSearchProdAvail, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSearchProdAvail, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(76, 76, 76)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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
         pst = conn.prepareStatement("SELECT PRODUCT_ID, PRODUCT_NAME, PRODUCT_DESCRIPTION, PRODUCT_COST FROM PRODUCT_INFO WHERE PRODUCT_ID LIKE '%"+tf+"%' OR PRODUCT_NAME LIKE '%"+tf+"%'");
         rs=pst.executeQuery();
         tableProdAvail.setModel(DbUtils.resultSetToTableModel(rs));        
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
         }
         catch (Exception e) {
             
         }
     }
    }//GEN-LAST:event_txtSearchKeyReleased


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tableProdAvail;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel txtSearchProdAvail;
    // End of variables declaration//GEN-END:variables
}
