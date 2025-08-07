import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.awt.Color;

public class ArtGalleryGUI extends JFrame
   {
    // Declare GUI components
    private JTextField idField, nameField, contactField, ticketPriceField;
    private JRadioButton male, female, other;
    private JComboBox<String> dayBox, monthBox, yearBox, ticketTypeBox;
    private JTextField purIdField, artNameField, artPriceField;
    
    // List to hold all visitors
    private ArrayList<ArtGalleryVisitor> visitorList = new ArrayList<>();
    
    // Constructor for the GUI
    public ArtGalleryGUI() 
    {
        // Set up the JFrame
        setTitle("ArtGallerySystem");
        setDefaultCloseOperation(EXIT_ON_CLOSE); 
        setSize(1000, 750);
        setLayout(null);
        getContentPane().setBackground(Color.PINK);
        
        // Adding JPanel on Add Visitors 
        JPanel addVisitorPanel = new JPanel(null);
        addVisitorPanel.setBounds(10, 10, 960, 180);
        addVisitorPanel.setBackground(Color.LIGHT_GRAY);
        add(addVisitorPanel);
        
        // Adding JPanel on Manage Visitors 
        JPanel ManageVisitorPanel = new JPanel(null);
        ManageVisitorPanel.setBounds(10,370,960,100);
        ManageVisitorPanel.setBackground(Color.LIGHT_GRAY);
        
        
        // Section: Add Visitors
        JLabel addVisitorsLabel = new JLabel("Add Visitors");
        addVisitorsLabel.setBounds(20, 10, 200, 20);
        add(addVisitorsLabel);
        addVisitorPanel.add(addVisitorsLabel);

        JLabel idLabel = new JLabel("Visitor ID:");
        idLabel.setBounds(20, 40, 100, 25);
        add(idLabel);
        addVisitorPanel.add(idLabel); 
        idField = new JTextField();
        idField.setBounds(100, 40, 150, 25);
        add(idField);
        addVisitorPanel.add(idField);

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(300, 40, 100, 25);
        add(nameLabel);
        addVisitorPanel.add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(400, 40, 150, 25);
        add(nameField);
        addVisitorPanel.add(nameField);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(20, 80, 100, 25);
        add(genderLabel);
        addVisitorPanel.add(genderLabel);
        male = new JRadioButton("Male");
        male.setBounds(100, 80, 60, 25);
        add(male);
        addVisitorPanel.add(male);
        female = new JRadioButton("Female");
        female.setBounds(160, 80, 70, 25);
        add(female);
        addVisitorPanel.add(female);
        other = new JRadioButton("Other");
        other.setBounds(230, 80, 70, 25);
        add(other);
        addVisitorPanel.add(other);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);
        
        
        JLabel regLabel = new JLabel("Registration Date:");
        regLabel.setBounds(300, 80, 120, 25);
        add(regLabel);
        addVisitorPanel.add(regLabel);
        
        dayBox = new JComboBox<>();
        for (int i = 1; i <= 31; i++) dayBox.addItem(String.valueOf(i));
        dayBox.setBounds(420, 80, 50, 25);
        add(dayBox);
        addVisitorPanel.add(dayBox);
        
        monthBox = new JComboBox<>(new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"});
        monthBox.setBounds(475, 80, 70, 25);
        add(monthBox);
        addVisitorPanel.add(monthBox);
        
        yearBox = new JComboBox<>(new String[]{"2023", "2024", "2025"});
        yearBox.setBounds(550, 80, 70, 25);
        add(yearBox);
        addVisitorPanel.add(yearBox);

        JLabel contactLabel = new JLabel("Contact Number:");
        contactLabel.setBounds(650, 80, 120, 25);
        add(contactLabel);
        addVisitorPanel.add(contactLabel);
        
        contactField = new JTextField();
        contactField.setBounds(770, 80, 150, 25);
        add(contactField);
        addVisitorPanel.add(contactField);

        JLabel typeLabel = new JLabel("Ticket Type:");
        typeLabel.setBounds(20, 120, 100, 25);
        add(typeLabel);
        addVisitorPanel.add(typeLabel);
        
        ticketTypeBox = new JComboBox<>(new String[]{"Select", "Standard", "Elite"});
        ticketTypeBox.setBounds(100, 120, 150, 25);
        add(ticketTypeBox); 
        addVisitorPanel.add(ticketTypeBox);

        JLabel priceLabel = new JLabel("Ticket Price:");
        priceLabel.setBounds(300, 120, 100, 25);
        add(priceLabel);
        addVisitorPanel.add(priceLabel);
        
        ticketPriceField = new JTextField();
        ticketPriceField.setBounds(400, 120, 150, 25);
        ticketPriceField.setEditable(false);
        add(ticketPriceField);
        addVisitorPanel.add(ticketPriceField);
        
        JButton addBtn = new JButton("ADD");
        addBtn.setBounds(600, 120, 80, 30);
        add(addBtn);
        addVisitorPanel.add(addBtn);
        
        JButton clearBtn = new JButton("Clear");
        clearBtn.setBounds(690, 120, 80, 30);
        add(clearBtn);
        addVisitorPanel.add(clearBtn);
        
        JButton displayBtn = new JButton("Display");
        displayBtn.setBounds(780, 120, 90, 30);
        add(displayBtn);
        addVisitorPanel.add(displayBtn);
        
        // Section: Purchase Section
        JLabel purchaseLabel = new JLabel("Purchase Section");
        purchaseLabel.setBounds(20, 210, 200, 25);
        add(purchaseLabel); 

        JLabel purIdLabel = new JLabel("Visitor ID:");
        purIdLabel.setBounds(20, 240, 100, 25);
        add(purIdLabel);
        
        purIdField = new JTextField();
        purIdField.setBounds(100, 240, 150, 25);
        add(purIdField);

        JLabel artNameLabel = new JLabel("Artwork Name:");
        artNameLabel.setBounds(300, 240, 100, 25);
        add(artNameLabel);
        
        artNameField = new JTextField();
        artNameField.setBounds(400, 240, 150, 25);
        add(artNameField);

        JLabel artPriceLabel = new JLabel("Artwork Price:");
        artPriceLabel.setBounds(20, 270, 100, 25);
        add(artPriceLabel);
        
        artPriceField = new JTextField();
        artPriceField.setBounds(130, 270, 150, 25);
        add(artPriceField);
        
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(600, 270, 100, 30);
        add(cancelBtn);

        JButton buyBtn = new JButton("Buy Product");
        buyBtn.setBounds(20, 310, 120, 30);
        add(buyBtn);
        
        JButton discountBtn = new JButton("Discount");
        discountBtn.setBounds(150, 310, 100, 30);
        add(discountBtn);
        
        JButton rewardBtn = new JButton("Reward");
        rewardBtn.setBounds(260, 310, 100, 30);
        add(rewardBtn);
        
        JButton billBtn = new JButton("Generate Bill");
        billBtn.setBounds(370, 310, 130, 30);
        add(billBtn);
        
        //Add Manage Visitor Section 
        JLabel manageLabel = new JLabel("Manage Visitors");
        manageLabel.setBounds(20, 360, 200, 25);
        ManageVisitorPanel.add(manageLabel);

        JButton logBtn = new JButton("Log Visitor");
        logBtn.setBounds(20, 390, 120, 30);
        ManageVisitorPanel.add(logBtn);
    
        JButton advisorBtn = new JButton("Assign Personal Advisor");
        advisorBtn.setBounds(150, 390, 200, 30);
        ManageVisitorPanel.add(advisorBtn);
        
        JButton upgradeBtn = new JButton("IsEligibleForDiscountUpgrade");
        upgradeBtn.setBounds(360, 390, 250, 30);
        ManageVisitorPanel.add(upgradeBtn);

        // ActionListener: Update ticket price based on selection
        ticketTypeBox.addItemListener(new ItemListener()
        {
            public void itemStateChanged(ItemEvent e)
            {
                if (e.getStateChange() == ItemEvent.SELECTED) 
                {
                    String selected = (String) ticketTypeBox.getSelectedItem();
                    if (selected.equals("Standard")) 
                    {
                        ticketPriceField.setText("1000");
                        
                    } else if (selected.equals("Elite"))
                    {
                        ticketPriceField.setText("5000");
                    } else
                    {
                        ticketPriceField.setText("");
                    }
                }
            }
        });

        //Action listener for add button
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int id;
                try {
                    id = Integer.parseInt(idField.getText().trim());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Visitor ID must be a number.");
                    return;
                }
                String name = nameField.getText().trim();
                String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : other.isSelected() ? "Other" : "";  
                String contact = contactField.getText().trim();
                String regDate = dayBox.getSelectedItem() + "-" + monthBox.getSelectedItem() + "-" + yearBox.getSelectedItem();
                String ticketType = (String) ticketTypeBox.getSelectedItem();
                String priceStr = ticketPriceField.getText().trim();

                if (name.isEmpty() || gender.isEmpty() || contact.isEmpty() || ticketType.equals("Select") || priceStr.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all required fields.");
                    return;
                }

                for (ArtGalleryVisitor v : visitorList)
                {
                    if (v.getVisitorId() == id) 
                    {
                        JOptionPane.showMessageDialog(null, "Visitor ID already exists!");
                        return;
                    }
                }

                double price = Double.parseDouble(priceStr);
                ArtGalleryVisitor visitor;
                if (ticketType.equals("Standard")) {
                    visitor = new StandardVisitor(id, name, gender, contact, regDate, price, ticketType);
                } else {
                    visitor = new EliteVisitor(id, name, gender, contact, regDate, price, ticketType);
                }

                visitorList.add(visitor);
                JOptionPane.showMessageDialog(null, "Visitor added successfully!");
            }
        });
        
        // ActionListener: Login Details
         logBtn.addActionListener(new ActionListener() 
          {
          public void actionPerformed(ActionEvent e)
         {
         try
            {
            int id = Integer.parseInt(purIdField.getText().trim());
            for (ArtGalleryVisitor v : visitorList) 
              {
                if (v.getVisitorId() == id) 
                  {
                    v.logVisit(); 
                    JOptionPane.showMessageDialog(null, "Visit logged successfully!");
                    return;
                  }
              }
            JOptionPane.showMessageDialog(null, "Visitor ID not found.");
        } catch (NumberFormatException ex) 
        {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID.");
        }
        }
       });
       
       // ActionListener: Buy button 
       buyBtn.addActionListener(new ActionListener()
       {
        public void actionPerformed(ActionEvent e) 
        {
        try 
        {
            int id = Integer.parseInt(purIdField.getText().trim());
            String artworkName = artNameField.getText().trim();
            double artworkPrice = Double.parseDouble(artPriceField.getText().trim());

            for (ArtGalleryVisitor v : visitorList)
            {
                if (v.getVisitorId() == id)
                {
                    v.buyProduct(artworkName, artworkPrice); 
                    JOptionPane.showMessageDialog(null, "Product purchased successfully!");
                    return;
                }
            }
            JOptionPane.showMessageDialog(null, "Visitor ID not found.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID or Artwork Price.");
        }
        }
        });
        
        billBtn.addActionListener(new ActionListener() 
        {
       public void actionPerformed(ActionEvent e) 
       {
        try 
        {
            int id = Integer.parseInt(purIdField.getText().trim());

            for (ArtGalleryVisitor v : visitorList)
            {
                if (v.getVisitorId() == id)
                {
                    v.generateBill();
                    JOptionPane.showMessageDialog(null, "Bill generated and displayed on console.");
                    return;
                }
            }
            JOptionPane.showMessageDialog(null, "Visitor ID not found.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID.");
        }
        }
        });
        
        // ActionListener: Discount Button
        discountBtn.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                try {
                    int id = Integer.parseInt(purIdField.getText().trim());
                    for (ArtGalleryVisitor v : visitorList) {
                        if (v.getVisitorId() == id) {
                            double discount = v.calculateDiscount();
                            JOptionPane.showMessageDialog(null, "Discount: Rs. " + discount);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(null, "Visitor not found.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid Visitor ID.");
                }
            }
        });

        // ActionListener: Reward Button
        rewardBtn.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                try 
                {
                    int id = Integer.parseInt(purIdField.getText().trim());
                    for (ArtGalleryVisitor v : visitorList) 
                    {
                        if (v.getVisitorId() == id)
                        {
                            double points = v.calculateRewardPoint();
                            JOptionPane.showMessageDialog(null, "Reward Points: " + points);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(null, "Visitor not found.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid Visitor ID.");
                }
            }
        });
        // ActionListener: Cancel Button
        cancelBtn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e) 
            {
                try 
                {
                    int id = Integer.parseInt(purIdField.getText().trim());
                    String artName = artNameField.getText().trim();
                    String reason = JOptionPane.showInputDialog("Enter cancellation reason:");
                    for (ArtGalleryVisitor v : visitorList) 
                    {
                        if (v.getVisitorId() == id) 
                        {
                            String msg = v.cancelProduct(artName, reason);
                            JOptionPane.showMessageDialog(null, msg);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(null, "Visitor not found.");
                } 
                catch (NumberFormatException ex) 
                {
                    JOptionPane.showMessageDialog(null, "Invalid Visitor ID.");
                }
            }
        });
        
        // ActionListener: Display Button
       displayBtn.addActionListener(new ActionListener()
       {
       public void actionPerformed(ActionEvent e) 
       {
        try 
        {
            int id = Integer.parseInt(idField.getText().trim());
            for (ArtGalleryVisitor v : visitorList) 
            {
                if (v.getVisitorId() == id) 
                {
                    v.display(); 
                    return;
                }
            }
            JOptionPane.showMessageDialog(null, "Visitor ID not found.");
        } catch (NumberFormatException ex) 
        {
            JOptionPane.showMessageDialog(null, "Invalid Visitor ID.");
        }
        }
       });
       
        // ActionListener: Clear Button
        clearBtn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e) 
            {
                idField.setText("");
                nameField.setText("");
                contactField.setText("");
                ticketPriceField.setText("");
                purIdField.setText("");
                artNameField.setText("");
                artPriceField.setText("");
                genderGroup.clearSelection();
                ticketTypeBox.setSelectedIndex(0);
                dayBox.setSelectedIndex(0);
                monthBox.setSelectedIndex(0);
                yearBox.setSelectedIndex(0);
            }
        });
        add(ManageVisitorPanel); 
        setVisible(true);
    }

    public static void main(String[] args) 
    {
        new ArtGalleryGUI();
    }
}



