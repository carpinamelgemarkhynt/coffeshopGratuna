
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.Vector;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.text. JTextComponent;





public class menulist extends javax.swing.JFrame  {
    private Map<String, Integer> stock; 
    
    private String orderType = ""; // This is our new variable

    public menulist() {
        
         initComponents();
         reset.setEnabled(false);     
         loadStockFromFile();



        
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(30);
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(200);
        
    
        
       

        // When the TAKE OUT button is clicked
        takeout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                orderType = "Take Out";  // Store value here, not in the button variable
                updateReceipt();
            }
        }); dinein.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                orderType = "Dine In";
                updateReceipt();
            }
        });
        }
    private void loadStockFromFile() {
   stock = StockManager.loadStock();


    q1.setText(String.valueOf(stock.getOrDefault("OreaDeCaffe", 0)));
    q2.setText(String.valueOf(stock.getOrDefault("Creamelaty", 0)));
    q3.setText(String.valueOf(stock.getOrDefault("UbeLate", 0)));
    q4.setText(String.valueOf(stock.getOrDefault("AvocaGedo", 0)));
    q10.setText(String.valueOf(stock.getOrDefault("StrawVery", 0)));
    q11.setText(String.valueOf(stock.getOrDefault("MuChocoLte", 0)));
  q12.setText(String.valueOf(stock.getOrDefault("BlackMamba", 0)));
 q13.setText(String.valueOf(stock.getOrDefault("MelonICEtea", 0)));
    q14.setText(String.valueOf(stock.getOrDefault("MiloDeCaffe", 0)));
}// --- paste this inside menulist class, but OUTSIDE any other method/constructor ---
private int getTableQuantity(String itemName) {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    for (int i = 0; i < model.getRowCount(); i++) {
        if (model.getValueAt(i, 1).equals(itemName)) {
            return Integer.parseInt(model.getValueAt(i, 2).toString());
        }
    }
    return 0;
}



// Load stock from text file
private Map<String, Integer> loadStock() {
    return StockManager.loadStock();
}

// Save stock back to text file
private void saveStock(Map<String, Integer> stock) {
    StockManager.saveStock(stock);
}



// Add or update item in the table (+ button)
private void addOrUpdateTable(String itemName, double price) {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    boolean found = false;
    for (int i = 0; i < model.getRowCount(); i++) {
        if (model.getValueAt(i, 1).equals(itemName)) {
            int currentQty = Integer.parseInt(model.getValueAt(i, 2).toString());
            model.setValueAt(currentQty + 1, i, 2);
            found = true;
            break;
        }
    }
    if (!found) {
        model.addRow(new Object[]{model.getRowCount() + 1, itemName, 1, price});
    }
}

