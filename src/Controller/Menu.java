package Controller;

import Controller.Login;
import Model.koneksi;
import Sayuran.Bayam;
import Sayuran.Kangkung;
import Sayuran.Pakcoy;
import Sayuran.Sawi;
import Sayuran.Seledri;
import Sayuran.Selada;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.util.Arrays;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.awt.Image;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import java.sql.*; // sudah termasuk: Connection, Statement, ResultSet, SQLException, etc.
import java.util.Date; // untuk Spinner tanggal
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.table.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.io.FileOutputStream;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import java.awt.Desktop;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Scalar;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;


public class Menu extends javax.swing.JFrame {
    
    private Connection conn;
    
    
    CardLayout cardLayout;
    JPanel mainPanel;
    private int idTransaksi;
    /**
     * Creates new form Menu
     */
    public Menu() {
        
        initComponents();
        
     
        tampilkanGrafikPanen();
        
        lblFoto.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        if (lblFoto.isEnabled()) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                ImageIcon icon = new ImageIcon(file.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(lblFoto.getWidth(), lblFoto.getHeight(), Image.SCALE_SMOOTH);
                lblFoto.setIcon(new ImageIcon(img));
            }
        }
    }
});
        
        cardLayout = (CardLayout) jpisi.getLayout(); // jpisi adalah panel utama
        mainPanel = jpisi;
        
        setLocationRelativeTo(null);
        
        btnsawi.setBorderPainted(false);
        btnsawi.setContentAreaFilled(false);
        btnsawi.setFocusPainted(false);
        btnsawi.setOpaque(false);
        btnsawi.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnselada.setBorderPainted(false);
        btnselada.setContentAreaFilled(false);
        btnselada.setFocusPainted(false);
        btnselada.setOpaque(false);
        btnselada.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btntomat.setBorderPainted(false);
        btntomat.setContentAreaFilled(false);
        btntomat.setFocusPainted(false);
        btntomat.setOpaque(false);
        btntomat.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
        btnkangkung.setBorderPainted(false);
        btnkangkung.setContentAreaFilled(false);
        btnkangkung.setFocusPainted(false);
        btnkangkung.setOpaque(false);
        btnkangkung.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
        btnbayam.setBorderPainted(false);
        btnbayam.setContentAreaFilled(false);
        btnbayam.setFocusPainted(false);
        btnbayam.setOpaque(false);
        btnbayam.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
        btncabai.setBorderPainted(false);
        btncabai.setContentAreaFilled(false);
        btncabai.setFocusPainted(false);
        btncabai.setOpaque(false);
        btncabai.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
         // Pisahkan panel navigasi dan panel profil pengguna
        JPanel panelNavigasi = jpnav; // Asumsikan jpnav adalah panel navigasi yang sudah ada
        JPanel panelProfilPengguna = new JPanel();
        panelProfilPengguna.setBackground(Color.WHITE);
        panelProfilPengguna.setLayout(new BorderLayout());
        panelProfilPengguna.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelProfilPengguna.add(jPanel1, BorderLayout.CENTER); // jPanel1 adalah panel form profil

        // Atur ulang layout JFrame
        this.getContentPane().removeAll();
        this.setLayout(new BorderLayout());
        this.add(panelNavigasi, BorderLayout.WEST); // Navigasi di kiri
        this.add(panelProfilPengguna, BorderLayout.CENTER); // Form di kanan
        this.revalidate();
        this.repaint();
    }
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator1 = new javax.swing.JSeparator();
        jPanel1 = new javax.swing.JPanel();
        jpnav = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JButton();
        btnData = new javax.swing.JButton();
        btnHasil = new javax.swing.JButton();
        btnPenjualan = new javax.swing.JButton();
        btnLaporan = new javax.swing.JButton();
        btnProfil = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        btngrow = new javax.swing.JButton();
        btnlog = new javax.swing.JButton();
        btnDetek = new javax.swing.JButton();
        jpisi = new javax.swing.JPanel();
        jpdash = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        panelGrafik = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jpdt = new javax.swing.JPanel();
        jpdata = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnsawi = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        btnselada = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        btntomat = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        btnkangkung = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        btnbayam = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        btncabai = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        jppanen = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jSpinner1 = new javax.swing.JSpinner();
        jButton8 = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();
        jButton9 = new javax.swing.JButton();
        jTextField11 = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jTextField12 = new javax.swing.JTextField();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jComboBox2 = new javax.swing.JComboBox<>();
        jplaporan = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        txtId = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField();
        txtStok = new javax.swing.JTextField();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        btnsave = new javax.swing.JButton();
        jLabel49 = new javax.swing.JLabel();
        txtHarga = new javax.swing.JTextField();
        btnHapus = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbl_inv = new javax.swing.JTable();
        btnCari = new javax.swing.JButton();
        txtCari = new javax.swing.JTextField();
        jppj = new javax.swing.JPanel();
        jppenjualan = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        cmbIdSayur = new javax.swing.JComboBox<>();
        txtPrice = new javax.swing.JTextField();
        txtJumlahBeli = new javax.swing.JTextField();
        btnInput = new javax.swing.JButton();
        btnBtl = new javax.swing.JButton();
        jLabel48 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tbl_pembeli = new javax.swing.JTable();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        txtTotalBayar = new javax.swing.JTextField();
        txtUangDibayar = new javax.swing.JTextField();
        txtKembalian = new javax.swing.JTextField();
        btnTotal = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        jLabel45 = new javax.swing.JLabel();
        btnKembalian = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        namaSayur = new javax.swing.JTextField();
        jpProfilPengguna = new javax.swing.JPanel();
        jpprofil = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        txtAlamat = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        lblFoto = new javax.swing.JLabel();
        jpgrow = new javax.swing.JPanel();
        jLabel43 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        txtStokSekrg = new javax.swing.JTextField();
        btnHps = new javax.swing.JButton();
        btnSmpn = new javax.swing.JButton();
        txtBrg = new javax.swing.JTextField();
        jLabel54 = new javax.swing.JLabel();
        txtIdbrg = new javax.swing.JTextField();
        jPanel15 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblGrowKit = new javax.swing.JTable();
        jplog = new javax.swing.JPanel();
        jLabel46 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tableLog = new javax.swing.JTable();
        jLabel53 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        txttgl = new javax.swing.JSpinner();
        txtjuml = new javax.swing.JTextField();
        jLabel47 = new javax.swing.JLabel();
        txtdigunakan = new javax.swing.JTextField();
        jLabel50 = new javax.swing.JLabel();
        btnClr = new javax.swing.JButton();
        btnGunakan = new javax.swing.JButton();
        txtbarang = new javax.swing.JTextField();
        jLabel55 = new javax.swing.JLabel();
        comboID = new javax.swing.JComboBox<>();
        btnDel = new javax.swing.JButton();
        jpdetek = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        upload = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jpnav.setBackground(new java.awt.Color(0, 51, 51));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("SISTEM HIDROPONIK");

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("TERPADU");

        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-plant-24(1).png"))); // NOI18N

        btnDashboard.setBackground(new java.awt.Color(0, 51, 51));
        btnDashboard.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDashboard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashboard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-home-24.png"))); // NOI18N
        btnDashboard.setText("Dashboard   ");
        btnDashboard.setBorder(null);
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnData.setBackground(new java.awt.Color(0, 51, 51));
        btnData.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnData.setForeground(new java.awt.Color(255, 255, 255));
        btnData.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-plant-24(2).png"))); // NOI18N
        btnData.setText("Data Sayuran   ");
        btnData.setBorder(null);
        btnData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDataActionPerformed(evt);
            }
        });

        btnHasil.setBackground(new java.awt.Color(0, 51, 51));
        btnHasil.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHasil.setForeground(new java.awt.Color(255, 255, 255));
        btnHasil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-basket-24.png"))); // NOI18N
        btnHasil.setText("Hasil Panen   ");
        btnHasil.setBorder(null);
        btnHasil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHasilActionPerformed(evt);
            }
        });

        btnPenjualan.setBackground(new java.awt.Color(0, 51, 51));
        btnPenjualan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPenjualan.setForeground(new java.awt.Color(255, 255, 255));
        btnPenjualan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-money-24.png"))); // NOI18N
        btnPenjualan.setText("Penjualan   ");
        btnPenjualan.setBorder(null);
        btnPenjualan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPenjualanActionPerformed(evt);
            }
        });

        btnLaporan.setBackground(new java.awt.Color(0, 51, 51));
        btnLaporan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLaporan.setForeground(new java.awt.Color(255, 255, 255));
        btnLaporan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-combo-chart-24.png"))); // NOI18N
        btnLaporan.setText("Inventori    ");
        btnLaporan.setBorder(null);
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        btnProfil.setBackground(new java.awt.Color(0, 51, 51));
        btnProfil.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnProfil.setForeground(new java.awt.Color(255, 255, 255));
        btnProfil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-user-24.png"))); // NOI18N
        btnProfil.setText("Profil    ");
        btnProfil.setBorder(null);
        btnProfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfilActionPerformed(evt);
            }
        });

        btnKeluar.setBackground(new java.awt.Color(0, 51, 51));
        btnKeluar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnKeluar.setForeground(new java.awt.Color(255, 255, 255));
        btnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-logout-24.png"))); // NOI18N
        btnKeluar.setText("Keluar   ");
        btnKeluar.setBorder(null);
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        btngrow.setBackground(new java.awt.Color(0, 51, 51));
        btngrow.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btngrow.setForeground(new java.awt.Color(255, 255, 255));
        btngrow.setIcon(new javax.swing.ImageIcon("C:\\Users\\acer\\Downloads\\icons8-shovel-24.png")); // NOI18N
        btngrow.setText("Grow Kit   ");
        btngrow.setBorder(null);
        btngrow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btngrowActionPerformed(evt);
            }
        });

        btnlog.setBackground(new java.awt.Color(0, 51, 51));
        btnlog.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnlog.setForeground(new java.awt.Color(255, 255, 255));
        btnlog.setIcon(new javax.swing.ImageIcon("C:\\Users\\acer\\Downloads\\icons8-log-24(1).png")); // NOI18N
        btnlog.setText("Log    ");
        btnlog.setBorder(null);
        btnlog.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlogActionPerformed(evt);
            }
        });

        btnDetek.setBackground(new java.awt.Color(0, 51, 51));
        btnDetek.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDetek.setForeground(new java.awt.Color(255, 255, 255));
        btnDetek.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-magnifier-24.png"))); // NOI18N
        btnDetek.setText("Deteksi");
        btnDetek.setBorder(null);
        btnDetek.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDetekActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jpnavLayout = new javax.swing.GroupLayout(jpnav);
        jpnav.setLayout(jpnavLayout);
        jpnavLayout.setHorizontalGroup(
            jpnavLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpnavLayout.createSequentialGroup()
                .addGroup(jpnavLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpnavLayout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(jLabel29))
                    .addGroup(jpnavLayout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(jLabel28))
                    .addGroup(jpnavLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jpnavLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel27)
                            .addComponent(btnData)
                            .addComponent(btnHasil)
                            .addComponent(btnPenjualan)
                            .addComponent(btnLaporan)
                            .addComponent(btnProfil)
                            .addComponent(btnDashboard)
                            .addComponent(btngrow)
                            .addComponent(btnlog)
                            .addComponent(btnDetek)
                            .addComponent(btnKeluar))))
                .addContainerGap(13, Short.MAX_VALUE))
        );
        jpnavLayout.setVerticalGroup(
            jpnavLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpnavLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel29)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel27)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel28)
                .addGap(18, 18, 18)
                .addComponent(btnDashboard)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnData)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnHasil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPenjualan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLaporan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnProfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btngrow)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnlog)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDetek)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnKeluar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jpisi.setBackground(new java.awt.Color(255, 255, 255));
        jpisi.setLayout(new java.awt.CardLayout());

        jpdash.setBackground(new java.awt.Color(255, 255, 255));

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel30.setText("Selamat Datang, Pengguna!");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-leaf-64.png"))); // NOI18N

        jLabel38.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel38.setText("Tanaman");

        jLabel41.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel41.setText("6");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel38)
                    .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(170, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel38)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel41))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(jLabel5)))
                .addContainerGap(34, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelGrafikLayout = new javax.swing.GroupLayout(panelGrafik);
        panelGrafik.setLayout(panelGrafikLayout);
        panelGrafikLayout.setHorizontalGroup(
            panelGrafikLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 745, Short.MAX_VALUE)
        );
        panelGrafikLayout.setVerticalGroup(
            panelGrafikLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 259, Short.MAX_VALUE)
        );

        jLabel39.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-leaf-64(2).png"))); // NOI18N

        jLabel40.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel40.setText("Jumlah Varietas");

        jLabel42.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel42.setText("6");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel39)
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel40)
                    .addComponent(jLabel42))
                .addContainerGap(137, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jLabel39))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel40)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel42)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jpdashLayout = new javax.swing.GroupLayout(jpdash);
        jpdash.setLayout(jpdashLayout);
        jpdashLayout.setHorizontalGroup(
            jpdashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpdashLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jpdashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpdashLayout.createSequentialGroup()
                        .addComponent(panelGrafik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpdashLayout.createSequentialGroup()
                        .addGroup(jpdashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jpdashLayout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(36, 36, 36)
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel30))
                        .addGap(23, 23, 23))))
        );
        jpdashLayout.setVerticalGroup(
            jpdashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpdashLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel30)
                .addGap(18, 18, 18)
                .addGroup(jpdashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelGrafik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(165, Short.MAX_VALUE))
        );

        jpisi.add(jpdash, "card2");

        jpdata.setBackground(new java.awt.Color(255, 255, 255));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel11.setText("Data Sayuran");

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnsawi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/istockphoto-526146502-612x612-1(1).jpg"))); // NOI18N
        btnsawi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsawiActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setText("SAWI HIJAU");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnsawi, javax.swing.GroupLayout.DEFAULT_SIZE, 182, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(jLabel12)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jLabel12)
                .addGap(2, 2, 2)
                .addComponent(btnsawi, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnselada.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/1yccyzmc.png"))); // NOI18N
        btnselada.setAlignmentY(0.0F);
        btnselada.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnselada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnseladaActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setText("SELADA");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnselada, javax.swing.GroupLayout.DEFAULT_SIZE, 173, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(jLabel13)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addComponent(jLabel13)
                .addGap(2, 2, 2)
                .addComponent(btnselada, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btntomat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/axo47m6l3rzxk4p.jpg"))); // NOI18N
        btntomat.setText(" ");
        btntomat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btntomatActionPerformed(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setText("PAKCOY");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btntomat, javax.swing.GroupLayout.DEFAULT_SIZE, 178, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel14)
                .addGap(69, 69, 69))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btntomat, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnkangkung.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/kangkung(1).jpg"))); // NOI18N
        btnkangkung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnkangkungActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setText("KANGKUNG");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnkangkung, javax.swing.GroupLayout.DEFAULT_SIZE, 182, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(jLabel15)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addComponent(jLabel15)
                .addGap(2, 2, 2)
                .addComponent(btnkangkung, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnbayam.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/bayam(1).jpg"))); // NOI18N
        btnbayam.setAlignmentY(0.0F);
        btnbayam.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnbayam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbayamActionPerformed(evt);
            }
        });

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel16.setText("BAYAM");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnbayam, javax.swing.GroupLayout.DEFAULT_SIZE, 173, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(jLabel16)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(jLabel16)
                .addGap(2, 2, 2)
                .addComponent(btnbayam, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btncabai.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/id-11134207-7r98x-lr0bkqb99dmuea.jpg"))); // NOI18N
        btncabai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncabaiActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel18.setText("SELEDRI");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btncabai, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel18)
                .addGap(68, 68, 68))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addComponent(jLabel18)
                .addGap(2, 2, 2)
                .addComponent(btncabai, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jpdataLayout = new javax.swing.GroupLayout(jpdata);
        jpdata.setLayout(jpdataLayout);
        jpdataLayout.setHorizontalGroup(
            jpdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpdataLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jpdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jpdataLayout.createSequentialGroup()
                        .addGroup(jpdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(74, 74, 74)
                        .addGroup(jpdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 84, Short.MAX_VALUE)
                        .addGroup(jpdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jpdataLayout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(26, 26, 26))
        );
        jpdataLayout.setVerticalGroup(
            jpdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpdataLayout.createSequentialGroup()
                .addGroup(jpdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpdataLayout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jpdataLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel11)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpdataLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 149, Short.MAX_VALUE)
                .addGroup(jpdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(122, 122, 122))
        );

        javax.swing.GroupLayout jpdtLayout = new javax.swing.GroupLayout(jpdt);
        jpdt.setLayout(jpdtLayout);
        jpdtLayout.setHorizontalGroup(
            jpdtLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 791, Short.MAX_VALUE)
            .addGroup(jpdtLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jpdata, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jpdtLayout.setVerticalGroup(
            jpdtLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 633, Short.MAX_VALUE)
            .addGroup(jpdtLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jpdata, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jpisi.add(jpdt, "card3");

        jppanen.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setText("Tanggal Panen");

        jSpinner1.setModel(new javax.swing.SpinnerDateModel());

        jButton8.setBackground(new java.awt.Color(204, 204, 255));
        jButton8.setText("Hapus");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jLabel17.setText("Berat (Kg)");

        jButton9.setBackground(new java.awt.Color(0, 102, 102));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("Tambah");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jTextField11.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jTextField11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField11ActionPerformed(evt);
            }
        });

        jLabel25.setText("Catatan");

        jTextField12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField12ActionPerformed(evt);
            }
        });

        jRadioButton1.setText("Baik");

        jRadioButton2.setText("Rusak");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Data Hasil Panen");

        jLabel26.setText("Kualitas");

        jLabel2.setText("Nama Sayur");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Titile 1", "Titile 2", "Titile 3", "Titile 4", "Titile 5"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jComboBox2.setFont(new java.awt.Font("MS Reference Sans Serif", 0, 12)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Produk", "Sawi", "Pakcoy", "Bayam", "Kangkung" }));
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jppanenLayout = new javax.swing.GroupLayout(jppanen);
        jppanen.setLayout(jppanenLayout);
        jppanenLayout.setHorizontalGroup(
            jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jppanenLayout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jppanenLayout.createSequentialGroup()
                        .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jppanenLayout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jppanenLayout.createSequentialGroup()
                                .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel17)
                                    .addComponent(jLabel25)
                                    .addComponent(jLabel26)
                                    .addComponent(jLabel3))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 419, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, 419, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jppanenLayout.createSequentialGroup()
                                .addComponent(jRadioButton1)
                                .addGap(97, 97, 97)
                                .addComponent(jRadioButton2))
                            .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, 419, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, 419, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jppanenLayout.createSequentialGroup()
                        .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jppanenLayout.createSequentialGroup()
                                .addComponent(jButton9)
                                .addGap(18, 18, 18)
                                .addComponent(jButton8))
                            .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 503, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel1)))
                        .addGap(1, 1, 1)))
                .addGap(215, 215, 215))
        );
        jppanenLayout.setVerticalGroup(
            jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jppanenLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(27, 27, 27)
                .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25)
                    .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton2)
                    .addComponent(jRadioButton1)
                    .addComponent(jLabel26))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jppanenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton9)
                    .addComponent(jButton8))
                .addContainerGap(191, Short.MAX_VALUE))
        );

        jpisi.add(jppanen, "card4");

        jplaporan.setBackground(new java.awt.Color(255, 255, 255));

        jLabel31.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel31.setText("Inventory");

        jPanel6.setBackground(new java.awt.Color(0, 51, 51));

        txtStok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStokActionPerformed(evt);
            }
        });

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setText("ID Sayur");

        jLabel33.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(255, 255, 255));
        jLabel33.setText("Nama Sayur");

        jLabel34.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(255, 255, 255));
        jLabel34.setText("Stok");

        btnsave.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnsave.setText("UPDATE");
        btnsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsaveActionPerformed(evt);
            }
        });

        jLabel49.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(255, 255, 255));
        jLabel49.setText("Harga Jual");

        txtHarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaActionPerformed(evt);
            }
        });

        btnHapus.setBackground(new java.awt.Color(255, 0, 0));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHapus.setForeground(new java.awt.Color(255, 255, 255));
        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnsave))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel34)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel33)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel32)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel49)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(15, 15, 15))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel32))
                .addGap(15, 15, 15)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel33))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnsave)
                            .addComponent(btnHapus))
                        .addGap(40, 40, 40))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(0, 6, Short.MAX_VALUE)
                        .addComponent(jLabel34)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel49)
                        .addGap(95, 95, 95))))
        );

        jPanel7.setBackground(new java.awt.Color(0, 51, 51));

        tbl_inv.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbl_inv.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_invMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tbl_inv);

        btnCari.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCari.setText("CARI");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 343, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(21, 21, 21))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCari)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(320, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jplaporanLayout = new javax.swing.GroupLayout(jplaporan);
        jplaporan.setLayout(jplaporanLayout);
        jplaporanLayout.setHorizontalGroup(
            jplaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jplaporanLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jplaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jplaporanLayout.createSequentialGroup()
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel31))
                .addGap(0, 54, Short.MAX_VALUE))
        );
        jplaporanLayout.setVerticalGroup(
            jplaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jplaporanLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(jLabel31)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jplaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(43, Short.MAX_VALUE))
        );

        jpisi.add(jplaporan, "card5");

        jppenjualan.setBackground(new java.awt.Color(255, 255, 255));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel8.setText("Penjualan Produk");

        jLabel9.setText("ID Sayur");

        jLabel20.setText("Harga");

        jLabel21.setText("Jumlah Beli");

        cmbIdSayur.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6" }));
        cmbIdSayur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbIdSayurActionPerformed(evt);
            }
        });

        txtPrice.setEditable(false);
        txtPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPriceActionPerformed(evt);
            }
        });

        txtJumlahBeli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJumlahBeliActionPerformed(evt);
            }
        });

        btnInput.setBackground(new java.awt.Color(0, 102, 102));
        btnInput.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnInput.setForeground(new java.awt.Color(255, 255, 255));
        btnInput.setText("INPUT");
        btnInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInputActionPerformed(evt);
            }
        });

        btnBtl.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnBtl.setText("BATAL");
        btnBtl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBtlActionPerformed(evt);
            }
        });

        jLabel48.setText("Nama Sayur");

        jPanel18.setBackground(new java.awt.Color(0, 51, 51));
        jPanel18.setForeground(new java.awt.Color(0, 51, 51));

        tbl_pembeli.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5"
            }
        ));
        jScrollPane4.setViewportView(tbl_pembeli);

        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Total Bayar");

        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Jumlah Bayar");

        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Jumlah Kembalian");

        txtTotalBayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalBayarActionPerformed(evt);
            }
        });

        btnTotal.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTotal.setText("TOTAL");
        btnTotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTotalActionPerformed(evt);
            }
        });

        btnCetak.setBackground(new java.awt.Color(0, 102, 102));
        btnCetak.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCetak.setForeground(new java.awt.Color(255, 255, 255));
        btnCetak.setText("CETAK STRUK");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        jLabel45.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(255, 255, 255));
        jLabel45.setText("Pembelian Produk");

        btnKembalian.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnKembalian.setText("HITUNG");
        btnKembalian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembalianActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel18Layout.createSequentialGroup()
                            .addGap(16, 16, 16)
                            .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel45)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel18Layout.createSequentialGroup()
                            .addGap(160, 160, 160)
                            .addComponent(btnTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(40, 40, 40)
                            .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel23)
                                .addComponent(jLabel22))
                            .addGap(18, 18, 18)
                            .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtUangDibayar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtTotalBayar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                            .addGap(159, 159, 159)
                            .addComponent(btnKembalian)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jLabel24)
                            .addGap(18, 18, 18)
                            .addComponent(txtKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel45)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTotal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUangDibayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24)
                    .addComponent(btnKembalian))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCetak)
                .addContainerGap(96, Short.MAX_VALUE))
        );

        btnClear.setBackground(new java.awt.Color(255, 0, 0));
        btnClear.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClear.setForeground(new java.awt.Color(255, 255, 255));
        btnClear.setText("HAPUS");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        namaSayur.setEditable(false);

        javax.swing.GroupLayout jppenjualanLayout = new javax.swing.GroupLayout(jppenjualan);
        jppenjualan.setLayout(jppenjualanLayout);
        jppenjualanLayout.setHorizontalGroup(
            jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jppenjualanLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jppenjualanLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jppenjualanLayout.createSequentialGroup()
                        .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel21)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jppenjualanLayout.createSequentialGroup()
                                .addComponent(btnBtl, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
                                .addGap(18, 18, 18)
                                .addComponent(btnInput, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jppenjualanLayout.createSequentialGroup()
                                .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel48)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel20))
                                .addGap(27, 27, 27)
                                .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtPrice)
                                    .addComponent(cmbIdSayur, javax.swing.GroupLayout.Alignment.TRAILING, 0, 144, Short.MAX_VALUE)
                                    .addComponent(txtJumlahBeli)
                                    .addComponent(namaSayur)))
                            .addComponent(btnClear, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(jPanel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(37, 37, 37))))
        );
        jppenjualanLayout.setVerticalGroup(
            jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jppenjualanLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel8)
                .addGap(20, 20, 20)
                .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jppenjualanLayout.createSequentialGroup()
                        .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(cmbIdSayur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel48)
                            .addComponent(namaSayur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel20)
                            .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel21)
                            .addComponent(txtJumlahBeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(40, 40, 40)
                        .addGroup(jppenjualanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnBtl, javax.swing.GroupLayout.DEFAULT_SIZE, 54, Short.MAX_VALUE)
                            .addComponent(btnInput, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jppjLayout = new javax.swing.GroupLayout(jppj);
        jppj.setLayout(jppjLayout);
        jppjLayout.setHorizontalGroup(
            jppjLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jppenjualan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jppjLayout.setVerticalGroup(
            jppjLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jppjLayout.createSequentialGroup()
                .addComponent(jppenjualan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jpisi.add(jppj, "card7");

        jpProfilPengguna.setBackground(new java.awt.Color(255, 255, 255));

        jpprofil.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setText("Profil Pengguna");

        jLabel6.setText("E-mail");

        jLabel7.setText("Username");

        jLabel10.setText("Alamat");

        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });

        txtAlamat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAlamatActionPerformed(evt);
            }
        });

        btnSimpan.setBackground(new java.awt.Color(0, 102, 102));
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setText("SIMPAN");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnEdit.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEdit.setText("EDIT PROFIL");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        lblFoto.setIcon(new javax.swing.ImageIcon("C:\\Users\\acer\\Downloads\\profil(1).jpg")); // NOI18N

        javax.swing.GroupLayout jpprofilLayout = new javax.swing.GroupLayout(jpprofil);
        jpprofil.setLayout(jpprofilLayout);
        jpprofilLayout.setHorizontalGroup(
            jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpprofilLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel4))
            .addGroup(jpprofilLayout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(lblFoto)
                .addGap(53, 53, 53)
                .addGroup(jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6))
                .addGroup(jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpprofilLayout.createSequentialGroup()
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jpprofilLayout.createSequentialGroup()
                            .addGap(59, 59, 59)
                            .addGroup(jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpprofilLayout.createSequentialGroup()
                                    .addComponent(btnSimpan)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnEdit))
                                .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpprofilLayout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        jpprofilLayout.setVerticalGroup(
            jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpprofilLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jLabel4)
                .addGap(50, 50, 50)
                .addGroup(jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpprofilLayout.createSequentialGroup()
                        .addGroup(jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(8, 8, 8)
                        .addGroup(jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(8, 8, 8)
                        .addGroup(jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10))
                        .addGap(48, 48, 48)
                        .addGroup(jpprofilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEdit)
                            .addComponent(btnSimpan)))
                    .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(281, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jpProfilPenggunaLayout = new javax.swing.GroupLayout(jpProfilPengguna);
        jpProfilPengguna.setLayout(jpProfilPenggunaLayout);
        jpProfilPenggunaLayout.setHorizontalGroup(
            jpProfilPenggunaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 791, Short.MAX_VALUE)
            .addGroup(jpProfilPenggunaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jpprofil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jpProfilPenggunaLayout.setVerticalGroup(
            jpProfilPenggunaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 633, Short.MAX_VALUE)
            .addGroup(jpProfilPenggunaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jpprofil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jpisi.add(jpProfilPengguna, "card8");

        jpgrow.setBackground(new java.awt.Color(255, 255, 255));

        jLabel43.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel43.setText("Grow Kit");

        jPanel9.setBackground(new java.awt.Color(0, 51, 51));

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(255, 255, 255));
        jLabel35.setText("Barang");

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(255, 255, 255));
        jLabel36.setText("Stok");

        txtStokSekrg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStokSekrgActionPerformed(evt);
            }
        });

        btnHps.setBackground(new java.awt.Color(255, 0, 0));
        btnHps.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHps.setForeground(new java.awt.Color(255, 255, 255));
        btnHps.setText("HAPUS");
        btnHps.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHpsActionPerformed(evt);
            }
        });

        btnSmpn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSmpn.setText("UPDATE");
        btnSmpn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSmpnActionPerformed(evt);
            }
        });

        jLabel54.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel54.setForeground(new java.awt.Color(255, 255, 255));
        jLabel54.setText("ID Barang");

        txtIdbrg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdbrgActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel35)
                            .addComponent(jLabel36)
                            .addComponent(jLabel54))
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(txtBrg))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtIdbrg, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(txtStokSekrg, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(1, 1, 1))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(btnHps)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSmpn, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIdbrg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel54))
                .addGap(12, 12, 12)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel35)
                    .addComponent(txtBrg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtStokSekrg, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel36, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 131, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSmpn)
                    .addComponent(btnHps))
                .addGap(28, 28, 28))
        );

        jPanel15.setBackground(new java.awt.Color(0, 51, 51));

        tblGrowKit.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        tblGrowKit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGrowKitMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblGrowKit);

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(52, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jpgrowLayout = new javax.swing.GroupLayout(jpgrow);
        jpgrow.setLayout(jpgrowLayout);
        jpgrowLayout.setHorizontalGroup(
            jpgrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpgrowLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jpgrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel43)
                    .addGroup(jpgrowLayout.createSequentialGroup()
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        jpgrowLayout.setVerticalGroup(
            jpgrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpgrowLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel43)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jpgrowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(163, Short.MAX_VALUE))
        );

        jpisi.add(jpgrow, "card8");

        jplog.setBackground(new java.awt.Color(255, 255, 255));

        jLabel46.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel46.setText("Aktivitas");

        jPanel16.setBackground(new java.awt.Color(0, 51, 51));

        tableLog.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5"
            }
        ));
        tableLog.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableLogMouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(tableLog);

        jLabel53.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel53.setForeground(new java.awt.Color(255, 255, 255));
        jLabel53.setText("Daftar Penggunaan");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel53)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 387, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel53)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(121, Short.MAX_VALUE))
        );

        jPanel17.setBackground(new java.awt.Color(0, 51, 51));

        jLabel51.setForeground(new java.awt.Color(255, 255, 255));
        jLabel51.setText("Jumlah");

        jLabel52.setForeground(new java.awt.Color(255, 255, 255));
        jLabel52.setText("Keterangan");

        txttgl.setModel(new javax.swing.SpinnerDateModel(new java.util.Date(), null, null, java.util.Calendar.WEEK_OF_MONTH));

        jLabel47.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(255, 255, 255));
        jLabel47.setText("Barang");

        txtdigunakan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdigunakanActionPerformed(evt);
            }
        });

        jLabel50.setForeground(new java.awt.Color(255, 255, 255));
        jLabel50.setText("Tanggal");

        btnClr.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClr.setText("CLEAR");
        btnClr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClrActionPerformed(evt);
            }
        });

        btnGunakan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnGunakan.setText("GUNAKAN");
        btnGunakan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGunakanActionPerformed(evt);
            }
        });

        txtbarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtbarangActionPerformed(evt);
            }
        });

        jLabel55.setForeground(new java.awt.Color(255, 255, 255));
        jLabel55.setText("ID Barang");

        comboID.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboIDActionPerformed(evt);
            }
        });

        btnDel.setBackground(new java.awt.Color(255, 0, 0));
        btnDel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDel.setForeground(new java.awt.Color(255, 255, 255));
        btnDel.setText("HAPUS");
        btnDel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel17Layout.createSequentialGroup()
                        .addGap(0, 23, Short.MAX_VALUE)
                        .addComponent(btnDel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnClr)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnGunakan))
                    .addGroup(jPanel17Layout.createSequentialGroup()
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel47)
                            .addComponent(jLabel55)
                            .addComponent(jLabel50)
                            .addComponent(jLabel51)
                            .addComponent(jLabel52))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtdigunakan)
                            .addComponent(txtjuml)
                            .addComponent(txttgl)
                            .addComponent(comboID, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtbarang))))
                .addGap(15, 15, 15))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel55)
                    .addComponent(comboID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtbarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel50)
                    .addComponent(txttgl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel51)
                    .addComponent(txtjuml, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel52)
                    .addComponent(txtdigunakan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGunakan)
                    .addComponent(btnClr)
                    .addComponent(btnDel))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout jplogLayout = new javax.swing.GroupLayout(jplog);
        jplog.setLayout(jplogLayout);
        jplogLayout.setHorizontalGroup(
            jplogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jplogLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jplogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jplogLayout.createSequentialGroup()
                        .addComponent(jPanel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12))
                    .addGroup(jplogLayout.createSequentialGroup()
                        .addComponent(jLabel46)
                        .addContainerGap())))
        );
        jplogLayout.setVerticalGroup(
            jplogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jplogLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel46)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jplogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(114, Short.MAX_VALUE))
        );

        jpisi.add(jplog, "card9");

        jpdetek.setBackground(new java.awt.Color(255, 255, 255));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel19.setText("Deteksi Tanaman");

        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-upload-100.png"))); // NOI18N

        jLabel44.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        jLabel44.setText("Untuk mengetahui kondisi sayuran silahkan upload foto sayuran");

        upload.setBackground(new java.awt.Color(0, 51, 51));
        upload.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        upload.setForeground(new java.awt.Color(255, 255, 255));
        upload.setText("UPLOAD");
        upload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                uploadActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jpdetekLayout = new javax.swing.GroupLayout(jpdetek);
        jpdetek.setLayout(jpdetekLayout);
        jpdetekLayout.setHorizontalGroup(
            jpdetekLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpdetekLayout.createSequentialGroup()
                .addGroup(jpdetekLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpdetekLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel19))
                    .addGroup(jpdetekLayout.createSequentialGroup()
                        .addGap(344, 344, 344)
                        .addComponent(jLabel37))
                    .addGroup(jpdetekLayout.createSequentialGroup()
                        .addGap(225, 225, 225)
                        .addComponent(jLabel44))
                    .addGroup(jpdetekLayout.createSequentialGroup()
                        .addGap(357, 357, 357)
                        .addComponent(upload)))
                .addContainerGap(224, Short.MAX_VALUE))
        );
        jpdetekLayout.setVerticalGroup(
            jpdetekLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpdetekLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel19)
                .addGap(106, 106, 106)
                .addComponent(jLabel37)
                .addGap(18, 18, 18)
                .addComponent(jLabel44)
                .addGap(18, 18, 18)
                .addComponent(upload)
                .addContainerGap(306, Short.MAX_VALUE))
        );

        jpisi.add(jpdetek, "card10");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jpnav, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jpisi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpnav, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jpisi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        // Aktifkan field untuk diedit

       btnSimpan.addActionListener(new java.awt.event.ActionListener() {
       public void actionPerformed(java.awt.event.ActionEvent evt) {
        String alamat = txtAlamat.getText();
        // Simpan data ke database kalau perlu

        // Kunci input kembali
        txtAlamat.setEditable(false);
        lblFoto.setEnabled(false);
        btnSimpan.setEnabled(false);
        btnEdit.setEnabled(true);
    }
});
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void txtJumlahBeliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJumlahBeliActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJumlahBeliActionPerformed

    private void txtTotalBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalBayarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalBayarActionPerformed

    private void btnsawiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsawiActionPerformed
        // TODO add your handling code here:
        Sawi sw = new Sawi();
        sw.setVisible(true);
    }//GEN-LAST:event_btnsawiActionPerformed

    private void btnseladaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnseladaActionPerformed
        // TODO add your handling code here:
        Selada sld = new Selada();
        sld.setVisible(true);
    }//GEN-LAST:event_btnseladaActionPerformed

    private void btntomatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntomatActionPerformed
        // TODO add your handling code here:
        Pakcoy pk = new Pakcoy();
        pk.setVisible(true);
    }//GEN-LAST:event_btntomatActionPerformed

    private void btnkangkungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnkangkungActionPerformed
        // TODO add your handling code here:
        Kangkung kk = new Kangkung();
        kk.setVisible(true);
    }//GEN-LAST:event_btnkangkungActionPerformed

    private void btnbayamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbayamActionPerformed
        // TODO add your handling code here:
        Bayam by = new Bayam();
        by.setVisible(true);
    }//GEN-LAST:event_btnbayamActionPerformed

    private void btncabaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncabaiActionPerformed
        // TODO add your handling code here:
        Seledri sl = new Seledri();
        sl.setVisible(true);
    }//GEN-LAST:event_btncabaiActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        jTextField11.setText(""); // berat
        jTextField12.setText(""); // catatan

        // Reset spinner ke hari ini
        jSpinner1.setValue(new java.util.Date());

        // Hapus pilihan radio button
        jRadioButton1.setSelected(false);
        jRadioButton2.setSelected(false);

        // Reset ComboBox ke pilihan pertama
        if (jComboBox2.getItemCount() > 0) {
            jComboBox2.setSelectedIndex(0);
        }
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow != -1) {
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

            String namaSayur = model.getValueAt(selectedRow, 0).toString();
            String tanggalPanen = model.getValueAt(selectedRow, 1).toString();
            float beratKg = Float.parseFloat(model.getValueAt(selectedRow, 2).toString());
            String catatan = model.getValueAt(selectedRow, 3).toString();
            String kualitas = model.getValueAt(selectedRow, 4).toString();

            try {
                Connection conn = koneksi.configDB();
                String sql = "DELETE FROM hasil_panen WHERE nama_sayur = ? AND tanggal_panen = ? AND berat_kg = ? AND catatan = ? AND kualitas = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, namaSayur);
                stmt.setString(2, tanggalPanen);
                stmt.setFloat(3, beratKg);
                stmt.setString(4, catatan);
                stmt.setString(5, kualitas);

                int rowsDeleted = stmt.executeUpdate();

                if (rowsDeleted > 0) {
                    model.removeRow(selectedRow); // Hapus dari JTable
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus dari database.");
                } else {
                    JOptionPane.showMessageDialog(this, "Data tidak ditemukan di database.");
                }

                stmt.close();
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Gagal menghapus data dari database.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Pilih baris data terlebih dahulu.");
        }

        // Reset form input
        jTextField11.setText(""); // berat
        jTextField12.setText(""); // catatan
        jSpinner1.setValue(new java.util.Date());
        jRadioButton1.setSelected(false);
        jRadioButton2.setSelected(false);
        if (jComboBox2.getItemCount() > 0) {
            jComboBox2.setSelectedIndex(0);
        }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        String namaSayur = jComboBox2.getSelectedItem().toString();
        Date tanggal = (Date) jSpinner1.getValue();
        float berat = Float.parseFloat(jTextField11.getText());
        String catatan = jTextField12.getText();
        String kualitas = jRadioButton1.isSelected() ? "Baik" : "Rusak";

        try {
            Connection conn = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/logindb", "root", "");
            String sql = "INSERT INTO hasil_panen (nama_sayur, tanggal_panen, berat_kg, catatan, kualitas) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, namaSayur);
            stmt.setDate(2, new java.sql.Date(tanggal.getTime()));
            stmt.setFloat(3, berat);
            stmt.setString(4, catatan);
            stmt.setString(5, kualitas);
            stmt.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(this, "Data panen berhasil ditambahkan!");
            loadHasilPanenToTable(); // reload table
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gagal menambahkan data panen.");
        }
        
        /*DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

        String namaSayur = jComboBox2.getSelectedItem().toString();
        String berat = jTextField11.getText();
        String catatan = jTextField12.getText();

        // Ambil tanggal dari Spinner
        java.util.Date tanggalPanen = (java.util.Date) jSpinner1.getValue();
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
        String tanggal = sdf.format(tanggalPanen);

        String kualitas = "";
        if (jRadioButton1.isSelected()) {
            kualitas = "Baik";
        } else if (jRadioButton2.isSelected()) {
            kualitas = "Rusak";
        }

        // Tambahkan data ke tabel
        
        model.insertRow(0, new Object[]{namaSayur, tanggal, berat, catatan, kualitas});

        // Reset input
        jTextField11.setText("");
        jTextField12.setText("");
        jRadioButton1.setSelected(false);
        jRadioButton2.setSelected(false);*/
    }//GEN-LAST:event_jButton9ActionPerformed

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        // TODO add your handling code here:
        
        btnDashboard.setFocusPainted(false);       // Hilangkan border fokus
        btnDashboard.setBorderPainted(false);      // Hilangkan border 3D
        btnDashboard.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnDashboard.setOpaque(true);              // Aktifkan warna background kustom
        btnDashboard.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnDashboard.setForeground(Color.WHITE);   // Warna teks putih


        jpisi.removeAll();
        jpisi.repaint();
        jpisi.revalidate();
        
        //menambahkan ke panel
        
        jpisi.add(jpdash);
        jpisi.repaint();
        jpisi.revalidate();
        tampilkanGrafikPanen();
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDataActionPerformed
        // TODO add your handling code here:
        jpisi.removeAll();
        jpisi.repaint();
        jpisi.revalidate();
        
        //menambahkan ke panel
        
        jpisi.add(jpdt);
        jpisi.repaint();
        jpisi.revalidate();
        
        btnData.setFocusPainted(false);       // Hilangkan border fokus
        btnData.setBorderPainted(false);      // Hilangkan border 3D
        btnData.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnData.setOpaque(true);              // Aktifkan warna background kustom
        btnData.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnData.setForeground(Color.WHITE);   // Warna teks putih

    }//GEN-LAST:event_btnDataActionPerformed

    private void btnPenjualanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPenjualanActionPerformed
        // TODO add your handling code here:
        jpisi.removeAll();
        jpisi.repaint();
        jpisi.revalidate();
        
        //menambahkan ke panel
        
        jpisi.add(jppj);
        jpisi.repaint();
        jpisi.revalidate();
        
        btnPenjualan.setFocusPainted(false);       // Hilangkan border fokus
        btnPenjualan.setBorderPainted(false);      // Hilangkan border 3D
        btnPenjualan.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnPenjualan.setOpaque(true);              // Aktifkan warna background kustom
        btnPenjualan.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnPenjualan.setForeground(Color.WHITE);   // Warna teks putih
        tabelPenjualan();
    }//GEN-LAST:event_btnPenjualanActionPerformed

    private void btnHasilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHasilActionPerformed
        // TODO add your handling code here:
        jpisi.removeAll();
        jpisi.repaint();
        jpisi.revalidate();
        
        //menambahkan ke panel
        
        jpisi.add(jppanen);
        jpisi.repaint();
        jpisi.revalidate();
        
        btnHasil.setFocusPainted(false);       // Hilangkan border fokus
        btnHasil.setBorderPainted(false);      // Hilangkan border 3D
        btnHasil.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnHasil.setOpaque(true);              // Aktifkan warna background kustom
        btnHasil.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnHasil.setForeground(Color.WHITE);   // Warna teks putih
        
        cardLayout.show(jpisi, "card4"); // buka panel jppanen
        try {
            loadHasilPanenToTable();
        } catch (IOException ex) {
            Logger.getLogger(Menu.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnHasilActionPerformed

    private void btnProfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfilActionPerformed
        // TODO add your handling code here:
        jpisi.removeAll();
        jpisi.repaint();
        jpisi.revalidate();
        
        //menambahkan ke panel
        
        jpisi.add(jpProfilPengguna);
        jpisi.repaint();
        jpisi.revalidate();
        
        btnProfil.setFocusPainted(false);       // Hilangkan border fokus
        btnProfil.setBorderPainted(false);      // Hilangkan border 3D
        btnProfil.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnProfil.setOpaque(true);              // Aktifkan warna background kustom
        btnProfil.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnProfil.setForeground(Color.WHITE);   // Warna teks putih
        cardLayout.show(jpisi, "jpProfile");
        tampilkanProfil(usernameLogin); // usernameLogin = username yg sedang login
    }//GEN-LAST:event_btnProfilActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        // TODO add your handling code here:
        jpisi.removeAll();
        jpisi.repaint();
        jpisi.revalidate();
        
        //menambahkan ke panel
        
        jpisi.add(jplaporan);
        jpisi.repaint();
        jpisi.revalidate();
        
        btnLaporan.setFocusPainted(false);       // Hilangkan border fokus
        btnLaporan.setBorderPainted(false);      // Hilangkan border 3D
        btnLaporan.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnLaporan.setOpaque(true);              // Aktifkan warna background kustom
        btnLaporan.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnLaporan.setForeground(Color.WHITE);   // Warna teks putih
        tampilkanData();
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // TODO add your handling code here:
        
        btnKeluar.setFocusPainted(false);       // Hilangkan border fokus
        btnKeluar.setBorderPainted(false);      // Hilangkan border 3D
        btnKeluar.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnKeluar.setOpaque(true);              // Aktifkan warna background kustom
        btnKeluar.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnKeluar.setForeground(Color.WHITE);   // Warna teks putih
        
        Login lo = new Login();
        lo.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void txtStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStokActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStokActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        int selectedRow = tbl_inv.getSelectedRow();
        if (selectedRow != -1) {
            DefaultTableModel model = (DefaultTableModel) tbl_inv.getModel();
            model.removeRow(selectedRow);
        } else {
            JOptionPane.showMessageDialog(this, "Pilih baris yang ingin dihapus.");
        }

            try {
            Connection conn = koneksi.getConnection();
            String sql = "DELETE FROM inventory WHERE id_sayuran=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtId.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
            tampilkanData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus: " + e.getMessage());
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void jTextField12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField12ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField12ActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void jTextField11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField11ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField11ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jTable1MouseClicked

    private void txtAlamatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAlamatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAlamatActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        // TODO add your handling code here:
        btnEdit.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
        txtAlamat.setEditable(true);
        lblFoto.setEnabled(true); // jika ada event click untuk pilih gambar
        btnSimpan.setEnabled(true);
        btnEdit.setEnabled(false);
    }
});

        
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveActionPerformed
        try {
            Connection conn = koneksi.getConnection();
            String id = txtId.getText();
            String nama = txtNama.getText();
            int stok = Integer.parseInt(txtStok.getText());
            double harga = Double.parseDouble(txtHarga.getText());

            // 1. Cek apakah id_sayuran sudah ada
            String sqlCek = "SELECT COUNT(*) FROM inventory WHERE id_sayuran = ?";
            PreparedStatement psCek = conn.prepareStatement(sqlCek);
            psCek.setString(1, id);
            ResultSet rs = psCek.executeQuery();
            rs.next();
            int count = rs.getInt(1);

            if (count > 0) {
                // 2. Jika ada, lakukan update
                String sqlUpdate = "UPDATE inventory SET nama = ?, stok = ?, harga_jual = ? WHERE id_sayuran = ?";
                PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate);
                psUpdate.setString(1, nama);
                psUpdate.setInt(2, stok);
                psUpdate.setDouble(3, harga);
                psUpdate.setString(4, id);
                psUpdate.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil diperbarui!");
            } else {
                // 3. Jika tidak ada, lakukan insert
                String sqlInsert = "INSERT INTO inventory (id_sayuran, nama, stok, harga_jual) VALUES (?, ?, ?, ?)";
                PreparedStatement psInsert = conn.prepareStatement(sqlInsert);
                psInsert.setString(1, id);
                psInsert.setString(2, nama);
                psInsert.setInt(3, stok);
                psInsert.setDouble(4, harga);
                psInsert.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data baru berhasil ditambahkan!");
            }

            tampilkanData(); // refresh tabel
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan: " + e.getMessage());
        }
    }//GEN-LAST:event_btnsaveActionPerformed

    private void btngrowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btngrowActionPerformed
        // TODO add your handling code here:
        jpisi.removeAll();
        jpisi.repaint();
        jpisi.revalidate();
        
        //menambahkan ke panel
        
        jpisi.add(jpgrow);
        jpisi.repaint();
        jpisi.revalidate();
        
        btnlog.setFocusPainted(false);       // Hilangkan border fokus
        btnlog.setBorderPainted(false);      // Hilangkan border 3D
        btnlog.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnlog.setOpaque(true);              // Aktifkan warna background kustom
        btnlog.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnlog.setForeground(Color.WHITE);   // Warna teks putih
        
        btngrow.setFocusPainted(false);       // Hilangkan border fokus
        btngrow.setBorderPainted(false);      // Hilangkan border 3D
        btngrow.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btngrow.setOpaque(true);              // Aktifkan warna background kustom
        btngrow.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btngrow.setForeground(Color.WHITE);   // Warna teks putih
        growKit();
    }//GEN-LAST:event_btngrowActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logindb", "root", "");
            conn.setAutoCommit(false);
            DefaultTableModel model = (DefaultTableModel) tbl_pembeli.getModel();
            
            double totalBayar = Double.parseDouble(txtTotalBayar.getText());
            double uangDibayar = Double.parseDouble(txtUangDibayar.getText()); // misalnya dari JTextField

            if (uangDibayar < totalBayar) {
                JOptionPane.showMessageDialog(null, "Uang yang dibayar kurang dari total harga!", "Pembayaran Gagal", JOptionPane.WARNING_MESSAGE);
                return; // hentikan eksekusi
            }
            
            // 1. Simpan transaksi utama ke tabel penjualan
            PreparedStatement psPenjualan = conn.prepareStatement(
                "INSERT INTO penjualan(total_harga, tanggal) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
            psPenjualan.setDouble(1, totalBayar);
            psPenjualan.setDate(2, new java.sql.Date(System.currentTimeMillis()));
            psPenjualan.executeUpdate();

            // Ambil id_transaksi yang baru dibuat
            ResultSet rs = psPenjualan.getGeneratedKeys();
            int idTransaksi = 0;
            if (rs.next()) {
                idTransaksi = rs.getInt(1);
            }

            // 2. Simpan item-item ke tabel detail_penjualan
            PreparedStatement psDetail = conn.prepareStatement(
                "INSERT INTO detail_penjualan(id_transaksi, id_sayuran, nama, harga, jumlah_beli, jumlah_harga) VALUES (?, ?, ?, ?, ?, ?)"
            );

            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0) == null || model.getValueAt(i, 1) == null ||
                    model.getValueAt(i, 2) == null || model.getValueAt(i, 3) == null || model.getValueAt(i, 4) == null) {
                    continue;
                }

                String idSayur = model.getValueAt(i, 0).toString();
                String nama = model.getValueAt(i, 1).toString();
                double harga = Double.parseDouble(model.getValueAt(i, 2).toString());
                double jumlah = Double.parseDouble(model.getValueAt(i, 3).toString());
                double subtotal = Double.parseDouble(model.getValueAt(i, 4).toString());

                // Simpan ke detail_penjualan
                psDetail.setInt(1, idTransaksi);
                psDetail.setString(2, idSayur);
                psDetail.setString(3, nama);
                psDetail.setDouble(4, harga);
                psDetail.setDouble(5, jumlah);
                psDetail.setDouble(6, subtotal);
                psDetail.executeUpdate();

                // Kurangi stok di inventory
                PreparedStatement psStok = conn.prepareStatement(
                    "UPDATE inventory SET stok = stok - ? WHERE id_sayuran = ?");
                psStok.setDouble(1, jumlah);
                psStok.setString(2, idSayur);
                psStok.executeUpdate();
            }

            conn.commit();

            // === CETAK STRUK PDF ===
            Document document = new Document();
            String namaFile = "Struk_Penjualan_" + idTransaksi + ".pdf";
            PdfWriter.getInstance(document, new FileOutputStream(namaFile));
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
            Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
            Font regularFont = FontFactory.getFont(FontFactory.HELVETICA, 10);

            document.add(new Paragraph("TOKO HIDROPONIK TERPADU", titleFont));
            document.add(new Paragraph("Jl. Universitas Negeri Surabaya No. 123, Surabaya", regularFont));
            document.add(new Paragraph("ID Transaksi : " + idTransaksi, regularFont));
            document.add(new Paragraph("Tanggal : " + new java.sql.Date(System.currentTimeMillis()), regularFont));
            document.add(new Paragraph("====================================", boldFont));
            document.add(new Paragraph("No  Nama        Qty   Harga   Total", boldFont));
            document.add(new Paragraph("------------------------------------", regularFont));

            for (int i = 0; i < model.getRowCount(); i++) {
                String nama = model.getValueAt(i, 1).toString();
                String harga = model.getValueAt(i, 2).toString();
                String jumlah = model.getValueAt(i, 3).toString();
                String total = model.getValueAt(i, 4).toString();

                String baris = String.format("%-3s %-10s %3s %7s %7s",
                        (i + 1),
                        nama.length() > 10 ? nama.substring(0, 10) : nama,
                        jumlah, harga, total);

                document.add(new Paragraph(baris, regularFont));
            }

            document.add(new Paragraph("------------------------------------", regularFont));
            document.add(new Paragraph("TOTAL BAYAR: Rp " + txtTotalBayar.getText(), boldFont));
            document.add(new Paragraph("Uang Dibayar : Rp " + txtUangDibayar.getText(), regularFont));
            document.add(new Paragraph("Kembalian    : Rp " + txtKembalian.getText(), regularFont));
            document.add(new Paragraph("====================================", boldFont));
            document.add(new Paragraph("Terima kasih telah berbelanja!", regularFont));

            document.close();

            JOptionPane.showMessageDialog(null, "Transaksi berhasil dan struk dicetak!");

            model.setRowCount(0);
            txtTotalBayar.setText("");

            File pdfFile = new File(namaFile);
            if (pdfFile.exists()) {
                Desktop.getDesktop().open(pdfFile);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mencetak struk: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCetakActionPerformed

    private void btnBtlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBtlActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBtlActionPerformed

    private void cmbIdSayurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbIdSayurActionPerformed
        String selectedId = cmbIdSayur.getSelectedItem().toString();

        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logindb", "root", "");
            String sql = "SELECT nama, harga_jual FROM inventory WHERE id_sayuran = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, selectedId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                namaSayur.setText(rs.getString("nama")); // tampilkan nama
                txtPrice.setText(rs.getString("harga_jual")); // tampilkan harga
            }

            rs.close();
            pst.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mengambil data sayur: " + e.getMessage());
        }
    }//GEN-LAST:event_cmbIdSayurActionPerformed

    private void btnlogActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlogActionPerformed
        jpisi.removeAll();
        jpisi.repaint();
        jpisi.revalidate();
        
        //menambahkan ke panel
        
        jpisi.add(jplog);
        jpisi.repaint();
        jpisi.revalidate();
        
        btnLaporan.setFocusPainted(false);       // Hilangkan border fokus
        btnLaporan.setBorderPainted(false);      // Hilangkan border 3D
        btnLaporan.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnLaporan.setOpaque(true);              // Aktifkan warna background kustom
        btnLaporan.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnLaporan.setForeground(Color.WHITE);   // Warna teks putih
        
        loadComboID();
        loadLogbookData();
    }//GEN-LAST:event_btnlogActionPerformed

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
        
         String keyword = txtCari.getText(); // ambil kata kunci dari inputan pencarian
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Sayuran");
        model.addColumn("Nama");
        model.addColumn("Stok");
        model.addColumn("Harga Jual");

        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT * FROM inventory WHERE id_sayuran LIKE ? OR nama LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + keyword + "%");
            pst.setString(2, "%" + keyword + "%");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("id_sayuran"),
                    rs.getString("nama"),
                    rs.getInt("stok"),
                    rs.getDouble("harga_jual")
                });
            }

            tbl_inv.setModel(model); // tampilkan hasil pencarian di tabel
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mencari data: " + e.getMessage());
            
            if (keyword.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Masukkan kata kunci pencarian!");
            return;
        }

        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void tbl_invMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_invMouseClicked
        int baris = tbl_inv.getSelectedRow();
        txtId.setText(tbl_inv.getValueAt(baris, 0).toString());
        txtNama.setText(tbl_inv.getValueAt(baris, 1).toString());
        txtStok.setText(tbl_inv.getValueAt(baris, 2).toString());
        txtHarga.setText(tbl_inv.getValueAt(baris, 3).toString());
    }//GEN-LAST:event_tbl_invMouseClicked

    private void txtPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPriceActionPerformed

    private void txtHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHargaActionPerformed

    private void txtStokSekrgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStokSekrgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStokSekrgActionPerformed

    private void btnHpsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHpsActionPerformed
        try {
            Connection conn = koneksi.getConnection();
            int id = Integer.parseInt(txtIdbrg.getText());

            int confirm = JOptionPane.showConfirmDialog(null, "Yakin ingin menghapus data dengan ID: " + id + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String deleteSql = "DELETE FROM grow_kit WHERE id_barang = ?";
                PreparedStatement psDelete = conn.prepareStatement(deleteSql);
                psDelete.setInt(1, id);
                psDelete.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
                tampilkanDataGrowKit();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnHpsActionPerformed

    private void txtdigunakanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdigunakanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtdigunakanActionPerformed

    private void txtbarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtbarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtbarangActionPerformed

    private void txtIdbrgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdbrgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdbrgActionPerformed

    private void btnSmpnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSmpnActionPerformed
        try {
            Connection conn = koneksi.getConnection();
            int id = Integer.parseInt(txtIdbrg.getText());
            String nama = txtBrg.getText();
            int stok = Integer.parseInt(txtStokSekrg.getText());

            // Cek apakah data sudah ada
            String cekSql = "SELECT COUNT(*) FROM grow_kit WHERE id_barang = ?";
            PreparedStatement psCek = conn.prepareStatement(cekSql);
            psCek.setInt(1, id);
            ResultSet rs = psCek.executeQuery();
            rs.next();
            int count = rs.getInt(1);

            if (count > 0) {
                // Update
                String updateSql = "UPDATE grow_kit SET nama_barang = ?, stok = ? WHERE id_barang = ?";
                PreparedStatement psUpdate = conn.prepareStatement(updateSql);
                psUpdate.setString(1, nama);
                psUpdate.setInt(2, stok);
                psUpdate.setInt(3, id);
                psUpdate.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil diperbarui!");
            } else {
                // Insert
                String insertSql = "INSERT INTO grow_kit (id_barang, nama_barang, stok) VALUES (?, ?, ?)";
                PreparedStatement psInsert = conn.prepareStatement(insertSql);
                psInsert.setInt(1, id);
                psInsert.setString(2, nama);
                psInsert.setInt(3, stok);
                psInsert.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan!");
            }
            
            tampilkanDataGrowKit();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSmpnActionPerformed

    private void btnInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInputActionPerformed
        String id = cmbIdSayur.getSelectedItem().toString();
        String nama = namaSayur.getText().toString();
        String hargaStr = txtPrice.getText();
        String jumlahStr = txtJumlahBeli.getText();

        if (hargaStr.isEmpty() || jumlahStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Isi harga dan jumlah dulu!");
            return;
        }

        try {
            double harga = Double.parseDouble(hargaStr);
            double jumlah = Double.parseDouble(jumlahStr);
            double total = harga * jumlah;

            // Cek stok dari database
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logindb", "root", "");
            PreparedStatement ps = conn.prepareStatement("SELECT stok FROM inventory WHERE id_sayuran = ?");
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int stokTersedia = rs.getInt("stok");

                if (jumlah > stokTersedia) {
                    JOptionPane.showMessageDialog(null, "Stok tidak mencukupi! Stok tersedia: " + stokTersedia);
                    return;
                }
            } else {
                JOptionPane.showMessageDialog(null, "Data sayur tidak ditemukan dalam database!");
                return;
            }

            // Tambahkan ke tabel pembeli (GUI)
            DefaultTableModel model = (DefaultTableModel) tbl_pembeli.getModel();
            model.addRow(new Object[]{id, nama, harga, jumlah, total});

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Input harus berupa angka: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
        }
    }//GEN-LAST:event_btnInputActionPerformed

    private void btnTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTotalActionPerformed
        DefaultTableModel model = (DefaultTableModel) tbl_pembeli.getModel();
        int total = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            total += Double.parseDouble(model.getValueAt(i, 4).toString());
        }
        txtTotalBayar.setText(String.valueOf(total));
    }//GEN-LAST:event_btnTotalActionPerformed

    private void btnKembalianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembalianActionPerformed
        try {
            double totalBayar = Double.parseDouble(txtTotalBayar.getText());
            double uangDibayar = Double.parseDouble(txtUangDibayar.getText());

            if (uangDibayar < totalBayar) {
                JOptionPane.showMessageDialog(null, "Uang yang dibayar kurang dari total harga!", "Kesalahan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double kembalian = uangDibayar - totalBayar;
            txtKembalian.setText(String.format("%.2f", kembalian));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Masukkan angka yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnKembalianActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        DefaultTableModel model = (DefaultTableModel) tbl_pembeli.getModel();
        int selectedRow = tbl_pembeli.getSelectedRow();

        if (selectedRow >= 0) {
            int confirm = JOptionPane.showConfirmDialog(null,
                    "Apakah kamu yakin ingin menghapus item ini?",
                    "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                model.removeRow(selectedRow);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Pilih baris yang ingin dihapus terlebih dahulu.");
        }
    }//GEN-LAST:event_btnClearActionPerformed

    private void tblGrowKitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGrowKitMouseClicked
        int row = tblGrowKit.getSelectedRow(); // Ambil baris yang diklik

        if (row != -1) {
            // Ambil data dari tabel
            int id = (int) tblGrowKit.getValueAt(row, 0);
            String nama = tblGrowKit.getValueAt(row, 1).toString();
            int stok = (int) tblGrowKit.getValueAt(row, 2);

            // Set ke TextField
            txtIdbrg.setText(String.valueOf(id));
            txtBrg.setText(nama);
            txtStokSekrg.setText(String.valueOf(stok));
        }
    }//GEN-LAST:event_tblGrowKitMouseClicked

    private void comboIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboIDActionPerformed
        try {
            if (comboID.getItemCount() == 0 || comboID.getSelectedItem() == null) {
                return; // Hindari error saat belum ada item
            }

            String selectedId = comboID.getSelectedItem().toString();
            Connection conn = koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement("SELECT * FROM grow_kit WHERE id_barang = ?");
            pst.setInt(1, Integer.parseInt(selectedId));
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                txtbarang.setText(rs.getString("nama_barang"));
                txttgl.setValue(new java.util.Date()); // default ke hari ini
                txtdigunakan.setText(""); // reset isian
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mengambil data barang: " + e.getMessage());
        }
    }//GEN-LAST:event_comboIDActionPerformed

    private void btnGunakanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGunakanActionPerformed
        try {
            String id = comboID.getSelectedItem().toString();
            String nama = txtbarang.getText();
            java.util.Date tanggal = (java.util.Date) txttgl.getValue();
            int jumlah = Integer.parseInt(txtjuml.getText());
            String keterangan = txtdigunakan.getText();

            // Koneksi ke database
            Connection conn = koneksi.getConnection();

            // 1. Cek stok terlebih dahulu
            PreparedStatement cekStok = conn.prepareStatement("SELECT stok FROM grow_kit WHERE id_barang = ?");
            cekStok.setInt(1, Integer.parseInt(id));
            ResultSet rs = cekStok.executeQuery();

            if (rs.next()) {
                int stokSaatIni = rs.getInt("stok");

                if (stokSaatIni < jumlah) {
                    JOptionPane.showMessageDialog(null, "Stok tidak mencukupi. Stok tersedia: " + stokSaatIni);
                    return; // hentikan proses
                }

                // 2. Simpan ke tabel logbook
                PreparedStatement pst = conn.prepareStatement(
                    "INSERT INTO logbook(id_barang, nama_barang, tanggal, jumlah_penggunaan, keterangan) VALUES (?, ?, ?, ?, ?)");
                pst.setInt(1, Integer.parseInt(id));
                pst.setString(2, nama);
                pst.setTimestamp(3, new java.sql.Timestamp(tanggal.getTime()));
                pst.setInt(4, jumlah);
                pst.setString(5, keterangan);
                pst.executeUpdate();

                // 3. Update stok di grow_kit
                PreparedStatement updateStok = conn.prepareStatement(
                    "UPDATE grow_kit SET stok = stok - ? WHERE id_barang = ?");
                updateStok.setInt(1, jumlah);
                updateStok.setInt(2, Integer.parseInt(id));
                updateStok.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data berhasil disimpan ke logbook dan stok diperbarui!");
                tampilkanDataLogbook(); // refresh tabel log
                growKit();              // refresh tabel grow_kit
                clearInputLogbook();    // reset input

            } else {
                JOptionPane.showMessageDialog(null, "Data tidak ditemukan di grow_kit.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan: " + e.getMessage());
        }
    }//GEN-LAST:event_btnGunakanActionPerformed

    private void btnClrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClrActionPerformed
        clearInputLogbook();
    }//GEN-LAST:event_btnClrActionPerformed

    private void btnDelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelActionPerformed
        int selectedRow = tableLog.getSelectedRow();
        if (selectedRow >= 0) {
            int konfirmasi = JOptionPane.showConfirmDialog(null, "Yakin ingin menghapus data ini dan mengembalikan stok?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) {
                try {
                    // Ambil id_barang dan jumlah_penggunaan dari baris yang dipilih
                    int idBarang = Integer.parseInt(tableLog.getValueAt(selectedRow, 0).toString());
                    int jumlahPenggunaan = Integer.parseInt(tableLog.getValueAt(selectedRow, 3).toString());

                    Connection conn = koneksi.getConnection();

                    // 1. Tambahkan stok kembali ke grow_kit
                    PreparedStatement pstStok = conn.prepareStatement("UPDATE grow_kit SET stok = stok + ? WHERE id_barang = ?");
                    pstStok.setInt(1, jumlahPenggunaan);
                    pstStok.setInt(2, idBarang);
                    pstStok.executeUpdate();

                    // 2. Hapus data dari logbook
                    PreparedStatement pstHapus = conn.prepareStatement("DELETE FROM logbook WHERE id_barang = ? AND jumlah_penggunaan = ? LIMIT 1");
                    pstHapus.setInt(1, idBarang);
                    pstHapus.setInt(2, jumlahPenggunaan);
                    pstHapus.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Data berhasil dihapus dan stok dikembalikan");
                    tampilkanDataLogbook();
                    loadComboID(); // optional: refresh combo
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Gagal menghapus: " + e.getMessage());
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Pilih baris yang ingin dihapus!");
        }
    }//GEN-LAST:event_btnDelActionPerformed

    private void tableLogMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableLogMouseClicked
        int row = tableLog.getSelectedRow();

        try {
            // Ambil nilai dari tabel
            String idBarang = tableLog.getValueAt(row, 0).toString();
            String namaBarang = tableLog.getValueAt(row, 1).toString();
            Object tglObj = tableLog.getValueAt(row, 2);
            String jumlah = tableLog.getValueAt(row, 3).toString();
            String keterangan = tableLog.getValueAt(row, 4).toString();

            // Set komponen input
            comboID.setSelectedItem(idBarang);
            txtbarang.setText(namaBarang);
            txtjuml.setText(jumlah);
            txtdigunakan.setText(keterangan);

            // Tanggal -> pastikan formatnya benar
            if (tglObj != null) {
                String tglStr = tglObj.toString();
                try {
                    // Jika format lengkap (timestamp)
                    java.util.Date parsedDate = java.sql.Timestamp.valueOf(tglStr);
                    txttgl.setValue(parsedDate);
                } catch (IllegalArgumentException ex) {
                    // Jika hanya format yyyy-mm-dd
                    try {
                        java.util.Date parsedDate = java.sql.Date.valueOf(tglStr);
                        txttgl.setValue(parsedDate);
                    } catch (IllegalArgumentException ex2) {
                        JOptionPane.showMessageDialog(null, "Format tanggal tidak dikenali: " + tglStr);
                    }
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mengisi input dari tabel: " + e.getMessage());
        }
    }//GEN-LAST:event_tableLogMouseClicked

    private void uploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uploadActionPerformed
        // TODO add your handling code here:
       
    }//GEN-LAST:event_uploadActionPerformed

    private void btnDetekActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetekActionPerformed
        // TODO add your handling code here
        btnDetek.setFocusPainted(false);       // Hilangkan border fokus
        btnDetek.setBorderPainted(false);      // Hilangkan border 3D
        btnDetek.setContentAreaFilled(false);  // Hilangkan efek bubble latar belakang
        btnDetek.setOpaque(true);              // Aktifkan warna background kustom
        btnDetek.setBackground(new Color(0, 51, 51)); // Ganti dengan warna tema Anda
        btnDetek.setForeground(Color.WHITE);   // Warna teks putih


        jpisi.removeAll();
        jpisi.repaint();
        jpisi.revalidate();
        
        //menambahkan ke panel
        
        jpisi.add(jpdetek);
        jpisi.repaint();
        jpisi.revalidate();
    }//GEN-LAST:event_btnDetekActionPerformed
    
    public void showJpdt() {
        cardLayout.show(mainPanel, "jpdata");
    }
    
    private void loadHasilPanenToTable() throws IOException {
        DefaultTableModel model = new DefaultTableModel(new String[] {
            "Nama Sayur", "Tanggal Panen", "Berat (Kg)", "Catatan", "Kualitas"
        }, 0) {
    @Override
    public boolean isCellEditable(int row, int column) {
        return false; // semua sel tidak bisa diedit
    }
};

        try {
            Connection conn = (Connection) DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/logindb", "root", ""  // sesuaikan kredensial
            );
            Statement stmt = (Statement) conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM hasil_panen");

            while (rs.next()) {
                Object[] row = new Object[]{
                    rs.getString("nama_sayur"),
                    rs.getDate("tanggal_panen"),
                    rs.getFloat("berat_kg"),
                    rs.getString("catatan"),
                    rs.getString("kualitas")
                };
                model.addRow(row);
            }

            jTable1.setModel(model); // jTable1 adalah tabel di panel jppanen
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gagal memuat data hasil panen.");
        }
    }
    
    private void tampilkanProfil(String usernameLogin) {
        try {
            Connection conn = (Connection) koneksi.configDB();
            String sql = "SELECT Email, Username FROM login WHERE Username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usernameLogin);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                jTextField2.setText(rs.getString("Email"));
                jTextField3.setText(rs.getString("Username"));
            } else {
                JOptionPane.showMessageDialog(this, "User tidak ditemukan.");
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gagal memuat data profil.");
        }
    }
    
    private String usernameLogin;

    public void setUsernameLogin(String username) {
        this.usernameLogin = username;
    }
   
            
    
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBtl;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnClr;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnData;
    private javax.swing.JButton btnDel;
    private javax.swing.JButton btnDetek;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnGunakan;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnHasil;
    private javax.swing.JButton btnHps;
    private javax.swing.JButton btnInput;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnKembalian;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnPenjualan;
    private javax.swing.JButton btnProfil;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnSmpn;
    private javax.swing.JButton btnTotal;
    private javax.swing.JButton btnbayam;
    private javax.swing.JButton btncabai;
    private javax.swing.JButton btngrow;
    private javax.swing.JButton btnkangkung;
    private javax.swing.JButton btnlog;
    private javax.swing.JButton btnsave;
    private javax.swing.JButton btnsawi;
    private javax.swing.JButton btnselada;
    private javax.swing.JButton btntomat;
    private javax.swing.JComboBox<String> cmbIdSayur;
    private javax.swing.JComboBox<String> comboID;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JComboBox<String> jComboBox2;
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
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JPanel jpProfilPengguna;
    private javax.swing.JPanel jpdash;
    private javax.swing.JPanel jpdata;
    private javax.swing.JPanel jpdetek;
    private javax.swing.JPanel jpdt;
    private javax.swing.JPanel jpgrow;
    private javax.swing.JPanel jpisi;
    private javax.swing.JPanel jplaporan;
    private javax.swing.JPanel jplog;
    private javax.swing.JPanel jpnav;
    private javax.swing.JPanel jppanen;
    private javax.swing.JPanel jppenjualan;
    private javax.swing.JPanel jppj;
    private javax.swing.JPanel jpprofil;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JTextField namaSayur;
    private javax.swing.JPanel panelGrafik;
    private javax.swing.JTable tableLog;
    private javax.swing.JTable tblGrowKit;
    private javax.swing.JTable tbl_inv;
    private javax.swing.JTable tbl_pembeli;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtBrg;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtIdbrg;
    private javax.swing.JTextField txtJumlahBeli;
    private javax.swing.JTextField txtKembalian;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtStok;
    private javax.swing.JTextField txtStokSekrg;
    private javax.swing.JTextField txtTotalBayar;
    private javax.swing.JTextField txtUangDibayar;
    private javax.swing.JTextField txtbarang;
    private javax.swing.JTextField txtdigunakan;
    private javax.swing.JTextField txtjuml;
    private javax.swing.JSpinner txttgl;
    private javax.swing.JButton upload;
    // End of variables declaration//GEN-END:variables
    public void tampilkanDataGrowKit() {
        try {
            Connection conn = koneksi.getConnection();
            Statement stmt = conn.createStatement();
            String sql = "SELECT * FROM grow_kit";
            ResultSet rs = stmt.executeQuery(sql);

            // Ambil model dari tabel dan kosongkan datanya
            DefaultTableModel model = (DefaultTableModel) tblGrowKit.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                int id = rs.getInt("id_barang");
                String nama = rs.getString("nama_barang");
                int stok = rs.getInt("stok");

                model.addRow(new Object[]{id, nama, stok});
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan data: " + e.getMessage());
        }
    }
    
    private void tampilkanData() {
         DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID Sayur", "Nama Sayur", "Stok", "Harga Jual"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Membuat semua sel tidak bisa diketik
        }
    };

    try {
        Connection conn = koneksi.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM inventory");

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_sayuran"),
                rs.getString("nama"),
                rs.getInt("stok"),
                rs.getDouble("harga_jual")
            });
        }

        tbl_inv.setModel(model);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Gagal tampilkan data: " + e.getMessage());
    }
    }
    
    private void tabelPenjualan() {
        DefaultTableModel penjualan = new DefaultTableModel(
        new String[]{"ID Sayur", "Nama Sayur", "Harga", "Jumlah Beli", "Jumlah Harga"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Biar tidak bisa diketik
        }
    };

    try {
        tbl_pembeli.setModel(penjualan);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Gagal tampilkan data: " + e.getMessage());
    }
    }
    
    private void growKit() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Barang");
        model.addColumn("Barang");
        model.addColumn("Stok");

        try {
            Connection conn = koneksi.getConnection(); // Pastikan method koneksi sudah benar
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM grow_kit");

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getInt("stok")
                });
            }

            tblGrowKit.setModel(model); // Tampilkan ke tabel
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal tampilkan data: " + e.getMessage());
        }
    }
    
    private void loadComboID() {
        try {
            Connection conn = koneksi.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id_barang FROM grow_kit");

            comboID.removeAllItems(); // Bersihkan dulu isinya
            while (rs.next()) {
                comboID.addItem(String.valueOf(rs.getInt("id_barang")));
            }
            
            if (comboID.getItemCount() > 0) {
                    comboID.setSelectedIndex(0);
                }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal load ComboBox ID: " + e.getMessage());
        }
    }
    
    private void loadLogbookData() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Barang");
        model.addColumn("Barang");
        model.addColumn("Tanggal");
        model.addColumn("Jumlah");
        model.addColumn("Keterangan");

        try {
            Connection conn = koneksi.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM logbook");

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getTimestamp("tanggal").toString(),
                    rs.getInt("jumlah_penggunaan"),
                    rs.getString("keterangan")
                });
            }

            tableLog.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal load data logbook: " + e.getMessage());
        }
    }
    
    private void clearInputLogbook() {
        txtbarang.setText("");
        txtjuml.setText("");
        txtdigunakan.setText("");
        txttgl.setValue(new java.util.Date());
        comboID.setSelectedIndex(0);
    }
    
    private void tampilkanDataLogbook() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Barang");
        model.addColumn("Nama Barang");
        model.addColumn("Tanggal");
        model.addColumn("Jumlah Digunakan");
        model.addColumn("Keterangan");

        try {
            Connection conn = koneksi.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM logbook");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getTimestamp("tanggal").toString(),
                    rs.getInt("jumlah_penggunaan"),
                    rs.getString("keterangan")
                });
            }

            tableLog.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan data logbook: " + e.getMessage());
        }
    }
    
    private void tampilkanGrafikPanen() {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT tanggal_panen, nama_sayur, SUM(berat_kg) AS total_berat " +
                         "FROM hasil_panen " +
                         "GROUP BY tanggal_panen, nama_sayur " +
                         "ORDER BY tanggal_panen ASC";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // Dataset untuk grafik
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();

            while (rs.next()) {
                double berat = rs.getDouble("total_berat");
                String tanggal = rs.getString("tanggal_panen");
                String sayur = rs.getString("nama_sayur");

                // Setiap sayur sebagai series berbeda
                dataset.addValue(berat, sayur, tanggal);
            }

            // Buat grafik
            JFreeChart chart = ChartFactory.createBarChart(
                "Grafik Hasil Panen",         // Judul chart
                "Tanggal",                    // Label X
                "Berat (kg)",                 // Label Y
                dataset,                      // Data
                PlotOrientation.VERTICAL,
                true, true, false             // Legend, tooltips, URLs
            );

            // Tampilkan chart di panelGrafik
            ChartPanel chartPanel = new ChartPanel(chart);
            chartPanel.setPreferredSize(panelGrafik.getSize());
            panelGrafik.removeAll();
            panelGrafik.setLayout(new java.awt.BorderLayout());
            panelGrafik.add(chartPanel, java.awt.BorderLayout.CENTER);
            panelGrafik.validate();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan grafik: " + e.getMessage());
        }
    }
}