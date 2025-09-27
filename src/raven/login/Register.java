package raven.login;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.geom.Rectangle2D;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.*;
import net.miginfocom.swing.MigLayout;
import raven.component.PasswordStrengthStatus;
import raven.database.DBConnection;
import raven.manager.FormsManager;
import raven.model.ModelCustomers;
import raven.toast.Notifications;

/**
 *
 * @author Berlene
 */
public class Register extends JPanel {
    public Register() {
        init();
    }
    
    private void init() {
        setLayout(new MigLayout("fill,insets 20", "[center]", "[center]"));
        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtMobileNumber = new JTextField();
        txtUsername = new JTextField();
        txtEmail = new JTextField();
        txtPassword = new JPasswordField();
        txtConfirmPassword = new JPasswordField();
        cmdRegister = new JButton("Sign Up");

        cmdRegister.addActionListener(e -> {
            
            if(txtFirstName.getText().trim().equals("") || txtLastName.getText().trim().equals("") || txtUsername.getText().trim().equals("") || txtMobileNumber.getText().trim().equals("") || txtPassword.getText().toString().trim().equals("") || txtConfirmPassword.getText().toString().trim().equals("")) {
                Notifications.getInstance().show(Notifications.Type.ERROR, "Please Fill up all the fields");
                
            } else {
                if (isMatchPassword()) {
                //  Do something here
                checkAdmin(txtUsername.getText());
                
                } else {
                Notifications.getInstance().show(Notifications.Type.ERROR, "Passwords don't match. Try again!");
                }       
         
            }
        });
        
        passwordStrengthStatus = new PasswordStrengthStatus();

        JPanel panel = new JPanel(new MigLayout("wrap,fillx,insets 35 45 30 45", "[fill,360]"));
        panel.putClientProperty(FlatClientProperties.STYLE, "" +
                "arc:20;" +
                "[light]background:darken(@background,3%);" +
                "[dark]background:lighten(@background,3%)");

        txtFirstName.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "First name");
        txtLastName.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Last name");
        txtMobileNumber.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Mobile Number");
        txtUsername.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Enter your username");
        txtEmail.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Enter your email");
        txtPassword.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Enter your password");
        txtConfirmPassword.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Re-enter your password");
        txtPassword.putClientProperty(FlatClientProperties.STYLE, "" +
                "showRevealButton:true");
        txtConfirmPassword.putClientProperty(FlatClientProperties.STYLE, "" +
                "showRevealButton:true");

        cmdRegister.putClientProperty(FlatClientProperties.STYLE, "" +
                "[light]background:darken(@background,10%);" +
                "[dark]background:lighten(@background,10%);" +
                "borderWidth:0;" +
                "focusWidth:0;" +
                "innerFocusWidth:0");

        JLabel lbTitle = new JLabel("HealthHaven Signup");
        JLabel description = new JLabel("Sign up now and start buying!");
        lbTitle.putClientProperty(FlatClientProperties.STYLE, "" +
                "font:bold +10");
        description.putClientProperty(FlatClientProperties.STYLE, "" +
                "[light]foreground:lighten(@foreground,30%);" +
                "[dark]foreground:darken(@foreground,30%)");

        passwordStrengthStatus.initPasswordField(txtPassword);

