package view;

import java.time.format.DateTimeFormatter;
import java.util.Locale;
import model.UserSession;

/**
 * Sub-jendela modal yang menampilkan informasi sesi pengguna aktif 
 */
public class DialogProfil extends javax.swing.JDialog {

    public DialogProfil(java.awt.Frame parent, boolean modal, UserSession user) {
        super(parent, modal);
        initComponents();
        aturTampilan();
        isiData(user);
        setSize(460, 380);
        setResizable(false);
    }

    private void aturTampilan() {
        lblInisial.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 30));
        lblNama.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        lblRole.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        java.awt.Font fKey = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13);
        java.awt.Font fVal = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14);
        for (javax.swing.JLabel l : new javax.swing.JLabel[]{lblKeyUsername, lblKeyHakAkses, lblKeyIzin, lblKeyLogin}) l.setFont(fKey);
        for (javax.swing.JLabel l : new javax.swing.JLabel[]{lblValUsername, lblValHakAkses, lblValIzin, lblValLogin}) l.setFont(fVal);

        btnTutup.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnTutup.setOpaque(true);
        btnTutup.setFocusPainted(false);
        btnTutup.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btnTutup.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        btnTutup.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
    }

    private void isiData(UserSession user) {
        String role = user.getRole();
        boolean penuh = role.equals("Admin");
        String nama = user.getNamaLengkap();

        lblInisial.setText(nama.isEmpty() ? "?" : nama.substring(0, 1).toUpperCase());
        lblNama.setText(nama);
        lblRole.setText(role);
        lblRole.setBackground(role.equals("Admin") ? new java.awt.Color(39, 174, 96)
            : role.equals("Dosen") ? new java.awt.Color(41, 128, 185) : new java.awt.Color(142, 68, 173));
        lblRole.setBorder(javax.swing.BorderFactory.createEmptyBorder(3, 10, 3, 10));

        lblValUsername.setText(user.getUsername());
        lblValHakAkses.setText(role);
        lblValIzin.setText(penuh ? "Create & Read (tambah dan lihat data)" : "Read saja (hanya lihat data)");
        lblValLogin.setText(user.getWaktuLogin().format(
            DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy HH:mm:ss", new Locale("id", "ID"))));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlHeader = new javax.swing.JPanel();
        pnlInfo = new javax.swing.JPanel();
        lblInisial = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        lblRole = new javax.swing.JLabel();
        lblKeyUsername = new javax.swing.JLabel();
        lblValUsername = new javax.swing.JLabel();
        lblKeyHakAkses = new javax.swing.JLabel();
        lblValHakAkses = new javax.swing.JLabel();
        lblKeyIzin = new javax.swing.JLabel();
        lblValIzin = new javax.swing.JLabel();
        lblKeyLogin = new javax.swing.JLabel();
        lblValLogin = new javax.swing.JLabel();
        btnTutup = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Profil Pengguna Aktif");
        getContentPane().setLayout(new java.awt.GridBagLayout());

        pnlHeader.setBackground(new java.awt.Color(60, 30, 110));
        pnlHeader.setLayout(new java.awt.GridBagLayout());

        lblInisial.setText("A");
        lblInisial.setForeground(new java.awt.Color(60, 30, 110));
        lblInisial.setBackground(new java.awt.Color(226, 218, 245));
        lblInisial.setOpaque(true);
        lblInisial.setHorizontalAlignment(0);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.insets = new java.awt.Insets(24, 32, 24, 16);
        gridBagConstraints.ipadx = 24;
        gridBagConstraints.ipady = 18;
        pnlHeader.add(lblInisial, gridBagConstraints);

        lblNama.setText("Nama Lengkap");
        lblNama.setForeground(new java.awt.Color(255, 255, 255));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(28, 0, 0, 32);
        pnlHeader.add(lblNama, gridBagConstraints);

        lblRole.setText("Hak Akses");
        lblRole.setForeground(new java.awt.Color(255, 255, 255));
        lblRole.setOpaque(true);
        lblRole.setHorizontalAlignment(0);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 0, 24, 32);
        gridBagConstraints.ipadx = 14;
        gridBagConstraints.ipady = 4;
        pnlHeader.add(lblRole, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        getContentPane().add(pnlHeader, gridBagConstraints);

        pnlInfo.setBackground(new java.awt.Color(245, 243, 250));
        pnlInfo.setLayout(new java.awt.GridBagLayout());

        lblKeyUsername.setText("Username");
        lblKeyUsername.setForeground(new java.awt.Color(110, 100, 140));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(10, 32, 0, 16);
        pnlInfo.add(lblKeyUsername, gridBagConstraints);

        lblValUsername.setText("-");
        lblValUsername.setForeground(new java.awt.Color(40, 30, 70));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 32);
        pnlInfo.add(lblValUsername, gridBagConstraints);

        lblKeyHakAkses.setText("Hak akses");
        lblKeyHakAkses.setForeground(new java.awt.Color(110, 100, 140));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(10, 32, 0, 16);
        pnlInfo.add(lblKeyHakAkses, gridBagConstraints);

        lblValHakAkses.setText("-");
        lblValHakAkses.setForeground(new java.awt.Color(40, 30, 70));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 32);
        pnlInfo.add(lblValHakAkses, gridBagConstraints);

        lblKeyIzin.setText("Izin data mahasiswa");
        lblKeyIzin.setForeground(new java.awt.Color(110, 100, 140));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(10, 32, 0, 16);
        pnlInfo.add(lblKeyIzin, gridBagConstraints);

        lblValIzin.setText("-");
        lblValIzin.setForeground(new java.awt.Color(40, 30, 70));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 32);
        pnlInfo.add(lblValIzin, gridBagConstraints);

        lblKeyLogin.setText("Login sejak");
        lblKeyLogin.setForeground(new java.awt.Color(110, 100, 140));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(10, 32, 0, 16);
        pnlInfo.add(lblKeyLogin, gridBagConstraints);

        lblValLogin.setText("-");
        lblValLogin.setForeground(new java.awt.Color(40, 30, 70));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 32);
        pnlInfo.add(lblValLogin, gridBagConstraints);

        btnTutup.setText("Tutup");
        btnTutup.setBackground(new java.awt.Color(60, 30, 110));
        btnTutup.setForeground(new java.awt.Color(255, 255, 255));
        btnTutup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTutupActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(24, 0, 22, 32);
        gridBagConstraints.ipadx = 30;
        gridBagConstraints.ipady = 6;
        pnlInfo.add(btnTutup, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        getContentPane().add(pnlInfo, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnTutupActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnTutup;
    private javax.swing.JLabel lblInisial;
    private javax.swing.JLabel lblKeyHakAkses;
    private javax.swing.JLabel lblKeyIzin;
    private javax.swing.JLabel lblKeyLogin;
    private javax.swing.JLabel lblKeyUsername;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblValHakAkses;
    private javax.swing.JLabel lblValIzin;
    private javax.swing.JLabel lblValLogin;
    private javax.swing.JLabel lblValUsername;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlInfo;
    // End of variables declaration//GEN-END:variables
}
