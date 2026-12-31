/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.library.librarymanegmentsystem;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class MainDashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainDashboard.class.getName());

    private JPanel contentPanel;
    private CardLayout cardLayout;
    
    private JLabel lblTotalBooksValue;
    private JLabel lblBorrowedTodayValue;
    private JLabel lblOverdueValue;
    private JLabel lblMembersValue;
    private JLabel lblStaffValue;
    private JLabel lblFineValue;
    private JLabel lblAdminValue;
    
    public MainDashboard() {
        initComponents();
        buildCustomDashboardUI();
        refreshDashboardData();
    }
   public void refreshDashboardData() {
        try (Connection con = DBConnection.getConnection()) {
            
            // 1. Total Books Count
            try (PreparedStatement pst = con.prepareStatement("SELECT COUNT(*) FROM BOOK");
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) lblTotalBooksValue.setText(String.valueOf(rs.getInt(1)));
            }

            // 2. Books Borrowed Today Count
            try (PreparedStatement pst = con.prepareStatement("SELECT COUNT(*) FROM ISSUE_BOOK WHERE STATUS = 'ISSUED'");
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) lblBorrowedTodayValue.setText(String.valueOf(rs.getInt(1)));
            }

            // 3. Overdue / Late Returns Count
            try (PreparedStatement pst = con.prepareStatement("SELECT COUNT(*) FROM ISSUE_BOOK WHERE DUE_DATE < CURRENT_DATE AND STATUS = 'ISSUED'");
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) lblOverdueValue.setText(String.valueOf(rs.getInt(1)));
            }

            // 4. Registered Members Count
            try (PreparedStatement pst = con.prepareStatement("SELECT COUNT(*) FROM MEMBER");
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) lblMembersValue.setText(String.valueOf(rs.getInt(1)));
            }

            // 5. Active Staff Count
            try (PreparedStatement pst = con.prepareStatement("SELECT COUNT(*) FROM STAFF");
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) lblStaffValue.setText(String.valueOf(rs.getInt(1)));
            }

            // 6. Total Fines (Pending Fine Amount)
            try (PreparedStatement pst = con.prepareStatement("SELECT SUM(FINE) FROM RETURN_BOOK");
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    double totalFine = rs.getDouble(1);
                    lblFineValue.setText(String.format("%.2f", totalFine));
                }
            }

            // 7. System Admins Count
            try (PreparedStatement pst = con.prepareStatement("SELECT COUNT(*) FROM ADMIN");
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    lblAdminValue.setText(String.valueOf(rs.getInt(1)));
                }
            }

        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Error refreshing dashboard statistics", e);
        }
    }

    private void buildCustomDashboardUI() {
        setTitle("University Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1100, 700));

        // Main Container Panel (Soft Gray Background)
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(248, 250, 252));

        // 1. TOP HEADER PANEL (Modern Slate Dark)
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(30, 41, 59)); 
        headerPanel.setPreferredSize(new Dimension(1100, 65));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 25));
        
        JLabel headerTitle = new JLabel("UNIVERSITY LIBRARY MANAGEMENT SYSTEM");
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerTitle.setForeground(Color.WHITE);

        JLabel userStatus = new JLabel("Logged in as: Administrator");
        userStatus.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        userStatus.setForeground(new Color(148, 163, 184));

        headerPanel.add(headerTitle, BorderLayout.WEST);
        headerPanel.add(userStatus, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // 2. LEFT SIDEBAR PANEL (Deep Slate Navy)
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setBackground(new Color(15, 23, 42));
        sidebarPanel.setPreferredSize(new Dimension(230, 635));
        sidebarPanel.setLayout(new GridLayout(8, 1, 8, 8));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(25, 12, 25, 12));

        JButton btnDash = createSidebarButton("Dashboard");
        JButton btnBook = createSidebarButton("Book Management");
        JButton btnStaff = createSidebarButton("Staff Management");
        JButton btnMember = createSidebarButton("Member Management");
        JButton btnAdmin = createSidebarButton("Admin Management");
        JButton btnBorrow = createSidebarButton("Borrow Book");
        JButton btnReturn = createSidebarButton("Return Book");
        JButton btnExit = createSidebarButton("Exit System");

        sidebarPanel.add(btnDash);
        sidebarPanel.add(btnBook);
        sidebarPanel.add(btnStaff);
        sidebarPanel.add(btnMember);
        sidebarPanel.add(btnAdmin);
        sidebarPanel.add(btnBorrow);
        sidebarPanel.add(btnReturn);
        sidebarPanel.add(btnExit);

        mainPanel.add(sidebarPanel, BorderLayout.WEST);

        // 3. CENTER CARD PANEL (CardLayout)
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(new Color(248, 250, 252));

        // Panels
        contentPanel.add(createModernDashboardPanel(), "Dashboard");
        contentPanel.add(new BookManagement(), "BookManagement");
        contentPanel.add(new ManageStaff(), "StaffManagement");
        contentPanel.add(new Manage_Member(), "MemberManagement");
        contentPanel.add(new Edit_Admin(), "AdminManagement");
        contentPanel.add(new Issue_Book(), "IssueBook");
        contentPanel.add(new Return_Book(), "ReturnBook");

        contentPanel.add(new Book_Available(), "BookAvailable");
        contentPanel.add(new Issue_List(), "IssueList");
        contentPanel.add(new Return_List(), "ReturnList");
        contentPanel.add(new View_Members(), "ViewMember");
        contentPanel.add(new Staff_Details(), "StaffDetails");

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);

        // Sidebar Actions
        btnDash.addActionListener(e -> {
            refreshDashboardData(); // Dashboard  Data Auto-Refresh 
            cardLayout.show(contentPanel, "Dashboard");
        });
        btnBook.addActionListener(e -> cardLayout.show(contentPanel, "BookManagement"));
        btnStaff.addActionListener(e -> cardLayout.show(contentPanel, "StaffManagement"));
        btnMember.addActionListener(e -> cardLayout.show(contentPanel, "MemberManagement"));
        btnAdmin.addActionListener(e -> cardLayout.show(contentPanel, "AdminManagement")); 
        btnBorrow.addActionListener(e -> cardLayout.show(contentPanel, "IssueBook"));
        btnReturn.addActionListener(e -> cardLayout.show(contentPanel, "ReturnBook"));
        btnExit.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Exit System", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        pack();
        setSize(1100, 700);
        setLocationRelativeTo(null);
    }

    private JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(30, 41, 59));
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        return btn;
    }

    // Modern Multi-Widget Dashboard
    private JPanel createModernDashboardPanel() {
        JPanel dashPanel = new JPanel(new BorderLayout(20, 20));
        dashPanel.setBackground(new Color(248, 250, 252));
        dashPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JPanel statsGrid = new JPanel(new GridLayout(2, 4, 15, 15));
        statsGrid.setOpaque(false);

        // JLabels Initialize 
        lblTotalBooksValue = new JLabel("0");
        lblBorrowedTodayValue = new JLabel("0");
        lblOverdueValue = new JLabel("0");
        lblMembersValue = new JLabel("0");
        lblStaffValue = new JLabel("0");
        lblAdminValue = new JLabel("0");
        lblFineValue = new JLabel("0.00");

        // Static text Strings  dynamic JLabels pass 
        statsGrid.add(createClickableCard("Total Books Available", lblTotalBooksValue, new Color(14, 165, 233), "BookAvailable"));
        statsGrid.add(createClickableCard("Books Borrowed Today", lblBorrowedTodayValue, new Color(16, 185, 129), "IssueList"));
        statsGrid.add(createClickableCard("Overdue / Late Returns", lblOverdueValue, new Color(239, 68, 68), "ReturnList"));
        statsGrid.add(createClickableCard("Registered Members", lblMembersValue, new Color(139, 92, 246), "ViewMember"));
        statsGrid.add(createClickableCard("Active Library Staff", lblStaffValue, new Color(245, 158, 11), "StaffDetails"));
        statsGrid.add(createClickableCard("System Admins", lblAdminValue, new Color(99, 102, 241), "AdminManagement"));
        statsGrid.add(createFineSummaryCard("Pending Fines (LKR)", lblFineValue, new Color(236, 72, 153)));

        JPanel infoBanner = new JPanel(new BorderLayout());
        infoBanner.setBackground(Color.WHITE);
        infoBanner.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel infoTitle = new JLabel("System Announcement / Notice");
        infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        infoTitle.setForeground(new Color(30, 41, 59));

        JLabel infoBody = new JLabel("<html>Database synchronized successfully. All modules are fully operational.<br><i>Tip: Use 'Book Management' to update stock quantities instantly.</i></html>");
        infoBody.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        infoBody.setForeground(new Color(100, 116, 139));

        infoBanner.add(infoTitle, BorderLayout.NORTH);
        infoBanner.add(infoBody, BorderLayout.CENTER);

        dashPanel.add(statsGrid, BorderLayout.CENTER);
        dashPanel.add(infoBanner, BorderLayout.SOUTH);

        return dashPanel;
    }

    private JPanel createClickableCard(String title, JLabel lblValue, Color accentColor, String cardName) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, accentColor),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
                        BorderFactory.createEmptyBorder(15, 20, 15, 20)
                )
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTitle.setForeground(new Color(100, 116, 139));

        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblValue.setForeground(new Color(30, 41, 59));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cardLayout.show(contentPanel, cardName);
            }
        });

        return card;
    }
    
    private JPanel createFineSummaryCard(String title, JLabel lblValue, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, accentColor),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
                        BorderFactory.createEmptyBorder(15, 20, 15, 20)
                )
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTitle.setForeground(new Color(100, 116, 139));

        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblValue.setForeground(new Color(30, 41, 59));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JOptionPane.showMessageDialog(MainDashboard.this, 
                        "Total Outstanding Fine Amount: LKR " + lblValue.getText() + "\n\n- Collected from late book returns.\n- Go to 'Return Book' module to clear fines.", 
                        "Fine Summary", 
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        return card;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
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
        java.awt.EventQueue.invokeLater(() -> new MainDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
