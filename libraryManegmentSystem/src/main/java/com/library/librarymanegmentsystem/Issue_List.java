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

public class Issue_List extends javax.swing.JPanel {

   private static final Logger logger = Logger.getLogger(Issue_List.class.getName());
     
   public Issue_List() {
    initComponents(); // NetBeans GUI builder call 
    
    // NetBeans Design  Clean UI Override 
    this.removeAll();
    this.setLayout(new BorderLayout(15, 15));
    this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    this.setBackground(new Color(248, 250, 252));

    // 1. Top Search Panel
    JPanel topPanel = new JPanel(new BorderLayout(10, 10));
    topPanel.setOpaque(false);
    
    jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 20));
    jLabel1.setText("ISSUED BOOKS LIST");
    
    JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
    searchPanel.setOpaque(false);
    
    jLabel2.setText("Search (Book/Member ID):");
    jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 13));
    
    jTextField1.setPreferredSize(new Dimension(220, 35));
    jButton1.setText("Search");
    jButton2.setText("Clear");
    
    searchPanel.add(jLabel2);
    searchPanel.add(jTextField1);
    searchPanel.add(jButton1);
    searchPanel.add(jButton2);
    
    topPanel.add(jLabel1, BorderLayout.NORTH);
    topPanel.add(searchPanel, BorderLayout.SOUTH);
    
    // 2. Center Table
    jTable1.setRowHeight(28);
    jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
    
    // 3. Bottom Back Panel
    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    bottomPanel.setOpaque(false);
    jButton3.setText("BACK TO DASHBOARD");
    jButton3.setPreferredSize(new Dimension(180, 38));
    bottomPanel.add(jButton3);

    // Main Panel 
    this.add(topPanel, BorderLayout.NORTH);
    this.add(jScrollPane1, BorderLayout.CENTER); // Table 
    this.add(bottomPanel, BorderLayout.SOUTH);  // Buttons 

    // Button Listeners
    jButton1.addActionListener(evt -> loadIssueData(jTextField1.getText().trim()));
    jButton2.addActionListener(evt -> {
        jTextField1.setText("");
        loadIssueData("");
    });
    jButton3.addActionListener(evt -> {
        jTextField1.setText("");
        java.awt.Container parent = this.getParent();
        while (parent != null && !(parent.getLayout() instanceof java.awt.CardLayout)) {
            parent = parent.getParent();
        }
        if (parent != null && parent.getLayout() instanceof java.awt.CardLayout) {
            ((java.awt.CardLayout) parent.getLayout()).show(parent, "Dashboard");
            java.awt.Window topWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
            if (topWindow instanceof MainDashboard) {
                ((MainDashboard) topWindow).refreshDashboardData();
            }
        }
    });

    loadIssueData("");
}
    // Dynamic Database Data Load & Search Function
    private void loadIssueData(String searchKeyword) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); //  Rows clear

        String sql = "SELECT ISSUE_ID, MEMBER_ID, BOOK_ID, ISSUE_DATE, DUE_DATE, STATUS FROM ISSUE_BOOK "
                   + "WHERE ISSUE_ID LIKE ? OR MEMBER_ID LIKE ? OR BOOK_ID LIKE ? OR STATUS LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            String searchKey = "%" + searchKeyword.trim() + "%";
            pst.setString(1, searchKey);
            pst.setString(2, searchKey);
            pst.setString(3, searchKey);
            pst.setString(4, searchKey);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Object[] row = {
                    rs.getString("ISSUE_ID"),
                    rs.getString("MEMBER_ID"),
                    rs.getString("BOOK_ID"),
                    rs.getString("ISSUE_DATE"),
                    rs.getString("DUE_DATE"),
                    rs.getString("STATUS")
                };
                model.addRow(row);
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Data Load Error in Issue_List", e);
            JOptionPane.showMessageDialog(this, "Data Load Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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

        setLayout(new java.awt.BorderLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Issue List");
        add(jLabel1, java.awt.BorderLayout.CENTER);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Issue ID", "Member ID", "Book ID", "Issue Date", "Due Date", "Status"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        add(jScrollPane1, java.awt.BorderLayout.PAGE_START);

        jLabel2.setText("BookID or MemberID");
        add(jLabel2, java.awt.BorderLayout.PAGE_END);
        add(jTextField1, java.awt.BorderLayout.LINE_END);

        jButton1.setText("Search");
        add(jButton1, java.awt.BorderLayout.LINE_START);

        jButton2.setText("CANCEL");
        add(jButton2, java.awt.BorderLayout.CENTER);

        jButton3.setText("BACK");
        jButton3.addActionListener(this::jButton3ActionPerformed);
        add(jButton3, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
         jTextField1.setText("");
        java.awt.Container parent = this.getParent();
        
        while (parent != null && !(parent.getLayout() instanceof java.awt.CardLayout)) {
            parent = parent.getParent();
        }

        if (parent != null && parent.getLayout() instanceof java.awt.CardLayout) {
            java.awt.CardLayout cl = (java.awt.CardLayout) parent.getLayout();
            cl.show(parent, "Dashboard");

            // MainDashboard Data Auto-Refresh
            java.awt.Window topWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
            if (topWindow instanceof MainDashboard) {
                ((MainDashboard) topWindow).refreshDashboardData();
            }
        }                                        

    // BACK Button Event (CardLayout Dashboard Data Auto Refresh)
    
    }//GEN-LAST:event_jButton3ActionPerformed
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String keyword = jTextField1.getText().trim();
        loadIssueData(keyword);
    }                                        

    // Text box Type Auto Search 
    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {                                        
        String keyword = jTextField1.getText().trim();
        loadIssueData(keyword);
    }                                       

    // CANCEL Button Event (Text box clear)
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        jTextField1.setText("");
        loadIssueData("");
    }                                        

    // BACK Button Event (CardLayout MainDashboard)
   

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
