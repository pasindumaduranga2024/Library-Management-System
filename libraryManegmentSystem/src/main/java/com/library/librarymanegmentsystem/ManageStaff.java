package com.library.librarymanegmentsystem;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class ManageStaff extends javax.swing.JPanel {

    private static final Logger logger = Logger.getLogger(ManageStaff.class.getName());

    public ManageStaff() {
        initComponents();
        this.removeAll();
        buildResponsiveUI();
        this.revalidate();
        this.repaint();
        loadStaffTable(); // Panel Load Staff Table Data
    }
    private void buildResponsiveUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // 1. TOP HEADER PANEL
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        jLabel6.setFont(new Font("Segoe UI", Font.BOLD, 20));
        jLabel6.setText("STAFF MANAGEMENT");
        topPanel.add(jLabel6);

        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER PANEL (Form Section on Left, Table on Right - Split Responsive Layout)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Form Fields Container
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel1.setText("STAFF ID:");
        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel2.setText("NAME:");
        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel3.setText("CONTACT:");

        jTextField1.setPreferredSize(new Dimension(150, 30));
        jTextField2.setPreferredSize(new Dimension(240, 30));
        jTextField3.setPreferredSize(new Dimension(240, 30));

        // Row 1: Staff ID + Fetch
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(jLabel1, gbc);

        JPanel idFetchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        idFetchPanel.setOpaque(false);
        idFetchPanel.add(jTextField1);

        btnFetch.setText("Fetch");
        btnFetch.setPreferredSize(new Dimension(85, 30));
        idFetchPanel.add(btnFetch);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        formPanel.add(idFetchPanel, gbc);

        // Row 2: Name
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(jLabel2, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        formPanel.add(jTextField2, gbc);

        // Row 3: Contact
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(jLabel3, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        formPanel.add(jTextField3, gbc);

        // Row 4: Action Buttons (Add, Delete, Clear)
        JPanel formBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        formBtnPanel.setOpaque(false);

        btnAdd.setText("Add Staff");
        btnDelete.setText("Delete Staff");
        btnClear.setText("Clear");

        formBtnPanel.add(btnAdd);
        formBtnPanel.add(btnDelete);
        formBtnPanel.add(btnClear);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.insets = new Insets(15, 0, 0, 0);
        formPanel.add(formBtnPanel, gbc);

        // Table Customization
        jTable1.setRowHeight(26);
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        // Split Layout Grid Setup
        GridBagConstraints splitGbc = new GridBagConstraints();
        splitGbc.gridx = 0; splitGbc.gridy = 0;
        splitGbc.fill = GridBagConstraints.BOTH;
        splitGbc.weightx = 0.45; splitGbc.weighty = 1.0;
        splitGbc.insets = new Insets(0, 0, 0, 15);
        centerPanel.add(formPanel, splitGbc);

        splitGbc.gridx = 1; splitGbc.gridy = 0;
        splitGbc.weightx = 0.55; splitGbc.weighty = 1.0;
        splitGbc.insets = new Insets(0, 0, 0, 0);
        centerPanel.add(jScrollPane1, splitGbc);

        add(centerPanel, BorderLayout.CENTER);

        // 3. BOTTOM PANEL (BACK TO DASHBOARD Button)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        JButton btnBack = new JButton("BACK TO DASHBOARD");
        btnBack.setPreferredSize(new Dimension(180, 35));
        btnBack.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnBack.addActionListener(evt -> goBackToDashboard());

        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);

        // Event Listeners Re-binding
        //btnAdd.addActionListener(evt -> addStaff());
        //btnDelete.addActionListener(evt -> deleteStaff());
        //btnClear.addActionListener(evt -> clearFields());
        //btnFetch.addActionListener(evt -> fetchStaff());

        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
    }

    // 1. Table Database Staff Load Method
    public void loadStaffTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // Data Clear

        String sql = "SELECT * FROM STAFF";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("STAFF_ID"),
                    rs.getString("NAME"),
                    rs.getString("CONTACT")
                });
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error loading staff table", e);
            JOptionPane.showMessageDialog(this, "Table Load Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 2. FETCH Button Action - Staff ID  Name  Contact
    private void fetchStaff() {
        String staffId = jTextField1.getText().trim(); // STAFF ID

        if (staffId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Staff ID to fetch!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "SELECT * FROM STAFF WHERE STAFF_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, staffId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    jTextField2.setText(rs.getString("NAME"));
                    jTextField3.setText(rs.getString("CONTACT"));
                } else {
                    JOptionPane.showMessageDialog(this, "Staff ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    clearFields();
                }
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching staff details", e);
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 3. ADD STAFF Action
    private void addStaff() {
        String staffId = jTextField1.getText().trim();
        String name = jTextField2.getText().trim();
        String contact = jTextField3.getText().trim();

        if (staffId.isEmpty() || name.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!name.matches("[a-zA-Z\\s]+")) {
            JOptionPane.showMessageDialog(this, "Name should contain only letters and spaces!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!contact.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid 10-digit contact number!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "INSERT INTO STAFF (STAFF_ID, NAME, CONTACT) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, staffId);
            pst.setString(2, name);
            pst.setString(3, contact);

            int rowsInserted = pst.executeUpdate();

            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Staff Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                loadStaffTable(); // Table  Refresh 
            }

        } catch (java.sql.SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Staff ID already exists! Please use a different ID.", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Database Error Occurred", e);
            JOptionPane.showMessageDialog(this, "A database error occurred. Please try again later.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 4. DELETE / REMOVE STAFF Action
    private void deleteStaff() {
        String staffId = jTextField1.getText().trim();
        String name = jTextField2.getText().trim();

        if (staffId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select or enter Staff ID to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this staff member?\n" +
                "Staff ID: " + staffId + "\nName: " + name,
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM STAFF WHERE STAFF_ID = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, staffId);
                int rowsDeleted = pst.executeUpdate();

                if (rowsDeleted > 0) {
                    JOptionPane.showMessageDialog(this, "Staff Deleted Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                    loadStaffTable(); // Table  Refresh 
                } else {
                    JOptionPane.showMessageDialog(this, "Delete Failed! Staff ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error deleting staff record", e);
                JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // 5. Table Row Mouse Click Event - Row  Click  Auto TextFields Data 
    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        int selectedRow = jTable1.getSelectedRow();

        jTextField1.setText(model.getValueAt(selectedRow, 0).toString()); // STAFF_ID
        jTextField2.setText(model.getValueAt(selectedRow, 1).toString()); // NAME
        jTextField3.setText(model.getValueAt(selectedRow, 2).toString()); // CONTACT
    }

    // 6. TextFields Clear 
    private void clearFields() {
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTable1.clearSelection();
    }
    private void goBackToDashboard() {
        clearFields();
        java.awt.Container parent = this.getParent();
        while (parent != null && !(parent.getLayout() instanceof java.awt.CardLayout)) {
            parent = parent.getParent();
        }

        if (parent != null && parent.getLayout() instanceof java.awt.CardLayout) {
            java.awt.CardLayout cl = (java.awt.CardLayout) parent.getLayout();
            cl.show(parent, "Dashboard");

            java.awt.Window topWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
            if (topWindow instanceof MainDashboard) {
                ((MainDashboard) topWindow).refreshDashboardData();
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnFetch = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); 
        jLabel6.setText("STAFF MANAGEMENT");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        jLabel1.setText("STAFF ID:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        jLabel2.setText("NAME:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        jLabel3.setText("CONTACT:");

        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        btnAdd.setText("Add Staff");
        btnAdd.addActionListener(evt -> addStaff());

        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        btnDelete.setText("Delete Staff");
        btnDelete.addActionListener(evt -> deleteStaff());

        btnClear.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        btnClear.setText("Clear");
        btnClear.addActionListener(evt -> clearFields());

        btnFetch.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        btnFetch.setText("Fetch");
        btnFetch.addActionListener(evt -> fetchStaff());

        // JTable Layout Configuration
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Staff ID", "Name", "Contact"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnFetch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jTextField2)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(30, 30, 30))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(200, 200, 200)
                        .addComponent(jLabel6))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel6)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFetch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
    }// </editor-fold>                        

    // 7. Class  Run  Back to Dashboard Button Main Method 
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame frame = new javax.swing.JFrame("Staff Management");
            frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
            
            ManageStaff panel = new ManageStaff();
            
            // Back Button Bottom Panel 
            javax.swing.JPanel bottomPanel = new javax.swing.JPanel();
            javax.swing.JButton btnBack = new javax.swing.JButton("Back to Dashboard");
            btnBack.setFont(new java.awt.Font("Segoe UI", 1, 13));
            
            btnBack.addActionListener(e -> {
                frame.dispose();
                new MainDashboard().setVisible(true);
            });
            
            bottomPanel.add(btnBack);

            frame.setLayout(new java.awt.BorderLayout());
            frame.add(panel, java.awt.BorderLayout.CENTER);
            frame.add(bottomPanel, java.awt.BorderLayout.SOUTH);
            
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnFetch;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration                     
}