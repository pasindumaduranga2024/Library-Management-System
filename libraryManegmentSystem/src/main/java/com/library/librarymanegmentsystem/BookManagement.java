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

public class BookManagement extends javax.swing.JPanel {

    private static final Logger logger = Logger.getLogger(BookManagement.class.getName());

    public BookManagement() {
        initComponents();
        
        this.removeAll();
        buildResponsiveUI();
        this.revalidate();
        this.repaint();
        
        loadBookTable();
    }

    private void buildResponsiveUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // 1. TOP HEADER PANEL
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        jLabel6.setFont(new Font("Segoe UI", Font.BOLD, 20));
        jLabel6.setText("BOOK MANAGEMENT");
        topPanel.add(jLabel6);

        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER PANEL (Form Field Section on Left, Table on Right - Split Layout)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Form Fields Panel Setup
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel1.setText("BOOK ID:");
        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel3.setText("BOOK TITLE:");
        jLabel4.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel4.setText("AUTHOR:");
        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel2.setText("CATEGORY:");
        jLabel5.setFont(new Font("Segoe UI", Font.BOLD, 12));
        jLabel5.setText("COPIES:");

        jTextField5.setPreferredSize(new Dimension(150, 30));
        jTextField1.setPreferredSize(new Dimension(240, 30));
        jTextField2.setPreferredSize(new Dimension(240, 30));
        jTextField4.setPreferredSize(new Dimension(240, 30));
        jTextField3.setPreferredSize(new Dimension(240, 30));

        // Row 1: Book ID + Fetch
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(jLabel1, gbc);

        JPanel idFetchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        idFetchPanel.setOpaque(false);
        idFetchPanel.add(jTextField5);
        
        btnFetch.setText("Fetch");
        btnFetch.setPreferredSize(new Dimension(85, 30));
        idFetchPanel.add(btnFetch);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        formPanel.add(idFetchPanel, gbc);

