package com.library.librarymanegmentsystem;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class Book_Available extends javax.swing.JPanel {

    private static final Logger logger = Logger.getLogger(Book_Available.class.getName());

    public Book_Available() {
        initComponents(); 

       
        this.removeAll();
        buildResponsiveUI();
        this.revalidate();
        this.repaint();

       
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                loadBookData(txtSearch.getText().trim());
            }
        });

        loadBookData(""); 
    }

    private void buildResponsiveUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setOpaque(false);

        JLabel lblTitle = new JLabel("AVAILABLE BOOKS LIST");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setOpaque(false);

        lblSearch.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSearch.setText("Search Book:");

        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setPreferredSize(new Dimension(250, 32));

        btnSearch.setText("SEARCH");
        btnSearch.setPreferredSize(new Dimension(90, 32));

        btnCancel.setText("CLEAR");
        btnCancel.setPreferredSize(new Dimension(90, 32));

        searchPanel.add(lblSearch);
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnCancel);

        topPanel.add(lblTitle, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        
        jTable1.setRowHeight(28);
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        add(jScrollPane1, BorderLayout.CENTER);

       
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        bb.setText("BACK TO DASHBOARD");
        bb.setPreferredSize(new Dimension(180, 35));
        bb.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        bottomPanel.add(bb);

        add(bottomPanel, BorderLayout.SOUTH);

        
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        btnCancel.addActionListener(this::btnCancelActionPerformed);
        bb.addActionListener(this::bbActionPerformed);
    }

    
    private void loadBookData(String keyword) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); 

        String query = "SELECT * FROM BOOK WHERE BOOK_ID LIKE ? OR NAME LIKE ? OR CATEGORY LIKE ? OR AUTHOR LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            String searchKey = "%" + keyword.trim() + "%";
            pst.setString(1, searchKey);
            pst.setString(2, searchKey);
            pst.setString(3, searchKey);
            pst.setString(4, searchKey);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("BOOK_ID"),
                    rs.getString("CATEGORY"),
                    rs.getString("NAME"),
                    rs.getString("AUTHOR"),
                    rs.getInt("COPIES")
                });
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error loading books data", e);
            JOptionPane.showMessageDialog(this, "Error loading books: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        bb = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "BOOK_ID", "CATEGORY", "NAME", "AUTHOR", "COPIES"
            }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false, false };
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        lblSearch.setText("Search Book:");
        btnSearch.setText("SEARCH");
        btnCancel.setText("CANCEL");
        bb.setText("BACK");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>                        

    // SEARCH Button Event
    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a keyword to search!", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            loadBookData(keyword);
        }
    }

    // CANCEL / CLEAR Button Event
    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {
        txtSearch.setText("");
        loadBookData("");
    }

    // BACK Button Event 
    private void bbActionPerformed(java.awt.event.ActionEvent evt) {
        txtSearch.setText("");
        if (jTable1 != null) jTable1.clearSelection();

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

    // Variables declaration - do not modify                     
    private javax.swing.JButton bb;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSearch;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration                     
}