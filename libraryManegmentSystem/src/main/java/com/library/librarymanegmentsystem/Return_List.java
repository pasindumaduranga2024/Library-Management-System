/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.library.librarymanegmentsystem;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Return_List extends javax.swing.JPanel {

   private static final Logger logger = Logger.getLogger(Return_List.class.getName());
    
  public Return_List() {
        initComponents(); // NetBeans GUI builder call 

        // NetBeans Design  Dynamic Responsive UI Override
        this.removeAll();
        this.setLayout(new BorderLayout(15, 15));
        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        this.setBackground(new Color(248, 250, 252));

        // 1. Top Search Panel
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setOpaque(false);

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 20));
        jLabel1.setText("RETURNED BOOKS LIST");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setOpaque(false);

        jLabel2.setText("Search (Book / Member ID):");
        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 13));

        jTextField1.setText("");
        jTextField1.setPreferredSize(new Dimension(220, 35));
        
        jButton1.setText("Search");
        jButton3.setText("Refresh");

        searchPanel.add(jLabel2);
        searchPanel.add(jTextField1);
        searchPanel.add(jButton1);
        searchPanel.add(jButton3);

        topPanel.add(jLabel1, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        // 2. Center Table Panel (Full Responsive Width)
        jTable1.setRowHeight(28);
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        // 3. Bottom Back Panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        
        jButton2.setText("BACK TO DASHBOARD");
        jButton2.setPreferredSize(new Dimension(180, 38));
        bottomPanel.add(jButton2);

        // Main Panel 
        this.add(topPanel, BorderLayout.NORTH);
        this.add(jScrollPane1, BorderLayout.CENTER); // Table 
        this.add(bottomPanel, BorderLayout.SOUTH);  // Buttons

        // Dynamic Key Listener for Auto Search
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                searchReturnList();
            }
        });

        // Button Event Listeners
        jButton1.addActionListener(evt -> searchReturnList());
        jButton3.addActionListener(evt -> loadReturnList());
        jButton2.addActionListener(evt -> goBack());

        loadReturnList();
    }
    private void loadReturnList() {
        jTextField1.setText(""); 

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); 

        String sql = "SELECT * FROM RETURN_BOOK ORDER BY RETURN_ID DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Object[] row = {
                    rs.getString("RETURN_ID"),
                    rs.getString("ISSUE_ID"),
                    rs.getString("MEMBER_ID"),
                    rs.getString("BOOK_ID"),
                    rs.getDate("RETURN_DATE"),
                    rs.getDouble("FINE")
                };
                model.addRow(row);
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to load return list", e);
            JOptionPane.showMessageDialog(this, "Failed to load data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 2. Search Method
    private void searchReturnList() {
        String keyword = jTextField1.getText().trim();

        if (keyword.isEmpty()) {
            loadReturnList();
            return;
        }

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        String sql = "SELECT * FROM RETURN_BOOK WHERE MEMBER_ID LIKE ? OR BOOK_ID LIKE ? OR RETURN_ID LIKE ? ORDER BY RETURN_ID DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "%" + keyword + "%");
            pst.setString(2, "%" + keyword + "%");
            pst.setString(3, "%" + keyword + "%");

            try (ResultSet rs = pst.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    Object[] row = {
                        rs.getString("RETURN_ID"),
                        rs.getString("ISSUE_ID"),
                        rs.getString("MEMBER_ID"),
                        rs.getString("BOOK_ID"),
                        rs.getDate("RETURN_DATE"),
                        rs.getDouble("FINE")
                    };
                    model.addRow(row);
                }
                if (!found) {
                    JOptionPane.showMessageDialog(this, "The relevant data was not found: " + keyword, "No Information", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    if (jTable1.getRowCount() > 0) {
                        jTable1.setRowSelectionInterval(0, 0);
                    }
                }
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error searching return list", e);
            JOptionPane.showMessageDialog(this, "An error occurred during the search: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 3. Back Button Action (CardLayout Dashboard )
    private void goBack() {
        jTextField1.setText("");
        java.awt.Container parent = this.getParent();
        if (parent instanceof javax.swing.JPanel) {
            java.awt.CardLayout cl = (java.awt.CardLayout) parent.getLayout();
            cl.show(parent, "Dashboard");
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Return List");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Return ID", "Issue ID", "Member ID", "Book ID", "Return Date", "Fine"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setText("Book or Member ID");

        jTextField1.setText("jTextField1");

        jButton1.setText("Search");

        jButton2.setText("Back");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Refresh");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(64, 64, 64)
                                .addComponent(jButton3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton2)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton1)))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addGap(51, 51, 51)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addContainerGap(86, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // MainDashboard Data Refresh
if (jTextField1 != null) jTextField1.setText("");
    if (jTable1 != null) jTable1.clearSelection();
    
    // 2. Parent Container CardLayout Dashboard 
    java.awt.Container parent = this.getParent();
    while (parent != null && !(parent.getLayout() instanceof java.awt.CardLayout)) {
        parent = parent.getParent();
    }
    
    if (parent != null && parent.getLayout() instanceof java.awt.CardLayout) {
        java.awt.CardLayout cl = (java.awt.CardLayout) parent.getLayout();
        cl.show(parent, "Dashboard"); // Card name  "Dashboard"
        
        // 3. MainDashboard Database Analytics Cards Auto-Refresh
        java.awt.Window topWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
        if (topWindow instanceof MainDashboard) {
            ((MainDashboard) topWindow).refreshDashboardData();
        }
    }
    }//GEN-LAST:event_jButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
