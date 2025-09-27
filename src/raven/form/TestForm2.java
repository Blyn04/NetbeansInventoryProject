package raven.form;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.Vector;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.PropertySetter;
import raven.alerts.MessageAlerts;
import raven.popup.component.PopupCallbackAction;
import raven.popup.component.PopupController;
import raven.tabbed.TabbedForm;
import raven.toast.Notifications;
import raven.component.Item;
import raven.database.DBConnection;
import raven.event.EventItem;
import static raven.form.EmployeeProfile.name;
import raven.main.Main;
import raven.model.ModelItem;
import raven.swing.ScrollBar;
import raven.swing.MainPanel;
import raven.form.PayOrder;
import static raven.form.PayOrder.name;
import static raven.form.PayOrder.tableOrderPay;
import raven.form.customerForms.AddToCart;
import raven.login.Login;
import raven.tabbed.WindowsTabbed;

/**
 *
 * @author RAVEN
 */
public class TestForm2 extends TabbedForm  {

    private ModelItem itemSelected;    
    private Animator animator;
    private Point animatePoint;
   
    public void setEvent(EventItem event) {
        this.event = event;
    }

    private EventItem event;

    public TestForm2() {
        initComponents();
        scroll.setVerticalScrollBar(new ScrollBar());
        
        //  Animator start form animatePoint to TagetPoint
        animator = PropertySetter.createAnimator(500, mainPanel1, "imageLocation", animatePoint, mainPanel1.getTargetLocation());
        animator.addTarget(new PropertySetter(mainPanel1, "imageSize", new Dimension(180, 120), mainPanel1.getTargetSize()));
        animator.addTarget(new TimingTargetAdapter() {
            @Override
            public void end() {
                mainPanel1.setImageOld(null);
            }
        });
        animator.setResolution(0);
        animator.setAcceleration(.5f);
        animator.setDeceleration(.5f);
        
        testData();
        mainPanel1.setLayout(new BorderLayout());
        txtID.setVisible(false);
    }

