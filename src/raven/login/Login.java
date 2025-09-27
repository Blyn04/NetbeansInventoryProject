package raven.login;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import net.miginfocom.swing.MigLayout;
import raven.database.DBConnection;
import raven.drawer.Drawer;
import raven.drawer.MyDrawerBuilder;
import raven.drawer.MyDrawerBuilderCourier;
import raven.drawer.MyDrawerBuilderEmployee;
import raven.drawer.MyDrawerBuilderCustomer;
import raven.form.ProductCategoryStaff;
import static raven.form.ProductCategoryStaff.addBtn;
import static raven.form.ProductCategoryStaff.deleteBtn;
import static raven.form.ProductCategoryStaff.updateBtn;
import raven.main.Main;
import raven.manager.FormsManager;
import raven.toast.Notifications;

public class Login extends JPanel {
    
    DBConnection db = new DBConnection();
    PreparedStatement pst; 
    Connection sqlConn;
    Statement st;
    ResultSet rs;
    
    public static String names;
    
    public Login() {
        init();
    }

    private void init() {
        setLayout(new MigLayout("fill,insets 20", "[center]", "[center]"));
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        txtUserType = new JRadioButton();
        chRememberMe = new JCheckBox("Remember me");
        cmdLogin = new JButton("Login");
        JPanel panel = new JPanel(new MigLayout("wrap,fillx,insets 35 45 35 45", "fill,250:280"));
        panel.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc:20;"
                + "[light]background:darken(@background,3%);"
                + "[dark]background:lighten(@background,3%)");

        txtPassword.putClientProperty(FlatClientProperties.STYLE, ""
                + "showRevealButton:true");
        cmdLogin.putClientProperty(FlatClientProperties.STYLE, ""
                + "[light]background:darken(@background,10%);"
                + "[dark]background:lighten(@background,10%);"
                + "margin:4,6,4,6;"
                + "borderWidth:0;"
                + "focusWidth:0;"
                + "innerFocusWidth:0");

        cmdLogin.addActionListener((e) -> {
            //  Do action login here            
          String username1 = txtUsername.getText();
          String password1 = txtPassword.getText().toString();
          System.out.println(password1);

            boolean existsCustomer = checkCustomer(username1, password1);
            boolean existsStaff = checkStaff(username1, password1);
            boolean existsAdmin = checkAdmin(username1, password1);
            boolean existCourier = checkCourier(username1, password1);
            
            if(existsCustomer && cust.isSelected()) {
                System.out.println("User exist " + existsCustomer);
                MyDrawerBuilderCustomer myDrawerBuilder = new MyDrawerBuilderCustomer();
                Drawer.getInstance().setDrawerBuilder(myDrawerBuilder);
                names = txtUsername.getText();
                Notifications.getInstance().show(Notifications.Type.SUCCESS, "Login Success! Hello " + names);
                Main.main.showMainForm(); 
                
            } else if (existsStaff && emp.isSelected()) {
                System.out.println("User exist " + existsStaff);
                MyDrawerBuilderEmployee myDrawerBuilder = new MyDrawerBuilderEmployee();
                Drawer.getInstance().setDrawerBuilder(myDrawerBuilder);
                names = txtUsername.getText();
                Notifications.getInstance().show(Notifications.Type.SUCCESS, "Login Success! Hello " + names);
                Main.main.showMainForm();               
            
            } else if(existsAdmin && emp.isSelected()) {
                MyDrawerBuilder myDrawerBuilder = new MyDrawerBuilder();
                Drawer.getInstance().setDrawerBuilder(myDrawerBuilder);
                names = txtUsername.getText();
                Notifications.getInstance().show(Notifications.Type.SUCCESS, "Login Success! Hello " + names);
                Main.main.showMainForm();   
                
            } else if(existCourier && emp.isSelected()) {
                MyDrawerBuilderCourier myDrawerBuilder = new MyDrawerBuilderCourier();
                Drawer.getInstance().setDrawerBuilder(myDrawerBuilder);
                names = txtUsername.getText();
                Notifications.getInstance().show(Notifications.Type.SUCCESS, "Login Success! Hello " + names);
                Main.main.showMainForm();   
                
            } else {
             Notifications.getInstance().show(Notifications.Type.ERROR, "Invalid Credentials");
            }
            clearFields();
        });
        
        
        txtUsername.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Enter your username or email");
        txtPassword.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Enter your password");

        JLabel lbTitle = new JLabel("HealthHaven");
        JLabel description = new JLabel("Please sign in to access your account");
        lbTitle.putClientProperty(FlatClientProperties.STYLE, ""
                + "font:bold +10");
        description.putClientProperty(FlatClientProperties.STYLE, ""
                + "[light]foreground:lighten(@foreground,30%);"
                + "[dark]foreground:darken(@foreground,30%)");