        panel.add(lbTitle);
        panel.add(description);
        panel.add(new JLabel("Full Name"), "gapy 10");
        panel.add(txtFirstName, "split 2");
        panel.add(txtLastName);
        panel.add(new JLabel("Mobile Number"), "gapy 10");
        panel.add(txtMobileNumber);
//        panel.add(new JLabel("Gender"), "gapy 8");
//        panel.add(createGenderPanel());
        panel.add(new JSeparator(), "gapy 5 5");
        panel.add(new JLabel("Username                                                                        Email"));
        panel.add(txtUsername, "split 2");
        panel.add(txtEmail);
        panel.add(new JLabel("Password"), "gapy 8");
        panel.add(txtPassword);
        panel.add(passwordStrengthStatus, "gapy 0");
        panel.add(new JLabel("Confirm Password"), "gapy 0");
        panel.add(txtConfirmPassword);
        panel.add(cmdRegister, "gapy 20");
        panel.add(createLoginLabel(), "gapy 10");
        add(panel);
    }
    
    private Component createGenderPanel() {
        JPanel panel = new JPanel(new MigLayout("insets 0"));
        panel.putClientProperty(FlatClientProperties.STYLE, "" +
                "background:null");
        jrMale = new JRadioButton("Male");
        jrFemale = new JRadioButton("Female");
        groupGender = new ButtonGroup();
        groupGender.add(jrMale);
        groupGender.add(jrFemale);
        jrMale.setSelected(true);
        panel.add(jrMale);
        panel.add(jrFemale);
        return panel;
    }

    private Component createLoginLabel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panel.putClientProperty(FlatClientProperties.STYLE, "" +
                "background:null");
        JButton cmdLogin = new JButton("<html><a href=\"#\">Sign in here</a></html>");
        cmdLogin.putClientProperty(FlatClientProperties.STYLE, "" +
                "border:3,3,3,3");
        cmdLogin.setContentAreaFilled(false);
        cmdLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cmdLogin.addActionListener(e -> {
            FormsManager.getInstance().showForm(new Login());
        });
        JLabel label = new JLabel("Already have an account ?");
        label.putClientProperty(FlatClientProperties.STYLE, "" +
                "[light]foreground:lighten(@foreground,30%);" +
                "[dark]foreground:darken(@foreground,30%)");
        panel.add(label);
        panel.add(cmdLogin);
        return panel;
    }

    public boolean isMatchPassword() {
        String password = String.valueOf(txtPassword.getPassword());
        String confirmPassword = String.valueOf(txtConfirmPassword.getPassword());
        return password.equals(confirmPassword);
    }
    
    private boolean checkAdmin(String userName) { 
        boolean exists = false; 
        PreparedStatement pst1;
        String Address = "";
        String Email = "";
//        String sql1 = "INSERT INTO CUSTOMER VALUES ('"+txtFirstName+"','"+txtLastName+"','"+Address+"','"+txtMobileNumber+","+txtUsername+","+txtPassword+","+Email+"')";
        
        try {            
            Connection conn = new DBConnection().establishConnection();
            ResultSet rs;
            PreparedStatement pst = conn.prepareStatement("INSERT INTO CUSTOMERS(CUSTOMER_FNAME, CUSTOMER_LNAME, CUSTOMER_ADDRESS, "
                + "CUSTOMER_MOBILE, CUSTOMER_USERNAME, CUSTOMER_PASSWORD, CUSTOMER_EMAIL) values" + "(?, ?, ?, ?, ?, ?, ?)"); 
            String record_exists = ("SELECT CUSTOMER_USERNAME FROM CUSTOMERS WHERE CUSTOMER_USERNAME = ?");
            pst1 = conn.prepareStatement(record_exists);
            
            pst.setString(1, txtFirstName.getText());
            pst.setString(2, txtLastName.getText());
            pst.setString(3, "Blank");
            pst.setString(4, txtMobileNumber.getText());
            pst.setString(5, txtUsername.getText());
            pst.setString(6, txtPassword.getText());
            pst.setString(7, txtEmail.getText());
            
            pst1.setString(1, userName);
            rs = pst1.executeQuery();
            
            if(rs.next()) {
                Notifications.getInstance().show(Notifications.Type.SUCCESS, "Username already Exist!");
                return true;
                
            } else {
                Notifications.getInstance().show(Notifications.Type.SUCCESS, "Registraion Complete!");
                pst.executeUpdate();
                return false;
            }
        } catch (Exception e) {
            System.out.println(e);
            return true;
        }
    } 

    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtMobileNumber;
    private JTextField txtEmail;
    private JRadioButton jrMale;
    private JRadioButton jrFemale;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private ButtonGroup groupGender;
    private JButton cmdRegister;
    private PasswordStrengthStatus passwordStrengthStatus;
}