// Reduce quantity or remove row (– button)
private void reduceTableQuantity(String itemName) {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    for (int i = 0; i < model.getRowCount(); i++) {
        if (model.getValueAt(i, 1).equals(itemName)) {
            int qty = Integer.parseInt(model.getValueAt(i, 2).toString());
            if (qty > 1) {
                model.setValueAt(qty - 1, i, 2);
            } else {
                model.removeRow(i);
            }
            break;
        }
    }
}// 🧾 Save Sales Record Helper Method
private void saveSalesRecord(String dateTime, String itemName, int qty, double price, double total, String paymentType, String orderType) {
    try {
        java.io.FileWriter writer = new java.io.FileWriter("SalesHistory.txt", true); // append mode
        writer.write("Date/Time: " + dateTime + "\n");
        writer.write("Item: " + itemName + "\n");
        writer.write("Qty: " + qty + "\n");
        writer.write("Price: ₱" + String.format("%.2f", price) + "\n");
        writer.write("Total: ₱" + String.format("%.2f", total) + "\n");
        writer.write("Payment: " + paymentType + "\n");
        writer.write("Order Type: " + orderType + "\n");
        writer.write("-------------------------------\n");
        writer.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
}





    


          
    
    public void updateReceipt() {
            try {
         a.setText("                          GraTuNa Coffee Shop \n");
         a.setText(a.getText()+ "                       8105, Brgy. San Francisco\n");
         a.setText(a.getText()+ "                     Panabo City, Davao del Norte\n");
         a.setText(a.getText()+ "                             +9168344145\n");
         a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n");
       a.setText(a.getText() + "       QUANTITY\tCOFFEE   \tPRICE" +"\n");
         a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n");
         DefaultTableModel df = (DefaultTableModel)jTable1.getModel();
         
         for (int i = 0; i < jTable1.getRowCount(); i++){
            
            String Name = df.getValueAt(i,1).toString(); //,GraTuNa Coffee Shop,, 8105, Brgy. San Francisco
            String Quantity = df.getValueAt(i,2).toString();
            String Price = df.getValueAt(i,3).toString();
            
           a.setText(a.getText() +"               "+ Quantity+"       \t" + Name+      "\t"  + Price + "\n");
        }
            a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n");
            a.setText(a.getText() + "Sub Total : " + mel.getText() + "\n");
            
            a.setText(a.getText() + "Cash        : " + bayad.getText() + "\n"); 
            
            a.setText(a.getText() + "Balance   : " + car.getText() + "\n");  
            
            a.setText(a.getText() + "Tax           : " + tax.getText() + "\n");  
            
            a.setText(a.getText()  + "Payment Method : " + paymethod.getSelectedItem() + "\n");
            
            if (orderType.equals("Take Out")) {
                a.setText(a.getText() + "Order Type : Take Out\n");
            } else if (orderType.equals("Dine In")) {
                a.setText(a.getText() + "Order Type : Dine In\n");
            }
            a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n"); 
            a.setText(a.getText()+ "     Thank you for your order!! Balik balik Puhon...!\n"); 
            a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n"); 
            
           
            
         
       } catch(Exception e){
               
           
          
       }   
         
    }
    
    
    
   
public void updateTotal() {
    
    double total = 0;

    for (int i = 0; i < jTable1.getRowCount(); i++) {
        double price = Double.parseDouble(jTable1.getValueAt(i, 3).toString());
        
        total += price;
    }

    DecimalFormat df = new DecimalFormat("0.00");
    mel.setText(df.format(total)); // mel = your TOTAL textfield
    car.setText(df.format(total));
    
    
}


    
   public void calculateTotal() {
      double total = 0;
      DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();

      for (int i = 0; i < dt.getRowCount(); i++) {
        int qty = Integer.parseInt(dt.getValueAt(i, 2).toString());
        double price = Double.parseDouble(dt.getValueAt(i, 3).toString());
        total += qty * price; // quantity × unit price
        
    }

    mel.setText(String.format("%.2f", total));
    car.setText(String.format("%.2f", total)); 
  
   
    
    
    
    updateReceipt();
   
    
}
     public void takii() {
      double total = 0;
      DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();

      for (int i = 0; i < dt.getRowCount(); i++) {
        int qty = Integer.parseInt(dt.getValueAt(i, 2).toString());
        double price = Double.parseDouble(dt.getValueAt(i, 3).toString());
        total += qty * price * 0.12; // quantity × unit price
        
    }
       tax.setText(String.format("%.2f", total)); 
       updateReceipt();
       
       
     }
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(menulist.class.getName());

    /**
     * Creates new form menulist
     */
   
    
    

    public void addtable (int Id , String Name, int Quantity, Double Price){
         DefaultTableModel dt = (DefaultTableModel)jTable1.getModel();
         
         DecimalFormat df = new DecimalFormat("00.00");

    
    for(int row = 0; row < jTable1.getRowCount(); row++) {
        if (Name.equals(jTable1.getValueAt(row,1).toString())) {
            dt.removeRow(row);
            break;
        }
    }

    // FIX: Insert unit price, not total price
    String unitPrice = df.format(Price);

    Vector v = new Vector();
    v.add(Id);
    v.add(Name);
    v.add(Quantity);
    v.add(Price); 
   

    dt.addRow(v);

   
    calculateTotal();
}
    public void cal(){
        int numOfRow = jTable1.getRowCount();
        double tot = 0.0;
        
        for (int i = 0; i < numOfRow;i++){
            double value = Double.valueOf(jTable1.getValueAt(i,3).toString());
            
            tot += value;
            
        }
        DecimalFormat df = new DecimalFormat ("00.00");
        mel.setText(df.format(tot));
        tax.setText(df.format(tot));
        
        
        mel.setEditable(false);
       
        calculateTotal();

        
       
    }  
    
  

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jPanel1 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        q2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jButton21 = new javax.swing.JButton();
        jButton22 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        q3 = new javax.swing.JLabel();
        q1 = new javax.swing.JLabel();
        jButton25 = new javax.swing.JButton();
        jButton26 = new javax.swing.JButton();
        q4 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        q10 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        q11 = new javax.swing.JLabel();
        jButton15 = new javax.swing.JButton();
        q12 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jButton16 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        q13 = new javax.swing.JLabel();
        jButton17 = new javax.swing.JButton();
        q14 = new javax.swing.JLabel();
        jButton18 = new javax.swing.JButton();
        jLabel25 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        print = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        bayad = new javax.swing.JTextField();
        mel = new javax.swing.JTextField();
        car = new javax.swing.JTextField();
        paymethod = new javax.swing.JComboBox<>();
        jButton11 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        reset = new javax.swing.JButton();
        tax = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        a = new javax.swing.JTextArea();
        jLabel26 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel32 = new javax.swing.JLabel();
        takeout = new javax.swing.JButton();
        dinein = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jLabel27 = new javax.swing.JLabel();

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton2.setText("+");
        jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton2MouseClicked(evt);
            }
        });
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 170, -1, -1));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("MENU LIST");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 10, -1, -1));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(823, 62, -1, 100));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText(" MiloDeCaffe");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 390, 107, -1));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText(" AvocaGedo");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 101, -1));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("BlackMamba");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 390, 117, -1));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText(" MelonICEtea");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 390, 107, -1));

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText("   StrawVery");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 220, 107, -1));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setText("  MuChocoLte");
        jPanel1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 220, 107, -1));

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText(" Creamelaty");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 40, -1, -1));

        jLabel14.setBackground(new java.awt.Color(255, 153, 102));
        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("      UbeLate");
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 40, -1, -1));

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("OreaDeCaffe");
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, -1, -1));

        q2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        q2.setText("0");
        q2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                q2MouseClicked(evt);
            }
        });
        jPanel1.add(q2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 180, 90, -1));

        jButton1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton1.setText("-");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 170, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/aa (1).jpg"))); // NOI18N
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(142, 62, 136, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/creamyLaty.jpg"))); // NOI18N
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 62, -1, -1));
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(414, 72, -1, -1));

        jLabel16.setBackground(new java.awt.Color(204, 204, 255));
        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Ubelate.jpg"))); // NOI18N
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(296, 62, 108, -1));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/AvocaGedo.jpg"))); // NOI18N
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 236, -1, -1));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/image.jpg"))); // NOI18N
        jPanel1.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(142, 236, 136, 104));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/image (1).jpg"))); // NOI18N
        jPanel1.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(296, 240, 107, -1));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/melon.jpg"))); // NOI18N
        jPanel1.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 410, 141, -1));
        jPanel1.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 579, -1, -1));
        jPanel1.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 707, -1, -1));

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/MiloCaffe.jpg"))); // NOI18N
        jPanel1.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 410, 113, -1));

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/blackmamba.jpg"))); // NOI18N
        jPanel1.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 410, -1, -1));

        jButton21.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton21.setText("+");
        jButton21.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton21MouseClicked(evt);
            }
        });
        jButton21.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton21ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton21, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 350, -1, -1));

        jButton22.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton22.setText("-");
        jButton22.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton22MouseClicked(evt);
            }
        });
        jButton22.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton22ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton22, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 350, -1, -1));

        jButton3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton3.setText("-");
        jButton3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton3MouseClicked(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 170, -1, -1));

        jButton13.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton13.setText("+");
        jButton13.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton13MouseClicked(evt);
            }
        });
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 170, -1, -1));

        q3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        q3.setText("0");
        q3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                q3MouseClicked(evt);
            }
        });
        jPanel1.add(q3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, 80, -1));

        q1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        q1.setText("0");
        q1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                q1MouseClicked(evt);
            }
        });
        jPanel1.add(q1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 360, 90, 20));

        jButton25.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton25.setText("+");
        jButton25.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton25MouseClicked(evt);
            }
        });
        jButton25.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton25ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton25, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));

        jButton26.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton26.setText("-");
        jButton26.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton26MouseClicked(evt);
            }
        });
        jButton26.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton26ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton26, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 170, -1, -1));

        q4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        q4.setForeground(new java.awt.Color(255, 255, 255));
        q4.setText("0");
        q4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                q4MouseClicked(evt);
            }
        });
        jPanel1.add(q4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 180, 90, -1));

        jButton4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton4.setText("+");
        jButton4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton4MouseClicked(evt);
            }
        });
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 350, -1, -1));

        q10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        q10.setText("0");
        q10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                q10MouseClicked(evt);
            }
        });
        jPanel1.add(q10, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 360, 80, -1));

        jButton5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton5.setText("-");
        jButton5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton5MouseClicked(evt);
            }
        });
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 350, -1, -1));

        jButton6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton6.setText("-");
        jButton6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton6MouseClicked(evt);
            }
        });
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 350, -1, -1));

        jButton14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton14.setText("+");
        jButton14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton14MouseClicked(evt);
            }
        });
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 350, -1, -1));

        q11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        q11.setText("0");
        q11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                q11MouseClicked(evt);
            }
        });
        jPanel1.add(q11, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 360, 60, -1));

        jButton15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton15.setText("+");
        jButton15.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton15MouseClicked(evt);
            }
        });
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 520, -1, -1));

        q12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        q12.setForeground(new java.awt.Color(255, 255, 255));
        q12.setText("0");
        q12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                q12MouseClicked(evt);
            }
        });
        jPanel1.add(q12, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 530, 110, -1));

        jButton7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton7.setText("-");
        jButton7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton7MouseClicked(evt);
            }
        });
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 520, -1, -1));

        jButton16.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton16.setText("+");
        jButton16.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton16MouseClicked(evt);
            }
        });
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton16, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 520, -1, -1));

        jButton12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton12.setText("-");
        jButton12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton12MouseClicked(evt);
            }
        });
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 520, -1, -1));

        q13.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        q13.setForeground(new java.awt.Color(255, 255, 255));
        q13.setText("0");
        q13.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                q13MouseClicked(evt);
            }
        });
        jPanel1.add(q13, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 530, 70, -1));

        jButton17.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton17.setText("+");
        jButton17.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton17MouseClicked(evt);
            }
        });
        jButton17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton17ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton17, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 520, -1, -1));

        q14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        q14.setText("0");
        q14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                q14MouseClicked(evt);
            }
        });
        jPanel1.add(q14, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 530, 60, -1));

        jButton18.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton18.setText("-");
        jButton18.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton18MouseClicked(evt);
            }
        });
        jButton18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton18ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton18, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 520, -1, -1));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/image (2).jpg"))); // NOI18N
        jPanel1.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 420, 570));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 10, 428, 580));

        jTable1.setBackground(new java.awt.Color(255, 153, 0));
        jTable1.setFont(new java.awt.Font("DialogInput", 1, 18)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Name", "Quantity", "Price(₱)"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 20, 430, 320));

        jPanel5.setBackground(new java.awt.Color(255, 102, 0));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        print.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        print.setText("Print");
        print.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                printMouseClicked(evt);
            }
        });
        print.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printActionPerformed(evt);
            }
        });
        jPanel5.add(print, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 70, 110, 30));

        jButton10.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton10.setText("Pay");
        jButton10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton10MouseClicked(evt);
            }
        });
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, 110, 30));

        bayad.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        bayad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bayadMouseClicked(evt);
            }
        });
        bayad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bayadActionPerformed(evt);
            }
        });
        bayad.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                bayadKeyTyped(evt);
            }
        });
        jPanel5.add(bayad, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 40, 140, 30));

        mel.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        mel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                melMouseClicked(evt);
            }
        });
        mel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                melKeyTyped(evt);
            }
        });
        jPanel5.add(mel, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 10, 140, 30));

        car.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        car.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                carMouseClicked(evt);
            }
        });
        jPanel5.add(car, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 100, 140, 30));

        paymethod.setFont(new java.awt.Font("Tahoma", 1, 8)); // NOI18N
        paymethod.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "      PAY METHOD", "GCash", "Maya", "Bank Transfer", "Cash" }));
        paymethod.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                paymethodMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                paymethodMouseReleased(evt);
            }
        });
        paymethod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paymethodActionPerformed(evt);
            }
        });
        jPanel5.add(paymethod, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 40, 110, 30));

        jButton11.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton11.setText("Delete");
        jButton11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton11MouseClicked(evt);
            }
        });
        jPanel5.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 100, 110, 30));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setText("TOTAL :");
        jPanel5.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, -1, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setText("CASH :");
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, -1, -1));

        jLabel28.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel28.setText("BALANCE :");
        jPanel5.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        reset.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        reset.setText("Reset");
        reset.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                resetMouseClicked(evt);
            }
        });
        jPanel5.add(reset, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 130, 110, 30));

        tax.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        tax.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                taxMouseClicked(evt);
            }
        });
        jPanel5.add(tax, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 70, 140, 30));

        jLabel31.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel31.setText("TAX :");
        jPanel5.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 70, -1, -1));

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 340, 430, 170));

        a.setColumns(20);
        a.setRows(5);
        a.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                aAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jScrollPane3.setViewportView(a);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 20, 294, 580));

        jLabel26.setText("jLabel26");
        getContentPane().add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 60, -1, -1));

        jLabel30.setText("jLabel30");
        getContentPane().add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 270, -1, 60));

        jLabel29.setText("jLabel29");
        getContentPane().add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 170, -1, -1));

        jPanel4.setBackground(new java.awt.Color(255, 102, 51));

        jLabel32.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel32.setText("Type Of Order ");

        takeout.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        takeout.setText("TAKE OUT");
        takeout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                takeoutMouseClicked(evt);
            }
        });

        dinein.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        dinein.setText("DINE IN");
        dinein.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dineinActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(102, 102, 102)
                .addComponent(takeout, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(dinein, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(90, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel32)
                .addGap(105, 105, 105))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jLabel32)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(takeout, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dinein, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 510, 430, 80));

        jButton8.setBackground(new java.awt.Color(255, 204, 204));
        jButton8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton8.setText("[ BACK ]");
        jButton8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton8MouseClicked(evt);
            }
        });
        getContentPane().add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 600, 110, 30));

        jButton9.setBackground(new java.awt.Color(255, 204, 204));
        jButton9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton9.setText("[ LOG OUT ]");
        jButton9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton9MouseClicked(evt);
            }
        });
        getContentPane().add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 600, 110, 30));

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/image (3).jpg"))); // NOI18N
        jLabel27.setText("jLabel27");
        getContentPane().add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1250, 720));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton10MouseClicked
   if (paymethod.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(null, "Please select a payment method!");
        paymethod.requestFocus();
        return;
    }
    if (orderType.equals("")) {
        JOptionPane.showMessageDialog(null, "Please select ORDER TYPE (Take Out or Dine In)!");
        return;
    }
    if (mel.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Total amount is missing! Please add items first.");
        return;
    }

    try {   
        double tot = Double.parseDouble(mel.getText());
        double paid = Double.parseDouble(bayad.getText());

        if (paid < tot) {
            JOptionPane.showMessageDialog(null, "Insufficient Cash!");
            return;          
        }

        double balance = paid - tot;
        DecimalFormat fd = new DecimalFormat("0.00");
        car.setText(fd.format(balance));
        car.setEditable(false);
        updateReceipt();

        // 🧾 Record sales after successful payment
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        String paymentType = paymethod.getSelectedItem().toString();
        String dateTime = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());

        for (int i = 0; i < model.getRowCount(); i++) {
            String itemName = model.getValueAt(i, 1).toString();
            int qty = Integer.parseInt(model.getValueAt(i, 2).toString());
            double price = Double.parseDouble(model.getValueAt(i, 3).toString());
            double itemTotal = price * qty;

            saveSalesRecord(dateTime, itemName, qty, price, itemTotal, paymentType, orderType);
        }

        JOptionPane.showMessageDialog(null, "Payment successful and sales recorded!");

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Please enter a valid cash amount.");
        bayad.requestFocus(); 
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error saving sales record: " + e.getMessage());
    

}

    print.setEnabled(true);   // allow PRINT
    reset.setEnabled(false);  // still disable RESET
    
    }//GEN-LAST:event_jButton10MouseClicked

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
       
    }//GEN-LAST:event_jButton10ActionPerformed

    private void bayadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bayadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bayadActionPerformed

    private void bayadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bayadMouseClicked
    
       
    }//GEN-LAST:event_bayadMouseClicked

    private void printMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_printMouseClicked
 if (paymethod.getSelectedIndex() == 0) { // assuming 0 = "Select method"
        JOptionPane.showMessageDialog(null, "Please select a payment method!");
        paymethod.requestFocus();
        return;
 }if (orderType.equals("")) {
    JOptionPane.showMessageDialog(null, "Please select ORDER TYPE (Take Out or Dine In)!");
    return;
 }
    try {   
        
        double tot = Double.parseDouble(mel.getText());
        double paid = Double.parseDouble(bayad.getText());

        if (paid < tot) {
            JOptionPane.showMessageDialog(null, "Insufficient Cash!");
            return;
        }

        double balance = paid - tot;
        DecimalFormat fd = new DecimalFormat("0.00");
        car.setText(fd.format(balance));
        car.setEditable(false);
        updateReceipt();

    
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Please enter a valid cash amount.");
        bayad.requestFocus();
        return;
        
       
    }      try {
         a.setText("                          GraTuNa Coffee Shop \n");
         a.setText(a.getText()+ "                       8105, Brgy. San Francisco\n");
         a.setText(a.getText()+ "                     Panabo City, Davao del Norte\n");
         a.setText(a.getText()+ "                             +9168344145\n");
         a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n");
         a.setText(a.getText() + "                Item    \tQuantity\tPrice" +"\n");
         a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n");
         DefaultTableModel df = (DefaultTableModel)jTable1.getModel();
         
         for (int i = 0; i < jTable1.getRowCount(); i++){
            
            String Name = df.getValueAt(i,1).toString(); //,GraTuNa Coffee Shop,, 8105, Brgy. San Francisco
            String Quantity = df.getValueAt(i,2).toString();
            String Price = df.getValueAt(i,3).toString();
            
            a.setText(a.getText() +"                    "+ Quantity+"\t" + Name+"\t"  + Price + "\n");
        }
            a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n");
            a.setText(a.getText() + "Sub Total : " + mel.getText() + "\n");
            a.setText(a.getText() + "Cash        : " + bayad.getText() + "\n"); 
            a.setText(a.getText() + "Balance   : " + car.getText() + "\n");  
            a.setText(a.getText()  + "Payment Method : " + paymethod.getSelectedItem() + "\n");
            a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n"); 
            a.setText(a.getText()+ "     Thank you for your order!! Balik balik Puhon...!\n"); 
            a.setText(a.getText()+ " - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -\n"); 
            
           
            
         a.print();
       } catch(Exception e){
           System.out.println(e);    
           
          
       }    JOptionPane.showMessageDialog(null, "Receipt Printed!");
                reset.setEnabled(true); // enable RESET a
        
               
    }//GEN-LAST:event_printMouseClicked

    private void melMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_melMouseClicked
   mel.setEditable(false);
   
    }//GEN-LAST:event_melMouseClicked

    private void bayadKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_bayadKeyTyped
                                   
    char c = evt.getKeyChar();

    // Allow numbers and one decimal point only
    if (!Character.isDigit(c) && c != '.') {
        evt.consume(); // Block input
    }


    }//GEN-LAST:event_bayadKeyTyped

    private void melKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_melKeyTyped
                                   
    char c = evt.getKeyChar();
    
    if (!Character.isDigit(c) && c != '.') {
        evt.consume();
    }


    }//GEN-LAST:event_melKeyTyped

    private void paymethodMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paymethodMouseReleased
      
    }//GEN-LAST:event_paymethodMouseReleased

    private void paymethodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paymethodActionPerformed
    

    }//GEN-LAST:event_paymethodActionPerformed

    private void printActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_printActionPerformed

    private void paymethodMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paymethodMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_paymethodMouseClicked

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jTable1MouseClicked

    private void aAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_aAncestorAdded
        a.setEditable(false);
    }//GEN-LAST:event_aAncestorAdded

    private void jButton11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton11MouseClicked
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow >= 0) {
            model.removeRow(selectedRow);

            calculateTotal(); // update total after delete
        } else {
            JOptionPane.showMessageDialog(null, "Select an item to delete!");
        }

    }//GEN-LAST:event_jButton11MouseClicked

    private void carMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_carMouseClicked
        car.setEditable(false);
    }//GEN-LAST:event_carMouseClicked

    private void takeoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_takeoutMouseClicked
       
    }//GEN-LAST:event_takeoutMouseClicked

    private void dineinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dineinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dineinActionPerformed

    private void resetMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_resetMouseClicked
 if(reset.isEnabled() == false){
        JOptionPane.showMessageDialog(null, "Please complete PAY and PRINT process first!");
        return;
    }

    // If allowed → go back to first JFrame
    this.dispose();
    NewJFrame first = new NewJFrame();
    first.setVisible(true);                                
     
    }//GEN-LAST:event_resetMouseClicked

    private void taxMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_taxMouseClicked
        tax.setEditable(false);        // TODO add your handling code here:
    }//GEN-LAST:event_taxMouseClicked

    private void q3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_q3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_q3MouseClicked

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton13MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton13MouseClicked
        Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("UbeLate", 0);

        if (currentStock > 0) {
            // ↓ Decrease stock since we’re ordering one
            currentStock--;
            stock.put("UbeLate", currentStock);
            saveStock(stock);

            q3.setText(String.valueOf(currentStock)); // update stock label

            // ↓ Add 1 to table quantity
            addOrUpdateTable("UbeLate", 115.03);
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Out of stock na ang UbeLate!",
                "Stock Warning",
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton13MouseClicked

    private void jButton3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseClicked

        Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("UbeLate", 0);
        int tableQty = getTableQuantity("UbeLate");

        if (tableQty > 0) {
            // Add back stock only up to admin limit
            currentStock++;
            stock.put("UbeLate", currentStock);
            saveStock(stock);

            q3.setText(String.valueOf(currentStock));

            reduceTableQuantity("UbeLate");
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Wala kay UbeLate sa order list!",
                "Notice",
                JOptionPane.INFORMATION_MESSAGE);
        } // TODO add your handling code here:
    }//GEN-LAST:event_jButton3MouseClicked

    private void jButton22MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton22MouseClicked
        Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("AvocaGedo", 0);
        int tableQty = getTableQuantity("AvocaGedo");

        if (tableQty > 0) {
            // Add back stock only up to admin limit
            currentStock++;
            stock.put("AvocaGedo", currentStock);
            saveStock(stock);

            q1.setText(String.valueOf(currentStock));

            reduceTableQuantity("AvocaGedo");
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Wala kay AvocaGedo sa order list!",
                "Notice",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton22MouseClicked

    private void jButton21ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton21ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton21ActionPerformed

    private void jButton21MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton21MouseClicked
       Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("AvocaGedo", 0);

        if (currentStock > 0) {
            // ↓ Decrease stock since we’re ordering one
            currentStock--;
            stock.put("AvocaGedo", currentStock);
            saveStock(stock);

            q1.setText(String.valueOf(currentStock)); // update stock label

            // ↓ Add 1 to table quantity
            addOrUpdateTable("AvocaGedo", 103.01);
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Out of stock na ang AvocaGedo!",
                "Stock Warning",
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton21MouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("Creamelaty", 0);
        int tableQty = getTableQuantity("Creamelaty");

        if (tableQty > 0) {
            // Add back stock only up to admin limit
            currentStock++;
            stock.put("Creamelaty", currentStock);
            saveStock(stock);

            q2.setText(String.valueOf(currentStock));

            reduceTableQuantity("Creamelaty");
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Wala kay Creamelaty sa order list!",
                "Notice",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton1MouseClicked

    private void q2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_q2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_q2MouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseClicked
        Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("Creamelaty", 0);

        if (currentStock > 0) {
            // ↓ Decrease stock since we’re ordering one
            currentStock--;
            stock.put("Creamelaty", currentStock);
            saveStock(stock);

            q2.setText(String.valueOf(currentStock)); // update stock label

            // ↓ Add 1 to table quantity
            addOrUpdateTable("Creamelaty", 89.02);
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Out of stock na ang Creamelaty!",
                "Stock Warning",
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton2MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void q1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_q1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_q1MouseClicked

    private void jButton25MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton25MouseClicked
       Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("OreaDeCaffe", 0);

        if (currentStock > 0) {
            // ↓ Decrease stock since we’re ordering one
            currentStock--;
            stock.put("OreaDeCaffe", currentStock);
            saveStock(stock);

            q4.setText(String.valueOf(currentStock)); // update stock label

            // ↓ Add 1 to table quantity
            addOrUpdateTable("OreaDeCaffe", 91.02);
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Out of stock na ang OreaDeCaffe!",
                "Stock Warning",
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton25MouseClicked

    private void jButton25ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton25ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton25ActionPerformed

    private void jButton26MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton26MouseClicked
     Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("OreaDeCaffe", 0);
        int tableQty = getTableQuantity("OreaDeCaffe");

        if (tableQty > 0) {
            // Add back stock only up to admin limit
            currentStock++;
            stock.put("OreaDeCaffe", currentStock);
            saveStock(stock);

            q4.setText(String.valueOf(currentStock));

            reduceTableQuantity("OreaDeCaffe");
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Wala kay OreaDeCaffe sa order list!",
                "Notice",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton26MouseClicked

    private void q4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_q4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_q4MouseClicked

    private void jButton22ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton22ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton22ActionPerformed

    private void jButton26ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton26ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton26ActionPerformed

    private void jButton4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton4MouseClicked
         Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("StrawVery", 0);

        if (currentStock > 0) {
            // ↓ Decrease stock since we’re ordering one
            currentStock--;
            stock.put("StrawVery", currentStock);
            saveStock(stock);

            q10.setText(String.valueOf(currentStock)); // update stock label

            // ↓ Add 1 to table quantity
            addOrUpdateTable("StrawVery", 129.05);
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Out of stock na ang StrawVery!",
                "Stock Warning",
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton4MouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void q10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_q10MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_q10MouseClicked

    private void jButton5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton5MouseClicked
        Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("StrawVery", 0);
        int tableQty = getTableQuantity("StrawVery");

        if (tableQty > 0) {
            // Add back stock only up to admin limit
            currentStock++;
            stock.put("StrawVery", currentStock);
            saveStock(stock);

            q10.setText(String.valueOf(currentStock));

            reduceTableQuantity("StrawVery");
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Wala kay StrawVery sa order list!",
                "Notice",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton5MouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton6MouseClicked
       Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("MuChocoLte", 0);
        int tableQty = getTableQuantity("MuChocoLte");

        if (tableQty > 0) {
            // Add back stock only up to admin limit
            currentStock++;
            stock.put("MuChocoLte", currentStock);
            saveStock(stock);

            q11.setText(String.valueOf(currentStock));

            reduceTableQuantity("MuChocoLte");
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Wala kay MuChocoLte sa order list!",
                "Notice",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton6MouseClicked

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton14MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton14MouseClicked
        Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("MuChocoLte", 0);

        if (currentStock > 0) {
            // ↓ Decrease stock since we’re ordering one
            currentStock--;
            stock.put("MuChocoLte", currentStock);
            saveStock(stock);

            q11.setText(String.valueOf(currentStock)); // update stock label

            // ↓ Add 1 to table quantity
            addOrUpdateTable("MuChocoLte", 79.03);
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Out of stock na ang MuChocoLte!",
                "Stock Warning",
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton14MouseClicked

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton14ActionPerformed

    private void q11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_q11MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_q11MouseClicked

    private void jButton15MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton15MouseClicked
        Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("BlackMamba", 0);

        if (currentStock > 0) {
            // ↓ Decrease stock since we’re ordering one
            currentStock--;
            stock.put("BlackMamba", currentStock);
            saveStock(stock);

            q12.setText(String.valueOf(currentStock)); // update stock label

            // ↓ Add 1 to table quantity
            addOrUpdateTable("BlackMamba", 49.02);
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Out of stock na ang BlackMamba!",
                "Stock Warning",
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton15MouseClicked

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton15ActionPerformed

    private void q12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_q12MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_q12MouseClicked

    private void jButton7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton7MouseClicked
         Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("BlackMamba", 0);
        int tableQty = getTableQuantity("BlackMamba");

        if (tableQty > 0) {
            // Add back stock only up to admin limit
            currentStock++;
            stock.put("BlackMamba", currentStock);
            saveStock(stock);

            q12.setText(String.valueOf(currentStock));

            reduceTableQuantity("BlackMamba");
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Wala kay BlackMamba sa order list!",
                "Notice",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton7MouseClicked

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton16MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton16MouseClicked
      Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("MelonICEtea", 0);

        if (currentStock > 0) {
            // ↓ Decrease stock since we’re ordering one
            currentStock--;
            stock.put("MelonICEtea", currentStock);
            saveStock(stock);

            q13.setText(String.valueOf(currentStock)); // update stock label

            // ↓ Add 1 to table quantity
            addOrUpdateTable("MelonICEtea", 59.08);
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Out of stock na ang MelonICEtea!",
                "Stock Warning",
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton16MouseClicked

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton16ActionPerformed

    private void jButton12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton12MouseClicked
       Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("MelonICEtea", 0);
        int tableQty = getTableQuantity("MelonICEtea");

        if (tableQty > 0) {
            // Add back stock only up to admin limit
            currentStock++;
            stock.put("MelonICEtea", currentStock);
            saveStock(stock);

            q13.setText(String.valueOf(currentStock));

            reduceTableQuantity("MelonICEtea");
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Wala kay MelonICEtea sa order list!",
                "Notice",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton12MouseClicked

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton12ActionPerformed

    private void q13MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_q13MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_q13MouseClicked

    private void jButton17MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton17MouseClicked
         Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("MiloDeCaffe", 0);

        if (currentStock > 0) {
            // ↓ Decrease stock since we’re ordering one
            currentStock--;
            stock.put("MiloDeCaffe", currentStock);
            saveStock(stock);

            q14.setText(String.valueOf(currentStock)); // update stock label

            // ↓ Add 1 to table quantity
            addOrUpdateTable("MiloDeCaffe", 69.03);
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Out of stock na ang MiloDeCaffe!",
                "Stock Warning",
                JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton17MouseClicked

    private void jButton17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton17ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton17ActionPerformed

    private void q14MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_q14MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_q14MouseClicked

    private void jButton18MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton18MouseClicked
          Map<String, Integer> stock = loadStock();
        int currentStock = stock.getOrDefault("MiloDeCaffe", 0);
        int tableQty = getTableQuantity("MiloDeCaffe");

        if (tableQty > 0) {
            // Add back stock only up to admin limit
            currentStock++;
            stock.put("MiloDeCaffe", currentStock);
            saveStock(stock);

            q14.setText(String.valueOf(currentStock));

            reduceTableQuantity("MiloDeCaffe");
            cal();
            takii();
        } else {
            JOptionPane.showMessageDialog(this,
                "Wala kay MiloDeCaffe sa order list!",
                "Notice",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton18MouseClicked

    private void jButton18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton18ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton18ActionPerformed

    private void jButton8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton8MouseClicked
          new NewJFrame().setVisible(true); // your customer frame
    this.dispose();
    }//GEN-LAST:event_jButton8MouseClicked

    private void jButton9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton9MouseClicked
         new login ().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jButton9MouseClicked
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
                               
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new menulist().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea a;
    private javax.swing.JTextField bayad;
    private javax.swing.JTextField car;
    private javax.swing.JButton dinein;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton17;
    private javax.swing.JButton jButton18;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton21;
    private javax.swing.JButton jButton22;
    private javax.swing.JButton jButton25;
    private javax.swing.JButton jButton26;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JList<String> jList1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField mel;
    private javax.swing.JComboBox<String> paymethod;
    private javax.swing.JButton print;
    private javax.swing.JLabel q1;
    private javax.swing.JLabel q10;
    private javax.swing.JLabel q11;
    private javax.swing.JLabel q12;
    private javax.swing.JLabel q13;
    private javax.swing.JLabel q14;
    private javax.swing.JLabel q2;
    private javax.swing.JLabel q3;
    private javax.swing.JLabel q4;
    private javax.swing.JButton reset;
    private javax.swing.JButton takeout;
    private javax.swing.JTextField tax;
    // End of variables declaration//GEN-END:variables

   
    
}
