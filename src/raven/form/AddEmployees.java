package raven.form;

import com.formdev.flatlaf.FlatClientProperties;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;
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
public class AddEmployees extends TabbedForm {
    
    public AddEmployees() {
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
        passwordStrengthStatus1.initPasswordField(passwordTxt);
        passwordTxt.setEchoChar((char) 0);
    }
    
    //Updat table from DB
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
                    columnData.add(rs.getString("STAFF_ACCESS"));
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
        emailTxt = new raven.component.TextField();
        lnameTxt = new raven.component.TextField();
        fnameTxt = new raven.component.TextField();
        userTxt = new raven.component.TextField();
        labelSearchIcon = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        comboStaffAccess = new raven.component.ComboBox();
        generatePasswordBtn = new raven.component.Button();
        passwordStrengthStatus1 = new raven.component.PasswordStrengthStatus();
        passwordTxt = new raven.component.PasswordField();

        tableEmployees.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Staff_ID", "Staff_FName", "Staff_LName", "Staff_Username", "Staff_Password", "Staff_Email", "Staff_Access"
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

        emailTxt.setLabelText("EMAIL");
        emailTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailTxtActionPerformed(evt);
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

        comboStaffAccess.setBackground(new java.awt.Color(41, 41, 41));
        comboStaffAccess.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "2", "3" }));
        comboStaffAccess.setSelectedIndex(-1);
        comboStaffAccess.setLabeText("Staff Access");

        generatePasswordBtn.setForeground(new java.awt.Color(15, 45, 132));
        generatePasswordBtn.setText("Generate Password");
        generatePasswordBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        generatePasswordBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                generatePasswordBtnActionPerformed(evt);
            }
        });

        passwordTxt.setEditable(false);
        passwordTxt.setLabelText("PASSWORD");
        passwordTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordTxtActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(passwordStrengthStatus1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(fnameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addComponent(userTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lnameTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 277, Short.MAX_VALUE)
                                    .addComponent(passwordTxt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(emailTxt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(comboStaffAccess, javax.swing.GroupLayout.DEFAULT_SIZE, 277, Short.MAX_VALUE))))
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
                                .addGap(45, 45, 45)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(56, 56, 56)
                                .addComponent(generatePasswordBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(18, 18, 18))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(addBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(clearBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(generatePasswordBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(fnameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(userTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelSearchIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(emailTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lnameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(comboStaffAccess, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(passwordTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(7, 7, 7)
                .addComponent(passwordStrengthStatus1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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

    private void emailTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailTxtActionPerformed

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
        checkAdmin(userTxt.getText());
//        try {            
//            Connection conn = new DBConnection().establishConnection();
//            ResultSet rs;
//            PreparedStatement pst = conn.prepareStatement("INSERT INTO STAFFS(STAFF_FNAME, STAFF_LNAME, STAFF_ACCESS, "
//                + "STAFF_EMAIL, STAFF_USERNAME, STAFF_PASSWORD) values" + "(?, ?, ?, ?, ?, ?)"); 
//            
//            pst.setString(1, fnameTxt.getText());
//            pst.setString(2, lnameTxt.getText());
//            pst.setString(3, comboStaffAccess.getSelectedItem().toString());
//            pst.setString(4, emailTxt.getText());
//            pst.setString(5, userTxt.getText());
//            pst.setString(6, passwordTxt.getText());
//            
//            pst.executeUpdate();
//            updateDB();
//
//            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Add Complete!");
//            
//        } catch (Exception e) {
//            System.out.println(e);
//        }
    }//GEN-LAST:event_addBtnActionPerformed

    // Update Info of Staff
    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel)tableEmployees.getModel();
        int SelectedRows = tableEmployees.getSelectedRow();
        
        try {                  
            int ID = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            
            Connection conn = new DBConnection().establishConnection();
            PreparedStatement pst = conn.prepareStatement("UPDATE STAFFS SET STAFF_FNAME=?, STAFF_LNAME=?, STAFF_ACCESS=?, STAFF_EMAIL=?, STAFF_USERNAME=?, STAFF_PASSWORD=? WHERE STAFF_ID=?"); 
            
            pst.setString(1, fnameTxt.getText());
            pst.setString(2, lnameTxt.getText());
            pst.setString(3, comboStaffAccess.getSelectedItem().toString());
            pst.setString(4, emailTxt.getText());
            pst.setString(5, userTxt.getText());
            pst.setString(6, passwordTxt.getText());
            pst.setInt(7, ID);
             
            pst.executeUpdate();
            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Update Complete!");
            updateDB();
        } catch (Exception e) {
            System.out.println(e);
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    // Search 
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
         } catch (Exception e) {         
         }
     }
    }//GEN-LAST:event_txtSearchKeyReleased

    private void tableEmployeesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableEmployeesMouseClicked

        DefaultTableModel RecordTable = (DefaultTableModel)tableEmployees.getModel();
        int SelectedRows = tableEmployees.getSelectedRow();
        
        fnameTxt.setText(RecordTable.getValueAt(SelectedRows, 1).toString());
        lnameTxt.setText(RecordTable.getValueAt(SelectedRows, 2).toString());       
        userTxt.setText(RecordTable.getValueAt(SelectedRows, 3).toString());
        passwordTxt.setText(RecordTable.getValueAt(SelectedRows, 4).toString());
        emailTxt.setText(RecordTable.getValueAt(SelectedRows, 5).toString());
        comboStaffAccess.setSelectedItem(RecordTable.getValueAt(SelectedRows, 6).toString());     
    }//GEN-LAST:event_tableEmployeesMouseClicked

    // Delete from DB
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
                        emailTxt.setText("");
                        userTxt.setText("");
                        passwordTxt.setText("");
                                               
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

    private void passwordTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordTxtActionPerformed

    private void generatePasswordBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_generatePasswordBtnActionPerformed
        if (fnameTxt.getText().trim().isBlank() && lnameTxt.getText().trim().isBlank() && passwordTxt.getText().trim().isBlank() && userTxt.getText().trim().isBlank()  && emailTxt.getText().trim().isBlank() ) {
           Notifications.getInstance().show(Notifications.Type.WARNING, "Input Credentials First");
        } else {
            passwordTxt.setText(generate_password(fnameTxt.getText(), lnameTxt.getText(), userTxt.getText()));
        }  
    }//GEN-LAST:event_generatePasswordBtnActionPerformed

    @Override
    public boolean formClose() {
        if (fnameTxt.getText().trim().isBlank() && lnameTxt.getText().trim().isBlank() && passwordTxt.getText().trim().isBlank() && userTxt.getText().trim().isBlank()  && emailTxt.getText().trim().isBlank() ) {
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
        passwordTxt.setText("");
         userTxt.setText("");
        emailTxt.setText("");
    }

    public static String generate_password(String fname, String lname, String username) {
        //Randomizers
        Random rand = new Random();
 
        // Setting up formatted strings,special char, and numbers
        String blank_variable = "";
        String initials_phase = lname.toLowerCase() + fname.substring(0, 3).toUpperCase();
        String users_first_phase = username.substring(0, (username.length() /2) - 1);
        String users_last_phase = username.substring((username.length() /2) - 1, username.length() - 1);
 
        // Concatenating strings
        blank_variable += users_last_phase;
        blank_variable += initials_phase;
        blank_variable += users_first_phase;
 
        return blank_variable.concat(String.valueOf(rand.nextInt(99)));
    }
 
    public static void main(String[] args) {
        System.out.println(generate_password("Adrian", "Pueblo", "puebloas"));
    }
    
    // Check if user already exist
    private boolean checkAdmin(String userName) { 
        boolean exists = false; 
        PreparedStatement pst1;
        String Address = "";
        String Email = "";
        
        try {            
            Connection conn = new DBConnection().establishConnection();
            ResultSet rs;
            PreparedStatement pst = conn.prepareStatement("INSERT INTO STAFFS(STAFF_FNAME, STAFF_LNAME, STAFF_ACCESS, "
                + "STAFF_EMAIL, STAFF_USERNAME, STAFF_PASSWORD) values" + "(?, ?, ?, ?, ?, ?)"); 
            String record_exists = ("SELECT STAFF_USERNAME FROM STAFFS WHERE STAFF_USERNAME = ?");
            pst1 = conn.prepareStatement(record_exists);
            
            pst.setString(1, fnameTxt.getText());
            pst.setString(2, lnameTxt.getText());
            pst.setString(3, comboStaffAccess.getSelectedItem().toString());
            pst.setString(4, emailTxt.getText());
            pst.setString(5, userTxt.getText());
            pst.setString(6, passwordTxt.getText());
            
            pst1.setString(1, userName);
            rs = pst1.executeQuery();
            
            if(rs.next()) {
                Notifications.getInstance().show(Notifications.Type.SUCCESS, "Username already Exist!");
                return true;
                
            } else {
                Notifications.getInstance().show(Notifications.Type.SUCCESS, "Add Complete!");
                pst.executeUpdate();
                updateDB(); 
                return false;
            }
        } catch (Exception e) {
            System.out.println(e);
            return true;
        }
    } 
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private raven.component.Button addBtn;
    private raven.component.Button clearBtn;
    private raven.component.ComboBox comboStaffAccess;
    private raven.component.Button deleteBtn;
    private raven.component.TextField emailTxt;
    private raven.component.TextField fnameTxt;
    private raven.component.Button generatePasswordBtn;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel labelSearchIcon;
    private raven.component.TextField lnameTxt;
    private raven.component.PasswordStrengthStatus passwordStrengthStatus1;
    private raven.component.PasswordField passwordTxt;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tableEmployees;
    private javax.swing.JTextField txtSearch;
    private raven.component.Button updateBtn;
    private raven.component.TextField userTxt;
    // End of variables declaration//GEN-END:variables
}
