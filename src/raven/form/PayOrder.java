package raven.form;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import raven.alerts.MessageAlerts;
import raven.component.table.TableGradientCell;
import raven.database.DBConnection;
import raven.drawer.MyDrawerBuilderCustomer;
import static raven.form.customerForms.CustomerProfile.name;
import raven.login.Login;
import raven.popup.component.PopupCallbackAction;
import raven.popup.component.PopupController;
import raven.tabbed.TabbedForm;
import raven.toast.Notifications;

public class PayOrder extends TabbedForm {

    public static String name = MyDrawerBuilderCustomer.name;
    
    public PayOrder() {
        initComponents();
        getDatas();
        updateDB();
        tableOrderPay.setDefaultEditor(Object.class, null);
        tableOrderPay.setDefaultRenderer(Object.class, new TableGradientCell());
    }

    // Presents the order of a particular customer
    public final void updateDB() {
        DBConnection dbConnect = new DBConnection();
        int q, i;
        Connection conn;
        ResultSet rs;
        PreparedStatement pst;
        
        try {
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement("SELECT * FROM ORDERS WHERE CUSTOMER_ID = ?");
            
            pst.setString(1, String.valueOf(Login.ids));
            rs = pst.executeQuery();

            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableOrderPay.getModel();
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

        jScrollPane2 = new javax.swing.JScrollPane();
        tableOrderPay = new javax.swing.JTable();
        txtAddressPayOrder = new raven.component.TextField();
        txtFirstNamePayOrder = new raven.component.TextField();
        txtLastNamePayOrder = new raven.component.TextField();
        txtMobilePayOrder = new raven.component.TextField();
        PaymentComboBox = new raven.component.ComboBox();
        orderBtn = new raven.component.Button();
        labelAmount = new javax.swing.JLabel();
        txtPayment = new raven.component.TextField();
        jLabel1 = new javax.swing.JLabel();

        tableOrderPay.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ORDER_ID", "CUSTOMER_ID", "PRODUCT_ID", "ORDER_QUANTITY"
            }
        ));
        tableOrderPay.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableOrderPayMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tableOrderPay);

        txtAddressPayOrder.setLabelText("Address");

        txtFirstNamePayOrder.setLabelText("First Name");

        txtLastNamePayOrder.setLabelText("Last Name");

        txtMobilePayOrder.setLabelText("Mobile Number");

        PaymentComboBox.setBackground(new java.awt.Color(51, 51, 55));
        PaymentComboBox.setForeground(new java.awt.Color(16, 153, 214));
        PaymentComboBox.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "GCASH", "CASH ON DELIVERY", "CREDIT CARD" }));
        PaymentComboBox.setSelectedIndex(-1);
        PaymentComboBox.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        PaymentComboBox.setLabeText("Mode of Payment");

        orderBtn.setForeground(new java.awt.Color(15, 45, 132));
        orderBtn.setText("PAY");
        orderBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        orderBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderBtnActionPerformed(evt);
            }
        });

        txtPayment.setLabelText("Amount");
        txtPayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPaymentActionPerformed(evt);
            }
        });

        jLabel1.setText("AMOUNT");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 679, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(PaymentComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtFirstNamePayOrder, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 195, Short.MAX_VALUE)
                                .addComponent(txtAddressPayOrder, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtPayment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtMobilePayOrder, javax.swing.GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE)
                            .addComponent(txtLastNamePayOrder, javax.swing.GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE))
                        .addGap(45, 45, 45)
                        .addComponent(jLabel1)
                        .addGap(28, 28, 28)
                        .addComponent(labelAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(110, 110, 110))))
            .addGroup(layout.createSequentialGroup()
                .addGap(620, 620, 620)
                .addComponent(orderBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFirstNamePayOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtLastNamePayOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtAddressPayOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMobilePayOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(PaymentComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtPayment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(27, 27, 27))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(labelAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(45, 45, 45)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(orderBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void orderBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderBtnActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableOrderPay.getModel();
        int SelectedRows = tableOrderPay.getSelectedRow();
        boolean removable = false;
        
        if(txtPayment.getText().isBlank() || txtPayment.getText().equals("0")) {
        Notifications.getInstance().show(Notifications.Type.ERROR, "Enter Amount!");
            
        } else if(Integer.parseInt(txtPayment.getText()) < Integer.parseInt(labelAmount.getText())) {
        Notifications.getInstance().show(Notifications.Type.ERROR, "Quantity Limit Exceeded");
            
        } else {
        Notifications.getInstance().show(Notifications.Type.SUCCESS, "Order Success!");
        addPayment(Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString()));
        updateInventoryOnPayment(Integer.parseInt(RecordTable.getValueAt(SelectedRows, 2).toString()), 
        Integer.parseInt(RecordTable.getValueAt(SelectedRows, 3).toString()));
        addPaymentInfo(Integer.parseInt(txtPayment.getText().toString()), Integer.parseInt(labelAmount.getText().toString()));
        removable = true;
        }
        
        if(removable) {
            removeItem();
        }
    }//GEN-LAST:event_orderBtnActionPerformed

    private void txtPaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPaymentActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPaymentActionPerformed

    // Retrieve the product_cost
    private void tableOrderPayMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableOrderPayMouseClicked
        DefaultTableModel RecordTable = (DefaultTableModel)tableOrderPay.getModel();
        int SelectedRows = tableOrderPay.getSelectedRow();

        Connection conn;
        Statement st;
        ResultSet rs;
        PreparedStatement pst;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();

        try {            
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement("SELECT PRODUCT_COST FROM PRODUCT_INFO WHERE PRODUCT_ID = ?");       
            
            
            pst.setInt(1, Integer.parseInt(RecordTable.getValueAt(SelectedRows, 2).toString()));
            rs = pst.executeQuery();
            // Check if the user exists 
            if (rs.next()) { 
                int amount = rs.getInt(1) * Integer.parseInt(RecordTable.getValueAt(SelectedRows, 3).toString());
                labelAmount.setText(String.valueOf(amount));
            }
            
        } catch (Exception e) {     
            System.out.println(e);
        }
        
    }//GEN-LAST:event_tableOrderPayMouseClicked

    // Updates the inventory_items based on the warehouse that has the
    // smallest inventory_item based on the product. Then promptly deducts
    // from the overall items with the order quantity.
    private void updateInventoryOnPayment(int pro_id, int quantity) {
        try {
            Connection conn;
            ResultSet rs1;
            PreparedStatement pst1, pst2;
            
            DBConnection dbConnect = new DBConnection();
            conn = dbConnect.establishConnection();
            pst1 = conn.prepareStatement("SELECT INVENTORY_ITEMS.INVENTORY_ID, PRODUCT_ID, INVENTORY_QUANTITY\n" +
                                         "FROM INVENTORY_ITEMS\n" +
                                         "INNER JOIN INVENTORY ON INVENTORY_ITEMS.INVENTORY_ID = INVENTORY.INVENTORY_ID\n" +
                                         "WHERE PRODUCT_ID = ?\n" +
                                         "ORDER BY INVENTORY_QUANTITY ASC LIMIT 1");
            
            pst1.setInt(1, pro_id);
            
            rs1 = pst1.executeQuery();
            
            if(rs1.next()) {
                int inv_id = rs1.getInt("INVENTORY_ID");
                System.out.println("INV_ID " + inv_id);
                System.out.println("PROD_ID " + pro_id);
                System.out.println("Quantity:  " + quantity);

                pst2 = conn.prepareStatement("UPDATE INVENTORY_ITEMS\n" +
                                             "SET INVENTORY_QUANTITY = INVENTORY_QUANTITY - ? " +
                                             "WHERE PRODUCT_ID = ? AND INVENTORY_ID = ?");
                
                pst2.setInt(1, quantity);
                pst2.setInt(2, pro_id);
                pst2.setInt(3, inv_id);
                
                pst2.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Get customer info
    private void getDatas() {
        Connection conn;
        Statement st;
        ResultSet rs;
        PreparedStatement pst;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();
        
        System.out.println(name);
        try {            
            
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("SELECT CUSTOMER_FNAME, CUSTOMER_LNAME, CUSTOMER_ADDRESS, CUSTOMER_MOBILE "
                    +" FROM CUSTOMERS WHERE CUSTOMER_USERNAME ='" + name + "'");       
            
            // Check if the user exists 
            if (rs.next()) { 
              txtFirstNamePayOrder.setText(rs.getString(1));
              txtLastNamePayOrder.setText(rs.getString(2));
              txtAddressPayOrder.setText(rs.getString(3));
              txtMobilePayOrder.setText(rs.getString(4));              
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    // Remove from the orders table
    private void removeItem() {
        DefaultTableModel RecordTable = (DefaultTableModel)tableOrderPay.getModel();
        int SelectedRows = tableOrderPay.getSelectedRow();
        
        ResultSet rs, rs1;
        PreparedStatement pst, pst1;
        
        try {
            Connection conn = new DBConnection().establishConnection();        
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());

            pst = conn.prepareStatement("DELETE FROM ORDERS where ORDER_ID = ?"); 
            
            pst.setInt(1, ID);
            pst.executeUpdate();
            updateDB();
            
            labelAmount.setText("");
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    // Add payment
    public void addPayment(int order_id) {
        PreparedStatement pst;
        Connection conn;
        ResultSet rs;
        DBConnection dbConnect = new DBConnection();
        
        System.out.println(Login.ids);
        System.out.println(order_id);

        
        try {
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement("INSERT INTO PAYMENTS(CUSTOMER_ID, ORDER_ID) VALUES(?, ?)");
            pst.setInt(1, Login.ids);
            pst.setInt(2, order_id);

            pst.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    // Add paymemnt info
    public void addPaymentInfo(int amount, int cost) {
        int balance = cost - amount;
        PreparedStatement pst;
        Connection conn;
        ResultSet rs;

        DBConnection dbConnect = new DBConnection();
        try {
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement("INSERT INTO PAYMENT_INFO(PAYMENT_STAMP, PAYMENT_AMOUNT, PAYMENT_VALUE, PAYMENT_BALANCE, PAYMENT_MODE) VALUES(?, ?, ?, ?, ?)");
            pst.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
            pst.setInt(2, cost);
            pst.setInt(3, amount);
            pst.setInt(4, balance);
            pst.setString(5, PaymentComboBox.getSelectedItem().toString());
            
            pst.executeQuery();
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private raven.component.ComboBox PaymentComboBox;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelAmount;
    private raven.component.Button orderBtn;
    public static javax.swing.JTable tableOrderPay;
    private raven.component.TextField txtAddressPayOrder;
    private raven.component.TextField txtFirstNamePayOrder;
    private raven.component.TextField txtLastNamePayOrder;
    private raven.component.TextField txtMobilePayOrder;
    private raven.component.TextField txtPayment;
    // End of variables declaration//GEN-END:variables
}
