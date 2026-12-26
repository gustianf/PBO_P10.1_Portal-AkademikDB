package view;

import config.KoneksiDB;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *Data Mahasiswa MySQL (Create & Read)
 */
public class DialogMahasiswaDB extends javax.swing.JDialog {

    private DefaultTableModel tableModel;

    public DialogMahasiswaDB(java.awt.Frame parent, boolean modal, boolean isAdmin) {
        super(parent, modal);
        initComponents();
        String[] kolom = {"NIM", "Nama Mahasiswa", "Program Studi", "Angkatan", "Email"};
        tableModel = new DefaultTableModel(kolom, 0);
        tblMahasiswa.setModel(tableModel);
        int[] lebar = {100, 150, 130, 70, 260}; // lebar kolom (NIM, Nama, Prodi, Angkatan, Email)
        for (int i = 0; i < lebar.length; i++) tblMahasiswa.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);

        // Hanya Admin yang dapat menambah data; Dosen & Mahasiswa: read-only
        btnSimpan.setEnabled(isAdmin);
        btnReset.setEnabled(isAdmin);
        txtNim.setEnabled(isAdmin);
        txtNama.setEnabled(isAdmin);
        cmbProdi.setEnabled(isAdmin);
        txtAngkatan.setEnabled(isAdmin);
        txtEmail.setEnabled(isAdmin);
        if (!isAdmin) setTitle("Data Mahasiswa MySQL (Hanya Baca)");

        setSize(720, 480);
        tampilData();
    }

    private void tampilData() {
        tableModel.setRowCount(0);
        String sql = "SELECT nim, nama, prodi, angkatan, email FROM tb_mahasiswa ORDER BY nim ASC";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Object[] baris = {
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("prodi"),
                    rs.getInt("angkatan"),
                    rs.getString("email")
                };
                tableModel.addRow(baris);
            }
            lblStatusDB.setText("Terhubung ke db_ft_unigal (" + tableModel.getRowCount() + " baris)");
        } catch (SQLException e) {
            lblStatusDB.setText("Koneksi Gagal!");
            JOptionPane.showMessageDialog(this,
                "Gagal memuat data: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean emailValid(String email) {
        int at = email.indexOf('@');
        return at > 0 && at < email.length() - 1 && at == email.lastIndexOf('@');
    }

    private void resetForm() {
        txtNim.setText("");
        txtNama.setText("");
        cmbProdi.setSelectedIndex(0);
        txtAngkatan.setText("2026");
        txtEmail.setText("");
        txtNim.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        lblNim = new javax.swing.JLabel();
        txtNim = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblProdi = new javax.swing.JLabel();
        cmbProdi = new javax.swing.JComboBox<>();
        lblAngkatan = new javax.swing.JLabel();
        txtAngkatan = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnTutup = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMahasiswa = new javax.swing.JTable();
        lblStatusDB = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Mahasiswa MySQL");
        getContentPane().setLayout(new java.awt.GridBagLayout());

        lblNim.setText("NIM");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblNim, gridBagConstraints);

        txtNim.setColumns(12);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(txtNim, gridBagConstraints);

        lblNama.setText("Nama");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblNama, gridBagConstraints);

        txtNama.setColumns(15);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(txtNama, gridBagConstraints);

        lblProdi.setText("Prodi");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblProdi, gridBagConstraints);

        cmbProdi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sistem Informasi", "Teknik Industri", "Teknik Sipil", "Teknik Mesin" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(cmbProdi, gridBagConstraints);

        lblAngkatan.setText("Angkatan");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblAngkatan, gridBagConstraints);

        txtAngkatan.setText("2026");
        txtAngkatan.setColumns(8);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(txtAngkatan, gridBagConstraints);

        lblEmail.setText("Email");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(lblEmail, gridBagConstraints);

        txtEmail.setColumns(25);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(txtEmail, gridBagConstraints);

        btnSimpan.setText("Simpan (INSERT)");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(btnSimpan, gridBagConstraints);

        btnRefresh.setText("Refresh (SELECT)");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(btnRefresh, gridBagConstraints);

        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(btnReset, gridBagConstraints);

        btnTutup.setText("Tutup");
        btnTutup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTutupActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(btnTutup, gridBagConstraints);

        jScrollPane1.setViewportView(tblMahasiswa);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 8, 6, 8);
        getContentPane().add(jScrollPane1, gridBagConstraints);

        lblStatusDB.setText("Status DB: -");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(2, 8, 6, 8);
        getContentPane().add(lblStatusDB, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        String nim         = txtNim.getText().trim();
        String nama        = txtNama.getText().trim();
        String prodi       = String.valueOf(cmbProdi.getSelectedItem());
        String rawAngkatan = txtAngkatan.getText().trim();
        String email       = txtEmail.getText().trim();

        if (nim.isEmpty() || nama.isEmpty() || rawAngkatan.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi!",
                "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Validasi email sebelum INSERT (Tugas 10.1)
        if (!emailValid(email)) {
            JOptionPane.showMessageDialog(this,
                "Email harus mengandung karakter @ (contoh: nama@student.unigal.ac.id)!",
                "Email Tidak Valid", JOptionPane.WARNING_MESSAGE);
            txtEmail.requestFocus();
            return;
        }

        String sql = "INSERT INTO tb_mahasiswa (nim, nama, prodi, angkatan, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nim);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setInt(4, Integer.parseInt(rawAngkatan));
            ps.setString(5, email);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke MySQL!");
            tampilData();
            resetForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Angkatan harus berupa angka tahun (contoh: 2026)!",
                "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "NIM " + nim + " sudah terdaftar di database!",
                "NIM Duplikat", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // TODO add your handling code here:
        tampilData();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        // TODO add your handling code here:
        resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnTutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnTutupActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTutup;
    private javax.swing.JComboBox<String> cmbProdi;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAngkatan;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblNim;
    private javax.swing.JLabel lblProdi;
    private javax.swing.JLabel lblStatusDB;
    private javax.swing.JTable tblMahasiswa;
    private javax.swing.JTextField txtAngkatan;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNim;
    // End of variables declaration//GEN-END:variables
}
