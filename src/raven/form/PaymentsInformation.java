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

public class PaymentsInformation extends TabbedForm {

    public PaymentsInformation() {
        initComponents();
        tablePaymentInfo.setDefaultRenderer(Object.class, new TableGradientCell());
        jPanel1.putClientProperty(FlatClientProperties.STYLE, ""
                + "border:1,1,1,1,$TableHeader.bottomSeparatorColor,,10");
        tablePaymentInfo.getTableHeader().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverBackground:null;"
                + "pressedBackground:null;"
                + "separatorColor:$TableHeader.background");
        scroll.putClientProperty(FlatClientProperties.STYLE, ""
                + "border:3,0,3,0,$Table.background,10,10");
        scroll.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverTrackColor:null");
        tablePaymentInfo.setDefaultEditor(Object.class, null);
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
            pst = conn.prepareStatement("SELECT *\n" +
            "FROM PAYMENT_INFO\n" +
            "INNER JOIN PAYMENTS ON PAYMENT_INFO.PAYMENT_ID = PAYMENTS.PAYMENT_ID WHERE CUSTOMER_ID = ?");
            
            
            pst.setString(1, String.valueOf(Login.ids));
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tablePaymentInfo.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("PAYMENT_ID"));
                    columnData.add(rs.getString("PAYMENT_STAMP"));
                    columnData.add(rs.getString("PAYMENT_AMOUNT"));
                    columnData.add(rs.getString("PAYMENT_VALUE"));
                    columnData.add(rs.getString("PAYMENT_BALANCE"));
                    columnData.add(rs.getString("PAYMENT_MODE"));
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
        tablePaymentInfo = new javax.swing.JTable();
        xtxSearchLabel = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();

        tablePaymentInfo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Payment_ID", "Payment_Stamp", "Payment_Amount", "Payment_Value", "Payment_Balance", "Payment_Mode"
            }
        ));
        scroll.setViewportView(tablePaymentInfo);

        xtxSearchLabel.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        xtxSearchLabel.setForeground(new java.awt.Color(16, 153, 214));
        xtxSearchLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/raven/image/search.png"))); // NOI18N
        xtxSearchLabel.setText("Search");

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
                .addGap(84, 84, 84)
                .addComponent(xtxSearchLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(scroll)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(46, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(xtxSearchLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 436, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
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
         pst = conn.prepareStatement("SELECT PAYMENT_ID, PAYMENT_STAMP, PAYMENT_AMOUNT, PAYMENT_VALUE, PAYMENT_BALANCE, PAYMENT_MODE FROM PAYMENT_INFO WHERE PAYMENT_ID LIKE '%"+tf+"%'");
         rs=pst.executeQuery();
         tablePaymentInfo.setModel(DbUtils.resultSetToTableModel(rs));        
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

//    @Override
//    public boolean formClose() {
//        if (fnameTxt.getText().trim().isBlank() && lnameTxt.getText().trim().isBlank() && passwordTxt.getPassword().equals("") && userTxt.getText().trim().isBlank()  && emailTxt.getText().trim().isBlank() ) {
//            return true;
//        }
//     
//        int opt = JOptionPane.showConfirmDialog(this, "Data not save do you want to close ?", "Close", JOptionPane.YES_NO_OPTION);
//        return opt == JOptionPane.YES_OPTION;
//    }

    @Override
    public void formOpen() {
        System.out.println("Form open");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tablePaymentInfo;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel xtxSearchLabel;
    // End of variables declaration//GEN-END:variables
}
