package raven.form;

import com.formdev.flatlaf.FlatClientProperties;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import raven.tabbed.TabbedForm;
import raven.component.table.TableGradientCell;
import raven.database.DBConnection;
import net.proteanit.sql.DbUtils;
import raven.alerts.MessageAlerts;
import raven.component.PasswordStrengthStatus;
import raven.main.Main;
import raven.popup.component.PopupCallbackAction;
import raven.popup.component.PopupController;
import raven.toast.Notifications;

/**
 *
 * @author RAVEN
 */
public class AssignEmployees extends TabbedForm {
    
    public AssignEmployees() {
        initComponents();
        tableEmployees.setDefaultRenderer(Object.class, new TableGradientCell());
        jPanel1.putClientProperty(FlatClientProperties.STYLE, ""
                + "border:1,1,1,1,$TableHeader.bottomSeparatorColor,,10");
        tableEmployees.getTableHeader().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverBackground:null;"
                + "pressedBackground:null;"
                + "separatorColor:$TableHeader.background");
        scroll.putClientProperty(FlatClientProperties.STYLE, ""
                + "border:3,0,3,0,$Table.background,10,10");
        scroll.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverTrackColor:null");
        updateDB();    
        tableEmployees.setDefaultEditor(Object.class, null);
        
    }
    
    public void updateDB() {
        DBConnection dbConnect = new DBConnection();
        int q, i;
        Connection conn;
        ResultSet rs;
        PreparedStatement pst;
        
        try {
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement("SELECT * FROM STAFFS");
            
            rs = pst.executeQuery();
            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)tableEmployees.getModel();
            RecordTable.setRowCount(0);
            
            while(rs.next()) {
                
                Vector columnData = new Vector();
                
                for(i = 1; i <= q; i++) {
                    columnData.add(rs.getString("STAFF_ID"));
                    columnData.add(rs.getString("STAFF_FNAME"));
                    columnData.add(rs.getString("STAFF_LNAME"));
                    columnData.add(rs.getString("STAFF_USERNAME"));
                    columnData.add(rs.getString("STAFF_PASSWORD"));
                    columnData.add(rs.getString("STAFF_EMAIL"));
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
        tableEmployees = new javax.swing.JTable();
        deleteBtn = new raven.component.Button();
        updateBtn = new raven.component.Button();
        addBtn = new raven.component.Button();
        clearBtn = new raven.component.Button();
        lnameTxt = new raven.component.TextField();
        fnameTxt = new raven.component.TextField();
        userTxt = new raven.component.TextField();
        labelSearchIcon = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();

        tableEmployees.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Staff_ID", "Staff_FName", "Staff_LName", "Staff_Username", "Staff_Password", "Staff_Email"
            }
        ));
        tableEmployees.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableEmployeesMouseClicked(evt);
            }
        });
        scroll.setViewportView(tableEmployees);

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

        addBtn.setForeground(new java.awt.Color(15, 45, 132));
        addBtn.setText("ADD");
        addBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        addBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBtnActionPerformed(evt);
            }
        });

        clearBtn.setForeground(new java.awt.Color(15, 45, 132));
        clearBtn.setText("CLEAR");
        clearBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        clearBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearBtnActionPerformed(evt);
            }
        });

        lnameTxt.setLabelText("LAST NAME");
        lnameTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lnameTxtActionPerformed(evt);
            }
        });

        fnameTxt.setLabelText("FIRST NAME");
        fnameTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fnameTxtActionPerformed(evt);
            }
        });

        userTxt.setLabelText("USER");
        userTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                userTxtActionPerformed(evt);
            }
        });

        labelSearchIcon.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        labelSearchIcon.setForeground(new java.awt.Color(16, 153, 214));
        labelSearchIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/raven/image/search.png"))); // NOI18N
        labelSearchIcon.setText("Search");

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
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(scroll))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(fnameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addComponent(userTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lnameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(labelSearchIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(addBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(clearBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE))
                                .addGap(27, 27, 27)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 6, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(fnameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(userTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelSearchIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25)
                        .addComponent(lnameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(addBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(clearBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(110, 110, 110)
                .addComponent(scroll, javax.swing.GroupLayout.DEFAULT_SIZE, 274, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void userTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_userTxtActionPerformed

    private void lnameTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lnameTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lnameTxtActionPerformed

    private void fnameTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fnameTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fnameTxtActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        clearFields();
    }//GEN-LAST:event_clearBtnActionPerformed

    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableEmployees.getModel();
        int SelectedRows = tableEmployees.getSelectedRow();
        
        try {            
            Connection conn = new DBConnection().establishConnection();
            ResultSet rs;
            PreparedStatement pst = conn.prepareStatement("INSERT INTO STAFFS(STAFF_FNAME, STAFF_LNAME, STAFF_ACCESS, "
                + "STAFF_EMAIL, STAFF_USERNAME, STAFF_PASSWORD) values" + "(?, ?, ?, ?, ?, ?)"); 
            
            pst.setString(1, fnameTxt.getText());
            pst.setString(2, lnameTxt.getText());
            pst.setString(3, "3");
            pst.setString(5, userTxt.getText());
            
            pst.executeUpdate();
            updateDB();

            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Add Complete!");
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }//GEN-LAST:event_addBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableEmployees.getModel();
        int SelectedRows = tableEmployees.getSelectedRow();
        
        try {                  
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            
            Connection conn = new DBConnection().establishConnection();
            PreparedStatement pst = conn.prepareStatement("UPDATE STAFFS SET STAFF_FNAME=?, STAFF_LNAME=?, STAFF_EMAIL=?, STAFF_USERNAME=?, STAFF_PASSWORD=? WHERE STAFF_ID=?"); 
            
            pst.setString(1, fnameTxt.getText());
            pst.setString(2, lnameTxt.getText());
            pst.setString(3, lnameTxt.getText());
            pst.setString(5, userTxt.getText());
            pst.setInt(7, ID);
             
            pst.executeUpdate();
            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Update Complete!");
            updateDB();
        } catch (Exception e) {
            System.out.println(e);
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
 
    String tf=txtSearch.getText();
    
    DBConnection dbConnect = new DBConnection();
    Connection conn;
    ResultSet rs = null;
    PreparedStatement pst = null;
     try {
         conn = dbConnect.establishConnection();
         pst = conn.prepareStatement("SELECT STAFF_ID, STAFF_FNAME, STAFF_LNAME, "
                + "STAFF_EMAIL, STAFF_USERNAME, STAFF_PASSWORD FROM STAFFS WHERE STAFF_USERNAME LIKE '%"+tf+"%'");
         rs=pst.executeQuery();
         tableEmployees.setModel(DbUtils.resultSetToTableModel(rs));
         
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

    private void tableEmployeesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableEmployeesMouseClicked

        DefaultTableModel RecordTable = (DefaultTableModel)tableEmployees.getModel();
        int SelectedRows = tableEmployees.getSelectedRow();
        
        fnameTxt.setText(RecordTable.getValueAt(SelectedRows, 1).toString());
        lnameTxt.setText(RecordTable.getValueAt(SelectedRows, 2).toString());       
        userTxt.setText(RecordTable.getValueAt(SelectedRows, 3).toString());
        
    }//GEN-LAST:event_tableEmployeesMouseClicked

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableEmployees.getModel();
        int SelectedRows = tableEmployees.getSelectedRow();
        
        try {      
            Connection conn = new DBConnection().establishConnection();
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            
            MessageAlerts.getInstance().showMessage("Warning!", "Are you sure you want to Delete this?", MessageAlerts.MessageType.WARNING, MessageAlerts.YES_NO_OPTION, new PopupCallbackAction() {
            @Override
             public void action(PopupController pc, int i) {
                    if (i == MessageAlerts.OK_OPTION) {
                        System.out.println("Click ok");
                        
                        try {
                        PreparedStatement pst = conn.prepareStatement("DELETE FROM STAFFS WHERE STAFF_ID=?"); 
            
                        pst.setInt(1, ID);
                        pst.executeUpdate();
                        Notifications.getInstance().show(Notifications.Type.SUCCESS, "Delete Complete!");  
                        updateDB();                        

                        fnameTxt.setText("");
                        lnameTxt.setText("");
                        userTxt.setText("");
                                               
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

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    @Override
    public boolean formClose() {
        if (fnameTxt.getText().trim().isBlank() && lnameTxt.getText().trim().isBlank() && userTxt.getText().trim().isBlank()) {
            return true;
        }
     
        int opt = JOptionPane.showConfirmDialog(this, "Data not save do you want to close ?", "Close", JOptionPane.YES_NO_OPTION);
        return opt == JOptionPane.YES_OPTION;
    }

    @Override
    public void formOpen() {
        System.out.println("Form open");
    }
    
    private void clearFields() {
        fnameTxt.setText("");
        fnameTxt.requestFocus();
        lnameTxt.setText("");
         userTxt.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private raven.component.Button addBtn;
    private raven.component.Button clearBtn;
    private raven.component.Button deleteBtn;
    private raven.component.TextField fnameTxt;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel labelSearchIcon;
    private raven.component.TextField lnameTxt;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tableEmployees;
    private javax.swing.JTextField txtSearch;
    private raven.component.Button updateBtn;
    private raven.component.TextField userTxt;
    // End of variables declaration//GEN-END:variables
}
