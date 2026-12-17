package view;

import java.util.ArrayList;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Mahasiswa;

public class FormMahasiswa extends javax.swing.JFrame {
    private final ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();
    private DefaultTableModel tableModel;
    private int selectedIndex = -1;

    public FormMahasiswa() {
        initComponents();
        String[] kolom = {"No", "NIM", "Nama Mahasiswa", "Program Studi", "IPK", "Predikat"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblMahasiswa.setModel(tableModel);
        setLocationRelativeTo(null);
        tampilData();
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    private void tampilData() {
        tableModel.setRowCount(0);
        int no = 1;
        double totalIpk = 0;
        for (Mahasiswa m : daftarMahasiswa) {
            tableModel.addRow(new Object[]{no++, m.getNim(), m.getNama(), m.getProdi(),
                String.format(Locale.US, "%.2f", m.getIpk()), m.getPredikat()});
            totalIpk += m.getIpk();
        }
        int jumlah = daftarMahasiswa.size();
        double rata = (jumlah == 0) ? 0.0 : totalIpk / jumlah;
        lblJumlah.setText(jumlah + " Mahasiswa");
        lblRataIpk.setText(String.format(Locale.US, "%.2f", rata));
    }

    private void resetForm() {
        txtNim.setText("");
        txtNama.setText("");
        txtIpk.setText("");
        cmbProdi.setSelectedIndex(0);
        selectedIndex = -1;
        tblMahasiswa.clearSelection();
        txtNim.requestFocus();
    }

    // Membuat objek dari input; mengembalikan null jika input tidak valid
    private Mahasiswa bacaInput() {
        String nim = txtNim.getText().trim();
        String nama = txtNama.getText().trim();
        String teksIpk = txtIpk.getText().trim().replace(',', '.');
        if (nim.isEmpty() || nama.isEmpty() || teksIpk.isEmpty()) {
            pesan("NIM, Nama, dan IPK wajib diisi!");
            return null;
        }
        double ipk;
        try {
            ipk = Double.parseDouble(teksIpk);
        } catch (NumberFormatException e) {
            pesan("Format IPK harus angka desimal (contoh: 3.75)!");
            return null;
        }
        if (!(ipk >= 0.0 && ipk <= 4.0)) {
            pesan("IPK harus berada di rentang 0.00 - 4.00!");
            return null;
        }
        // Tugas 9.1: cegah NIM duplikat (baris yang sedang diubah dilewati)
        Mahasiswa terpilih = selectedIndex >= 0 ? daftarMahasiswa.get(selectedIndex) : null;
        for (Mahasiswa m : daftarMahasiswa) {
            if (m != terpilih && m.getNim().equalsIgnoreCase(nim)) {
                pesan("NIM " + nim + " sudah terdaftar!");
                return null;
            }
        }
        return new Mahasiswa(nim, nama, String.valueOf(cmbProdi.getSelectedItem()), ipk);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtNim = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtIpk = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cmbProdi = new javax.swing.JComboBox();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMahasiswa = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        lblJumlah = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblRataIpk = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Data Mahasiswa");
        setMinimumSize(new java.awt.Dimension(720, 520));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("NIM");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 200, 20));
        getContentPane().add(txtNim, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 240, 40));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("IPK ");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 70, 200, 20));
        getContentPane().add(txtIpk, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 90, 230, 40));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Nama Lengkap");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 200, -1));
        getContentPane().add(txtNama, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 240, 40));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setText("Program Studi");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 150, 200, 30));

        cmbProdi.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cmbProdi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Sistem Informasi", "Teknik Industri", "Teknik Sipil", "Teknik Mesin" }));
        getContentPane().add(cmbProdi, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 180, 230, 40));

        btnTambah.setBackground(new java.awt.Color(0, 153, 255));
        btnTambah.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnTambah.setText("Tambah");
        btnTambah.addActionListener(this::btnTambahActionPerformed);
        getContentPane().add(btnTambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 130, -1));

        btnUbah.setBackground(new java.awt.Color(255, 255, 0));
        btnUbah.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnUbah.setText("Ubah");
        btnUbah.addActionListener(this::btnUbahActionPerformed);
        getContentPane().add(btnUbah, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 240, 130, -1));

        btnHapus.setBackground(new java.awt.Color(255, 51, 51));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        getContentPane().add(btnHapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 240, 130, -1));

        btnReset.setBackground(new java.awt.Color(153, 153, 153));
        btnReset.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnReset.setText("Reset");
        btnReset.addActionListener(this::btnResetActionPerformed);
        getContentPane().add(btnReset, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 240, 130, -1));

        tblMahasiswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMahasiswaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblMahasiswa);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 760, 170));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setText("Total Data:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 470, 100, 20));

        lblJumlah.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblJumlah.setForeground(new java.awt.Color(0, 102, 255));
        lblJumlah.setText("0 Mahasiswa");
        getContentPane().add(lblJumlah, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 490, 200, 40));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("Rata-rata IPK:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 470, 120, 20));

        lblRataIpk.setBackground(new java.awt.Color(51, 255, 0));
        lblRataIpk.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblRataIpk.setForeground(new java.awt.Color(51, 255, 0));
        lblRataIpk.setText("0.00");
        getContentPane().add(lblRataIpk, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 500, 80, 20));

        jLabel7.setBackground(new java.awt.Color(51, 153, 255));
        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("            DATA MAHASISWA");
        jLabel7.setOpaque(true);
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 790, 50));

        jTextField1.setBackground(new java.awt.Color(153, 153, 153));
        getContentPane().add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 460, 760, 80));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        // Tambah selalu membuat data baru
        selectedIndex = -1;
        tblMahasiswa.clearSelection();
        Mahasiswa m = bacaInput();
        if (m != null) {
            daftarMahasiswa.add(m);
            tampilData();
            resetForm();
        }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (selectedIndex == -1) {
            pesan("Pilih baris mahasiswa di tabel terlebih dahulu!");
            return;
        }
        Mahasiswa m = bacaInput();
        if (m != null) {
            daftarMahasiswa.set(selectedIndex, m);
            tampilData();
            resetForm();
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (selectedIndex == -1) {
            pesan("Pilih baris yang ingin dihapus!");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Hapus data mahasiswa terpilih?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            daftarMahasiswa.remove(selectedIndex);
            tampilData();
            resetForm();
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void tblMahasiswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMahasiswaMouseClicked
        selectedIndex = tblMahasiswa.getSelectedRow();
        if (selectedIndex >= 0) {
            Mahasiswa m = daftarMahasiswa.get(selectedIndex);
            txtNim.setText(m.getNim());
            txtNama.setText(m.getNama());
            cmbProdi.setSelectedItem(m.getProdi());
            txtIpk.setText(String.valueOf(m.getIpk()));
        }
    }//GEN-LAST:event_tblMahasiswaMouseClicked

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new FormMahasiswa().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox cmbProdi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblRataIpk;
    private javax.swing.JTable tblMahasiswa;
    private javax.swing.JTextField txtIpk;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNim;
    // End of variables declaration//GEN-END:variables
}
