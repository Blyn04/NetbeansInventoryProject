package raven.form;

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import raven.alerts.MessageAlerts;
import raven.component.barChart.chart.ModelChart1;
import raven.component.pieChart.ModelPieChart;
import raven.component.pieChart.PieChart;
import raven.database.DBConnection;
import static raven.form.customerForms.CustomerProfile.name;
import raven.popup.component.PopupCallbackAction;
import raven.popup.component.PopupController;
import raven.tabbed.TabbedForm;
import raven.toast.Notifications;

public class Dashboard extends TabbedForm {

    public Dashboard() {
        initComponents();
        getDatasWarehouse();
        getDatasOrderQuantity();
    }
    
// Retrieves the warehouse that has the lsowest product quantity
    private void getDatasWarehouse() {
        Connection conn;
        Statement st;
        ResultSet rs;
        PreparedStatement pst;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();
        
        System.out.println(name);
        try {            
            
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("SELECT WAREHOUSE_NO, PRODUCT_ID, INVENTORY_QUANTITY\n" +
                                        "FROM INVENTORY_ITEMS\n" +
                                        "INNER JOIN INVENTORY ON INVENTORY_ITEMS.INVENTORY_ID = INVENTORY.INVENTORY_ID\n" +
                                        "ORDER BY INVENTORY_QUANTITY LIMIT 1");
            
            // Check if the user exists 
            if (rs.next()) { 
              inventnum1.setText(rs.getString("WAREHOUSE_NO"));          
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    // Selects the top-selling product
    private void getDatasOrderQuantity() {
        Connection conn;
        Statement st;
        ResultSet rs;
        PreparedStatement pst;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();

        try {            
            
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("SELECT ORDERS.PRODUCT_ID, INVENTORY_ITEMS.PRODUCT_ID, ORDER_QUANTITY\n" +
                                        "FROM ORDERS\n" +
                                        "INNER JOIN INVENTORY_ITEMS ON ORDERS.PRODUCT_ID = INVENTORY_ITEMS.PRODUCT_ID\n" +
                                        "ORDER BY ORDER_QUANTITY DESC LIMIT 1");
            
            // Check if the user exists 
            if (rs.next()) { 
              topsellingnum1.setText(rs.getString("PRODUCT_ID"));          
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    private void getDatasMostBuyy() {
        Connection conn;
        Statement st;
        ResultSet rs;
        PreparedStatement pst;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();

        try {            
            
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("SELECT ORDERS.PRODUCT_ID, INVENTORY_ITEMS.PRODUCT_ID, ORDER_QUANTITY\n" +
                                        "FROM ORDERS\n" +
                                        "INNER JOIN INVENTORY_ITEMS ON ORDERS.PRODUCT_ID = INVENTORY_ITEMS.PRODUCT_ID\n" +
                                        "ORDER BY ORDER_QUANTITY DESC LIMIT 1");
            
            // Check if the user exists 
            if (rs.next()) { 
              topsellingnum1.setText(rs.getString("PRODUCT_ID"));          
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelShadow1 = new raven.component.chart.panel.PanelShadow();
        txtInvenRestock = new javax.swing.JLabel();
        inventnum1 = new javax.swing.JLabel();
        topsellingnum1 = new javax.swing.JLabel();
        tcxtTopselling1 = new javax.swing.JLabel();

        panelShadow1.setBackground(new java.awt.Color(4, 41, 107));
        panelShadow1.setForeground(new java.awt.Color(0, 0, 0));
        panelShadow1.setColorGradient(new java.awt.Color(153, 153, 153));

        txtInvenRestock.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        txtInvenRestock.setText("WAREHOUSE IN NEED OF RESTOCKING ");

        inventnum1.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        inventnum1.setText("num");

        topsellingnum1.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        topsellingnum1.setText("jLabel1");

        tcxtTopselling1.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        tcxtTopselling1.setText("TOP SELLING PRODUCT");

        javax.swing.GroupLayout panelShadow1Layout = new javax.swing.GroupLayout(panelShadow1);
        panelShadow1.setLayout(panelShadow1Layout);
        panelShadow1Layout.setHorizontalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGap(374, 374, 374)
                        .addComponent(inventnum1))
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGap(176, 176, 176)
                        .addComponent(txtInvenRestock))
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGap(262, 262, 262)
                        .addComponent(tcxtTopselling1))
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGap(362, 362, 362)
                        .addComponent(topsellingnum1)))
                .addContainerGap(209, Short.MAX_VALUE))
        );
        panelShadow1Layout.setVerticalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGap(90, 90, 90)
                .addComponent(txtInvenRestock, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(inventnum1)
                .addGap(69, 69, 69)
                .addComponent(tcxtTopselling1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(topsellingnum1)
                .addContainerGap(311, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel inventnum1;
    private raven.component.chart.panel.PanelShadow panelShadow1;
    private javax.swing.JLabel tcxtTopselling1;
    private javax.swing.JLabel topsellingnum1;
    private javax.swing.JLabel txtInvenRestock;
    // End of variables declaration//GEN-END:variables
}