        panel.add(lbTitle);
        panel.add(description);
        panel.add(new JLabel("Username"), "gapy 8");
        panel.add(txtUsername);
        panel.add(new JLabel("Password"), "gapy 8");
        panel.add(txtPassword);
        panel.add(new JLabel("User Type"), "gapy 8");
        panel.add(createTypePanel());
//        panel.add(chRememberMe, "grow 0");
        panel.add(cmdLogin, "gapy 10");
        panel.add(createSignupLabel(), "gapy 10");
        add(panel);
    }

        private Component createSignupLabel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panel.putClientProperty(FlatClientProperties.STYLE, "" +
                "background:null");
        JButton cmdRegister = new JButton("<html><a href=\"#\">Sign up</a></html>");
        cmdRegister.putClientProperty(FlatClientProperties.STYLE, "" +
                "border:3,3,3,3");
        cmdRegister.setContentAreaFilled(false);
        cmdRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cmdRegister.addActionListener(e -> {
            FormsManager.getInstance().showForm(new Register());
        });
        JLabel label = new JLabel("Don't have an account ?");
        label.putClientProperty(FlatClientProperties.STYLE, "" +
                "[light]foreground:lighten(@foreground,30%);" +
                "[dark]foreground:darken(@foreground,30%)");
        panel.add(label);
        panel.add(cmdRegister);
        return panel;
    }
        private Component createTypePanel() {
        JPanel panel = new JPanel(new MigLayout("insets 0"));
        panel.putClientProperty(FlatClientProperties.STYLE, "" +
                "background:null");
        admin = new JRadioButton("Admin");
        emp = new JRadioButton("Employee");
        cust = new JRadioButton("Customer");
        groupType = new ButtonGroup();
        groupType.add(admin);
        groupType.add(emp);
        groupType.add(cust);
        admin.setSelected(true);
//        panel.add(admin);
        panel.add(emp);
        panel.add(cust);
        return panel;
    }
    
    public boolean checkAdmin(String usernameAdmin, String usernamePassword) { 
        Connection conn;
        ResultSet rs;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();
 
        try {            
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("SELECT * FROM STAFFS WHERE STAFF_USERNAME = '" + usernameAdmin + "'" +
                    " AND STAFF_PASSWORD = '" + usernamePassword + "'" +
                    " AND STAFF_ACCESS = '1" + "'");

            // Check if the user exists 
            if (rs.next()) { 
              exists = true; 
              ids = rs.getInt(1);
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
        return exists; 
    } 

    public boolean checkCustomer(String usernameCustomer, String usernamePassword) { 
        Connection conn;
        ResultSet rs;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();
 
        try {            
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("SELECT * FROM CUSTOMERS WHERE CUSTOMER_USERNAME = '" + usernameCustomer + "'" +
                    " AND CUSTOMER_PASSWORD = '" + usernamePassword + "'");

            // Check if the user exists 
            if (rs.next()) { 
              exists = true; 
              ids = rs.getInt(1);
            } 
            
        } catch (Exception e) {
            System.out.println(e);
        }
        return exists; 
    } 
    
    public boolean checkStaff(String usernameStaff, String usernamePassword) { 
        Connection conn;
        ResultSet rs;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();
 
        try {
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("SELECT * FROM STAFFS WHERE STAFF_USERNAME = '" + usernameStaff + "'" +
                    " AND STAFF_PASSWORD = '" + usernamePassword + "'" +
                    " AND STAFF_ACCESS = '2" + "'");

            // Check if the user exists 
            if (rs.next()) { 
              exists = true; 
              ids = rs.getInt(1);
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
        return exists; 
    } 
    
    public boolean checkCourier(String usernameStaff, String usernamePassword) { 
        Connection conn;
        ResultSet rs;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();
 
        try {
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("SELECT * FROM STAFFS WHERE STAFF_USERNAME = '" + usernameStaff + "'" +
                    " AND STAFF_PASSWORD = '" + usernamePassword + "'" +
                    " AND STAFF_ACCESS = '3" + "'");

            // Check if the user exists 
            if (rs.next()) { 
              exists = true; 
              ids = rs.getInt(1);
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
        return exists; 
    } 

    private void clearFields() {
        txtUsername.setText("");
        txtPassword.setText("");
    }
    
    public static int ids;
    public static JTextField txtUsername;
    private JPasswordField txtPassword;
    private JCheckBox chRememberMe;
    private JButton cmdLogin;
    private JRadioButton admin;
    private JRadioButton cust;
    private JRadioButton emp;
    private ButtonGroup groupType;
    private JRadioButton txtUserType;
}
