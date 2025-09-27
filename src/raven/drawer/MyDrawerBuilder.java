package raven.drawer;

import raven.alerts.MessageAlerts;
import raven.drawer.component.SimpleDrawerBuilder;
import raven.drawer.component.footer.SimpleFooterData;
import raven.drawer.component.header.SimpleHeaderData;
import raven.drawer.component.menu.MenuAction;
import raven.drawer.component.menu.MenuEvent;
import raven.drawer.component.menu.MenuValidation;
import raven.drawer.component.menu.SimpleMenuOption;
import raven.form.TestForm;
import raven.form.TestForm2;
import raven.form.AddEmployees;
import raven.form.AssignEmployees;
import raven.form.Transactions;
import raven.form.Customers;
import raven.form.Dashboard;
import raven.form.Delivery;
import raven.form.InventoryStaff;
import raven.form.Payments;
import raven.form.ProductAvailability;
import raven.form.ProductCategoryCust;
import raven.form.ProductCategoryStaff;
import raven.form.ProductInformation;
import raven.form.Products;
import raven.login.Login;
import raven.main.Main;
import raven.popup.component.PopupCallbackAction;
import raven.popup.component.PopupController;
import raven.swing.AvatarIcon;
import raven.tabbed.WindowsTabbed;

/**
 *
 * @author RAVEN
 */
public class MyDrawerBuilder extends SimpleDrawerBuilder {

    public static String name = Login.txtUsername.getText();
    @Override
    public SimpleHeaderData getSimpleHeaderData() {
        System.err.println("Hello my friend " + name);
        return new SimpleHeaderData()
                .setIcon(new AvatarIcon(getClass().getResource("/raven/image/nyantechlogo.png"), 60, 60, 999))
                .setTitle(name);
//                .setDescription("raven@gmail.com");
    }

    @Override
    public SimpleMenuOption getSimpleMenuOption() {
        String menus[][] = {
            {"Dashboard"},
            {"Accounts", "Assign Employees", "Employees", "Customers"},
            {"Transaction"},
            {"Payment"},
            {"Products", "Product Availability", "Product Information", "Product"},
            {"Delivery"},
            {"Logout"}};

//        String icons[] = {
//            "dashboard.svg",
//            "email.svg",
//            "chat.svg",
//            "payment.svg",
//            "products.png",
//            "deliveryinfo.png",
//            "logout.svg"};

        return new SimpleMenuOption()
                .setMenus(menus)
//                .setIcons(icons)
                .setBaseIconPath("raven/drawer/icon")
                .setIconScale(0.45f)
                .addMenuEvent(new MenuEvent() {
                    @Override
                    public void selected(MenuAction action, int index, int subIndex) {
                        if (index == 0) {
                            WindowsTabbed.getInstance().addTab("Dashboard", new Dashboard());
                            
                        } else if (index == 1) {
                            if (subIndex == 1) {
                                WindowsTabbed.getInstance().addTab("Assigning Staff", new AssignEmployees());
                                
                            } else if (subIndex == 2) {
                                WindowsTabbed.getInstance().addTab("Employees", new AddEmployees());
                                
                            } else if (subIndex == 3) {
                                WindowsTabbed.getInstance().addTab("Customers", new Customers());
                                
                            } 
                        
                        } else if (index == 2) {
                            if (subIndex == 0) {
                               WindowsTabbed.getInstance().addTab("Transaction", new Transactions());
                            } 
                        
                        } else if (index == 3) {
                            if (subIndex == 0) {
                               WindowsTabbed.getInstance().addTab("Payments", new Payments());
                            } 
                               
                        } else if (index == 4) {
                            if (subIndex == 1) {
                                WindowsTabbed.getInstance().addTab("Products Availability", new ProductAvailability()); 
                            
                            } else if (subIndex == 2) {
                                WindowsTabbed.getInstance().addTab("Products Information", new ProductInformation());    
                                    
                            } else if (subIndex == 3) {
                                WindowsTabbed.getInstance().addTab("Products", new TestForm2());
                                    
                            }                         
                        } else if(index == 5) {
                            if (subIndex == 0) {
                            WindowsTabbed.getInstance().addTab("Delivery", new Delivery());                        
                            }   
                            
                        } else if (index == 6) {
                                MessageAlerts.getInstance().showMessage("Warning!", "Are you sure you want to Logout?", MessageAlerts.MessageType.WARNING, MessageAlerts.YES_NO_OPTION, new PopupCallbackAction() {
                                @Override
                                public void action(PopupController pc, int i) {
                                    if (i == MessageAlerts.OK_OPTION) {
                                        System.out.println("Click ok");
                                        Main.main.login();
                                    }
                                }
                            }); 
                        }
                        System.out.println("Menu selected " + index + " " + subIndex);
                    }
                })
                .setMenuValidation(new MenuValidation() {
                    @Override
                    public boolean menuValidation(int index, int subIndex) {
//                        if(index==0){
//                            return false;
//                        }else if(index==3){
//                            return false;
//                        }
                        return true;
                    }

                });
    }

    @Override
    public SimpleFooterData getSimpleFooterData() {
        return new SimpleFooterData()
                .setTitle("HealthHaven")
                .setDescription("Version 1.1.0");
    }

    @Override
    public int getDrawerWidth() {
        return 275;
    }
}