        // Row 2: Title
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(jLabel3, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        formPanel.add(jTextField1, gbc);

        // Row 3: Author
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(jLabel4, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        formPanel.add(jTextField2, gbc);

        // Row 4: Category
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        formPanel.add(jLabel2, gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 1.0;
        formPanel.add(jTextField4, gbc);

        // Row 5: Copies
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        formPanel.add(jLabel5, gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 1.0;
        formPanel.add(jTextField3, gbc);

        // Row 6: Form Action Buttons
        JPanel formBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        formBtnPanel.setOpaque(false);

        btnAdd.setText("Add Book");
        btnDelete.setText("Delete Book");
        btnClear.setText("Clear");

        formBtnPanel.add(btnAdd);
        formBtnPanel.add(btnDelete);
        formBtnPanel.add(btnClear);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.insets = new Insets(15, 0, 0, 0);
        formPanel.add(formBtnPanel, gbc);

        // Table Customization
        jTable1.setRowHeight(26);
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        // Split Container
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

        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
    }

    public void loadBookTable() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        String sql = "SELECT * FROM BOOK";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("BOOK_ID"),
                    rs.getString("NAME"),
                    rs.getString("AUTHOR"),
                    rs.getString("CATEGORY"),
                    rs.getInt("COPIES")
                });
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error loading book table", e);
            JOptionPane.showMessageDialog(this, "Table Load Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fetchBook() {
        String bookId = getBookId();

        if (bookId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Book ID to fetch!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "SELECT * FROM BOOK WHERE BOOK_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, bookId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    setBookTitle(rs.getString("NAME"));
                    setAuthor(rs.getString("AUTHOR"));
                    setCategory(rs.getString("CATEGORY"));
                    setCopies(rs.getInt("COPIES"));
                } else {
                    JOptionPane.showMessageDialog(this, "Book ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    clearFields();
                }
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching book", e);
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addBook() {
        String bookId = getBookId();
        String category = getCategory();
        String name = getBookTitle();
        String author = getAuthor();
        String copiesStr = getCopiesStr();

        if (bookId.isEmpty() || category.isEmpty() || name.isEmpty() || author.isEmpty() || copiesStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int copies = Integer.parseInt(copiesStr);
            if (copies <= 0) {
                JOptionPane.showMessageDialog(this, "COPIES must be greater than 0!", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String sql = "INSERT INTO BOOK (BOOK_ID, CATEGORY, NAME, AUTHOR, COPIES) VALUES (?, ?, ?, ?, ?)";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, bookId);
                pst.setString(2, category);
                pst.setString(3, name);
                pst.setString(4, author);
                pst.setInt(5, copies);

                int rowsInserted = pst.executeUpdate();
                if (rowsInserted > 0) {
                    JOptionPane.showMessageDialog(this, "Book Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                    loadBookTable();
                }
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Book ID already exists!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "COPIES must be a valid number!", "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error adding book", e);
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteBook() {
        String bookId = getBookId();
        String bookName = getBookTitle();

        if (bookId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select or enter a Book ID to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this book?\n" +
                "Book ID: " + bookId + "\nName: " + bookName + "\n(Note: Borrow records linked to this book will also be removed)",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            String deleteIssuesSql = "DELETE FROM ISSUE_BOOK WHERE BOOK_ID = ?";
            String deleteBookSql = "DELETE FROM BOOK WHERE BOOK_ID = ?";

            try (Connection con = DBConnection.getConnection()) {
                con.setAutoCommit(false); // Enable Transaction Management

                try (PreparedStatement pst1 = con.prepareStatement(deleteIssuesSql);
                     PreparedStatement pst2 = con.prepareStatement(deleteBookSql)) {

                    pst1.setString(1, bookId);
                    pst1.executeUpdate(); // Foreign key issue prevention

                    pst2.setString(1, bookId);
                    int rowsDeleted = pst2.executeUpdate();

                    if (rowsDeleted > 0) {
                        con.commit();
                        JOptionPane.showMessageDialog(this, "Book Deleted Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        clearFields();
                        loadBookTable();
                    } else {
                        con.rollback();
                        JOptionPane.showMessageDialog(this, "Delete Failed! Book ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    con.rollback();
                    throw ex;
                }
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error deleting book", e);
                JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow != -1) {
            setBookId(model.getValueAt(selectedRow, 0) != null ? model.getValueAt(selectedRow, 0).toString() : "");
            setBookTitle(model.getValueAt(selectedRow, 1) != null ? model.getValueAt(selectedRow, 1).toString() : "");
            setAuthor(model.getValueAt(selectedRow, 2) != null ? model.getValueAt(selectedRow, 2).toString() : "");
            setCategory(model.getValueAt(selectedRow, 3) != null ? model.getValueAt(selectedRow, 3).toString() : "");
            setCopies(model.getValueAt(selectedRow, 4) != null ? Integer.parseInt(model.getValueAt(selectedRow, 4).toString()) : 0);
        }
    }

    private void clearFields() {
        setBookId("");
        setCategory("");
        setBookTitle("");
        setAuthor("");
        setCopiesStr("");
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

    // ==========================================
    // ENCAPSULATION: GETTER AND SETTER METHODS
    // ==========================================

    // 1. Book ID (jTextField5)
    public String getBookId() {
        return jTextField5.getText().trim();
    }

    public void setBookId(String bookId) {
        this.jTextField5.setText(bookId);
    }

    // 2. Book Title / Name (jTextField1)
    public String getBookTitle() {
        return jTextField1.getText().trim();
    }

    public void setBookTitle(String title) {
        this.jTextField1.setText(title);
    }

    // 3. Author (jTextField2)
    public String getAuthor() {
        return jTextField2.getText().trim();
    }

    public void setAuthor(String author) {
        this.jTextField2.setText(author);
    }

    // 4. Category (jTextField4)
    public String getCategory() {
        return jTextField4.getText().trim();
    }

    public void setCategory(String category) {
        this.jTextField4.setText(category);
    }

    // 5. Copies (jTextField3)
    public String getCopiesStr() {
        return jTextField3.getText().trim();
    }

    public void setCopiesStr(String copiesStr) {
        this.jTextField3.setText(copiesStr);
    }

    public void setCopies(int copies) {
        this.jTextField3.setText(String.valueOf(copies));
    }

    // 6. JTable Component Accessor
    public JTable getBookTable() {
        return jTable1;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnFetch = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); 
        jLabel6.setText("BOOK MANAGEMENT");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        jLabel1.setText("BOOK ID:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        jLabel2.setText("CATEGORY:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        jLabel3.setText("BOOK TITLE:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        jLabel4.setText("AUTHOR:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        jLabel5.setText("COPIES:");

        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        btnAdd.setText("Add Book");
        btnAdd.addActionListener(evt -> addBook());

        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        btnDelete.setText("Delete Book");
        btnDelete.addActionListener(evt -> deleteBook());

        btnClear.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        btnClear.setText("Clear");
        btnClear.addActionListener(evt -> clearFields());

        btnFetch.setFont(new java.awt.Font("Segoe UI", 1, 12)); 
        btnFetch.setText("Fetch");
        btnFetch.addActionListener(evt -> fetchBook());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Book ID", "Title", "Author", "Category", "Copies"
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
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnFetch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jTextField1)
                            .addComponent(jTextField2)
                            .addComponent(jTextField4)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(30, 30, 30))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(230, 230, 230)
                        .addComponent(jLabel6))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(130, 130, 130)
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
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFetch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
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

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame frame = new javax.swing.JFrame("Book Management");
            frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
            
            BookManagement panel = new BookManagement();
            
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
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    // End of variables declaration                     
}