    public void addItem(ModelItem data) {
        Item item = new Item();
        item.setData(data);
        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent me) {
                if (SwingUtilities.isLeftMouseButton(me)) {
                    event.itemClick(item, data);
                }
            }
        });
        panelItem1.add(item);
        panelItem1.repaint();
        panelItem1.revalidate();
    }
    
    public void setSelected(Component item) {
        for (Component com : panelItem1.getComponents()) {
            Item i = (Item) com;
            if (i.isSelected()) {
                i.setSelected(false);
            }
        }
        ((Item) item).setSelected(true);
    }

    public void showItem(ModelItem data) {
        lbItemName.setText(data.getItemName());
        txtDescription1.setText(data.getDescription());
        lbBrand.setText(data.getBrandName());
        DecimalFormat df = new DecimalFormat("₱#,##0.00");
        lbPrice.setText(df.format(data.getPrice()));
        txtID.setText(String.valueOf(data.getItemID()));
        txtQuantity.setText(getDatas());
    }


    public Point getPanelItemLocation() {
        Point p = scroll.getLocation();
        return new Point(p.x, p.y - scroll.getViewport().getViewPosition().y);
    }
    
    private void testData() {
        this.setEvent(new EventItem() {
            @Override
            public void itemClick(Component com, ModelItem item) {
                if (itemSelected != null) {
                    mainPanel1.setImageOld(itemSelected.getImage());
                }
                if (itemSelected != item) {
                    if (!animator.isRunning()) {
                        itemSelected = item;
                        animatePoint = getLocationOf(com);
                        mainPanel1.setImage(item.getImage());
                        mainPanel1.setImageLocation(animatePoint);
                        mainPanel1.setImageSize(new Dimension(180, 120));
                        mainPanel1.repaint();
                        setSelected(com);
                        showItem(item);
                        animator.start();
                    }
                }
            }
        });
        int ID = 1;
//        for (int i = 0; i <= 5; i++) {
            this.addItem(new ModelItem(ID++, "Centrum Silver Men 50+ Multivitamin Dietary Supplement Tablets", "Unlock vitality and support your health with Centrum Silver Men 50+ Multivitamin Dietary Supplement Tablets. Specially formulated for men over 50, each tablet provides essential vitamins and minerals to promote bone, heart, and immune health. Stay active, stay sharp – choose Centrum Silver Men 50+ for comprehensive wellness support.", 1150, "Vitamins & Supplements", new ImageIcon(getClass().getResource("/raven/image/items/Centrum.jpg"))));
            this.addItem(new ModelItem(ID++, "First Aid Supplies", " It typically includes bandages, adhesive tape, antiseptics, gloves, scissors, pain relievers, and other basic medical supplies. These items help manage minor injuries, control bleeding, prevent infection, and stabilize patients until professional medical help is available.", 400, "First Aid Supplies", new ImageIcon(getClass().getResource("/raven/image/items/firstaid.jpg"))));
            this.addItem(new ModelItem(ID++, "Excedrin Extra Strength Pain Reliever Caplets", "These active ingredients create a powerful formula with two pain relievers and a booster to offer temporary relief of pain from headaches, colds, premenstrual and menstrual cramps, arthritis, tooth pain and muscle pain.", 500, "Medical & Treatments", new ImageIcon(getClass().getResource("/raven/image/items/Excedrin.png"))));
            this.addItem(new ModelItem(ID++, "NA100 | Piston Nebulizer", "Complete with mouthpieces and masks, and featuring a built-in compartment for accessories, the NA100 offers convenience and versatility for all your respiratory needs.", 2300, "Nebulizers & Aspirators", new ImageIcon(getClass().getResource("/raven/image/items/PistonNebulizer.jpg"))));
            this.addItem(new ModelItem(ID++, "NordicTrack T Series Treadmill", "This treadmill features a 10-inch interactive touchscreen display, a 12% incline, and speeds up to 12 mph. It includes a free 1-year iFit membership for interactive personal training.", 65000, "Mats & Accessories", new ImageIcon(getClass().getResource("/raven/image/items/Treadmill.jpg"))));
            this.addItem(new ModelItem(ID++, "Solgar Biotin Vegetable Capsules", "Solgar Biotin 5000 mcg Capsules promote healthy hair, skin, and nails. Biotin, also known as vitamin B7, plays a crucial role in supporting energy metabolism and maintaining overall wellness.", 700, "Sauna Suits & Suplements", new ImageIcon(getClass().getResource("/raven/image/items/SolgarBiotinVegetable.jpg"))));
            this.addItem(new ModelItem(ID++, "Fitness & Athletics Waist Protector Waist Trimmer", "Fitness & Athletics Waist Trimmer is a great addition to your exercise wear. Strap the waist trimmer and feel the difference as it supports your abdomen, increases body perspiration, and helps lose excess water weight. It provides excellent compression and support to the lower back and abdominal muscles while retaining therapeutic heat.", 350, "Waist Trainers", new ImageIcon(getClass().getResource("/raven/image/items/WaistTrimmer.jpg"))));
            this.addItem(new ModelItem(ID++, "Medicine, Wall, and Slam Ball in 1 - 3kg - 9kg", "Power up your strength training with Element Fitness 3x1 Ball. Enjoy the health benefits of having a multi-purpose 3-in-1 ball that can be used as a medicine ball, slam ball, and wall ball. Perform power boosting exercises of slams, wall ball chest pass, side slam, crunch throws, and many more.", 2899, "Fitness Balls", new ImageIcon(getClass().getResource("/raven/image/items/bola.png"))));
            this.addItem(new ModelItem(ID++, "Ultimate Direction Hydration Vest", "How far will your gear take you? The Timothy Olson Race Vest 3.0 is designed to provide optimum comfort and hydration during a long run or ultra-marathon. Made 2 ounces lighter than before, more form-fitting, more storage up front and with the same capacity.", 2499, "Hydration Packs & Accessories", new ImageIcon(getClass().getResource("/raven/image/items/HydrationVest.jpg"))));
            this.addItem(new ModelItem(ID++, "Shuttlecock - Premium 2.0", "This premium-level shuttlecock is ideal for practice games. Made with eco-friendly materials and durable goose feathers to provide better flight. It can hone your accuracy, flexibility, and precision.", 359, "Badminton Equipment", new ImageIcon(getClass().getResource("/raven/image/items/shuttlecokkokok.png"))));         
//        }
    }

    private Point getLocationOf(Component com) {
        Point p = this.getPanelItemLocation();
        int x = p.x;
        int y = p.y;
        int itemX = com.getX();
        int itemY = com.getY();
        int left = 10;
        int top = 35;
        return new Point(x + itemX + left, y + itemY + top);
    }
    
    public void updateDB() {
        DBConnection dbConnect = new DBConnection();
        int q, i;
        Connection conn;
        ResultSet rs;
        PreparedStatement pst;
        
        try {
            conn = dbConnect.establishConnection();
            pst = conn.prepareStatement("SELECT ORDERS.ORDER_ID, ORDERS.CUSTOMER_ID, ORDERS.PRODUCT_ID, ORDERS.ORDER_QUANTITY\n" +
            "FROM ORDERS\n" +
            "INNER JOIN PAYMENTS ON ORDERS.CUSTOMER_ID = PAYMENTS.CUSTOMER_ID WHERE ORDERS.CUSTOMER_ID =?");
            
            pst.setString(1, String.valueOf(Login.ids));
            rs = pst.executeQuery();

            java.sql.ResultSetMetaData report = rs.getMetaData();
            
            q = report.getColumnCount();
            
            DefaultTableModel RecordTable = (DefaultTableModel)PayOrder.tableOrderPay.getModel();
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

        jPanel1 = new javax.swing.JPanel();
        scroll = new javax.swing.JScrollPane();
        panelItem1 = new raven.swing.PanelItem();
        jPanel2 = new javax.swing.JPanel();
        lbItemName = new javax.swing.JLabel();
        lbPrice = new javax.swing.JLabel();
        lbBrand = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        addCartBtn = new raven.component.Button();
        buyBtn = new raven.component.Button();
        quantitySpinner = new raven.component.Spinner();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescription1 = new javax.swing.JTextArea();
        txtQuantity = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        mainPanel1 = new raven.swing.MainPanel();
        txtID = new javax.swing.JLabel();

        scroll.setViewportView(panelItem1);

        lbItemName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lbItemNameMouseEntered(evt);
            }
        });

        addCartBtn.setForeground(new java.awt.Color(15, 45, 132));
        addCartBtn.setText("Add to Cart");
        addCartBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        addCartBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addCartBtnActionPerformed(evt);
            }
        });

        buyBtn.setForeground(new java.awt.Color(15, 45, 132));
        buyBtn.setText("Buy");
        buyBtn.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        buyBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buyBtnActionPerformed(evt);
            }
        });

        quantitySpinner.setModel(new javax.swing.SpinnerNumberModel(1, 1, 99, 1));
        quantitySpinner.setLabelText("Quantity");

        txtDescription1.setColumns(20);
        txtDescription1.setLineWrap(true);
        txtDescription1.setRows(5);
        jScrollPane1.setViewportView(txtDescription1);

        jLabel1.setText("Quantity:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbItemName, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbBrand, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(addCartBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(buyBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(quantitySpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(27, Short.MAX_VALUE))
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(lbItemName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbPrice)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbBrand)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtQuantity, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(quantitySpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addCartBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buyBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(scroll, javax.swing.GroupLayout.DEFAULT_SIZE, 512, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scroll)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        txtID.setText("jLabel1");

        javax.swing.GroupLayout mainPanel1Layout = new javax.swing.GroupLayout(mainPanel1);
        mainPanel1.setLayout(mainPanel1Layout);
        mainPanel1Layout.setHorizontalGroup(
            mainPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanel1Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(txtID)
                .addContainerGap())
        );
        mainPanel1Layout.setVerticalGroup(
            mainPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanel1Layout.createSequentialGroup()
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(txtID))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(mainPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 753, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(mainPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 526, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void addCartBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addCartBtnActionPerformed
//        WindowsTabbed.getInstance().removeAllTabbe(this);
//        WindowsTabbed.getInstance().addTab("Cart", new AddToCart());         
        checkQuantity();
        passToCart();
    }//GEN-LAST:event_addCartBtnActionPerformed

    private void buyBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buyBtnActionPerformed

        WindowsTabbed.getInstance().removeAllTabbe(this);
        WindowsTabbed.getInstance().addTab("Payment", new PayOrder());      
        checkQuantity();
        passToBuy();
        
    }//GEN-LAST:event_buyBtnActionPerformed

    private void lbItemNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbItemNameMouseEntered
         lbItemName.setToolTipText(lbItemName.getText());
    }//GEN-LAST:event_lbItemNameMouseEntered
    
    public String getDatas() {
        Connection conn;
        Statement st;
        ResultSet rs, rs2;
        PreparedStatement pst, pst1;
        boolean exists = false; 
        
        DBConnection dbConnect = new DBConnection();
        
        try {            
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("SELECT * "
                    +" FROM PRODUCT_AVAILABILITY WHERE PRODUCT_ID ='" + txtID.getText().toString() + "'");
            rs2 = dbConnect.retrieveData("SELECT CAST(SUM(INVENTORY_QUANTITY) AS SIGNED) FROM INVENTORY_ITEMS WHERE PRODUCT_ID ='" + txtID.getText().toString() + "'");
      
            // Check if the user exists 
            if (rs2.next()) { 
              return rs2.getString(1);
            }  
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }
    
    public void updateQuantity() {
        DBConnection dbConnect = new DBConnection();
        Connection conn;
        Statement st;
        ResultSet rs;
        PreparedStatement pst = null;
        
        try {            
            
            conn = dbConnect.establishConnection();
            rs = dbConnect.retrieveData("JOIN * "
                    +" FROM PRODUCT_AVAILABILITY WHERE PRODUCT_ID ='" + txtID.getText().toString() + "'");       
            
            rs = pst.executeQuery();
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    public void checkQuantity() {
        if(Integer.parseInt(txtQuantity.getText()) < Integer.parseInt(quantitySpinner.getValue().toString())) {
            Notifications.getInstance().show(Notifications.Type.ERROR, "Quantity Limit Exceeded");
            
        } 
//        else {
//            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Added!");
//        }
    }
    
    private void passToCart() { 
        try {            
            Connection conn = new DBConnection().establishConnection();
            ResultSet rs;
            PreparedStatement pst = conn.prepareStatement("INSERT INTO CARTS(PRODUCT_ID, CUSTOMER_ID, ITEM_QUANTITY) "
                + "values (?, ?, ?)"); 
            
            pst.setString(1, txtID.getText());
            pst.setString(2, String.valueOf(Login.ids));
            pst.setInt(3, Integer.parseInt(quantitySpinner.getValue().toString()));
            
            pst.executeUpdate();
            
            System.out.println(String.valueOf(Login.ids));
            Notifications.getInstance().show(Notifications.Type.SUCCESS, "Added To Cart!");
            
        } catch (Exception e) {
            System.out.println(e);
        }
    } 
    
    private void passToBuy() { 
        try {            
            Connection conn = new DBConnection().establishConnection();
            ResultSet rs;
            PreparedStatement pst1 = conn.prepareStatement("INSERT INTO ORDERS(CUSTOMER_ID, PRODUCT_ID, ORDER_QUANTITY) "
                + "values (?, ?, ?)"); 
//            PreparedStatement pst2 = conn.prepareStatement("INSERT INTO ORDER_TIMESTAMP(ORDER_ID, ORDER_DATE)"
//                + "values (?, ?)"); 
            PreparedStatement pst3 = conn.prepareStatement("SELECT ORDER_ID FROM ORDERS ORDER BY ORDER_ID DESC LIMIT 1"); 
            
            Timestamp timestamp = new Timestamp(System.currentTimeMillis());
            
            pst1.setString(1, String.valueOf(Login.ids));
            pst1.setString(2, txtID.getText());
            pst1.setInt(3, Integer.parseInt(quantitySpinner.getValue().toString()));
                   
            pst1.executeUpdate();
            
            rs = pst3.executeQuery();
            updateDB();
            
            if(rs.next()) {
//                pst2.setInt(1, rs.getInt("ORDER_ID")+1);               
//                pst2.setTimestamp(2, timestamp);
//                pst2.executeUpdate();
            }
            
            System.out.println(String.valueOf(Login.ids));
            
        } catch (Exception e) {
            System.out.println(e);
        }
    } 
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private raven.component.Button addCartBtn;
    private raven.component.Button buyBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    public static javax.swing.JLabel lbBrand;
    public static javax.swing.JLabel lbItemName;
    public static javax.swing.JLabel lbPrice;
    private raven.swing.MainPanel mainPanel1;
    public static raven.swing.PanelItem panelItem1;
    private raven.component.Spinner quantitySpinner;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTextArea txtDescription1;
    private javax.swing.JLabel txtID;
    private javax.swing.JLabel txtQuantity;
    // End of variables declaration//GEN-END:variables
}
