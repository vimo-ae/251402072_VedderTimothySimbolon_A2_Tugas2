package T2;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;
import javax.swing.border.Border;

public class Soal1VTS extends JFrame {

    public Soal1VTS() {
        setTitle("Galeri Hewan");
        setSize(750, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(0, 8));
        getContentPane().setBackground(Color.WHITE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                konfirmasiKeluar();
            }
        });

        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        JMenuItem itemKeluar = new JMenuItem("Keluar");

        itemSapaSemua.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Semua hewan senang disapa olehmu!")
        );
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        menuFile.add(itemSapaSemua);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);

        JMenu menuBantuan = new JMenu("Bantuan");
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");

        itemCaraInteraksi.addActionListener(e -> {
            String petunjuk = "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                    + "• Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                    + "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";
            JOptionPane.showMessageDialog(this, petunjuk, "Petunjuk", JOptionPane.INFORMATION_MESSAGE);
        });

        menuBantuan.add(itemCaraInteraksi);
        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        setJMenuBar(menuBar);

        JPanel panelUtama = new JPanel(new GridLayout(1, 3, 24, 12));
        panelUtama.setBackground(Color.WHITE);
        panelUtama.setBorder(BorderFactory.createEmptyBorder(26, 28, 18, 28));

        panelUtama.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Guk guk! Ayo cari Gun Devil!"));
        panelUtama.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Meow.. Berikan aku darah~"));
        panelUtama.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Ciittt! Aku lagi butuh duit!"));

        add(panelUtama, BorderLayout.CENTER);

        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setBackground(Color.WHITE);
        panelBawah.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));

        JButton btnSapaMereka = new JButton("Sapa Mereka!");
        btnSapaMereka.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnSapaMereka.setPreferredSize(new Dimension(0, 40));
        btnSapaMereka.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSapaMereka.setFocusPainted(false);

        btnSapaMereka.addActionListener(e -> {
            String pesanSapaan = "Halo teman-teman kecil!\n"
                    + "Anjing: Guk Guk!\n"
                    + "Kucing: Meow Meow!\n"
                    + "Hamster: Ciittt Cittt!";
            JOptionPane.showMessageDialog(this, pesanSapaan, "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE);
        });

        panelBawah.add(btnSapaMereka, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);
        btnSapaMereka.setBackground(new Color(29, 78, 216));
        btnSapaMereka.setForeground(Color.WHITE);
        btnSapaMereka.setOpaque(true);
        btnSapaMereka.setBorderPainted(false);
    }

    private JPanel buatKartuHewan(String namaHewan, String namaFile, String suaraAsli, String sapaan) {
        JPanel kartu = new JPanel();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setBackground(Color.WHITE);

        JLabel lblGambar = new JLabel();
        lblGambar.setPreferredSize(new Dimension(190, 190));
        lblGambar.setMinimumSize(new Dimension(190, 190));
        lblGambar.setMaximumSize(new Dimension(190, 190));
        lblGambar.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblGambar.setHorizontalAlignment(SwingConstants.CENTER);
        lblGambar.setVerticalAlignment(SwingConstants.CENTER);
        lblGambar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Border borderNormal = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
                BorderFactory.createEmptyBorder(2, 2, 2, 2)
        );
        Border borderHover = BorderFactory.createLineBorder(new Color(29, 78, 216), 3);
        lblGambar.setBorder(borderNormal);

        File fileGambar = new File(namaFile);
        if (fileGambar.exists() && !fileGambar.isDirectory()) {
            ImageIcon ikonAsli = new ImageIcon(namaFile);
            Image gambarSkala = ikonAsli.getImage().getScaledInstance(190, 190, Image.SCALE_SMOOTH);
            lblGambar.setIcon(new ImageIcon(gambarSkala));
        } else {
            lblGambar.setText("[" + namaFile + " tidak ditemukan]");
            lblGambar.setFont(new Font("SansSerif", Font.PLAIN, 11));
            lblGambar.setForeground(new Color(55, 65, 81));
            lblGambar.setOpaque(true);
            lblGambar.setBackground(Color.LIGHT_GRAY);
        }

        Color warnaTeksNormal = new Color(31, 41, 55);
        Color warnaTeksHover = new Color(29, 78, 216);

        JLabel lblNama = new JLabel(namaHewan);
        lblNama.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNama.setForeground(new Color(107, 114, 128));
        lblNama.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSuara = new JLabel(suaraAsli);
        lblSuara.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblSuara.setForeground(warnaTeksNormal);
        lblSuara.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                lblGambar.setBorder(borderHover);
                lblSuara.setForeground(warnaTeksHover);
                lblNama.setForeground(warnaTeksHover);
                lblSuara.setText(suaraAsli + "!");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lblGambar.setBorder(borderNormal);
                lblSuara.setForeground(warnaTeksNormal);
                lblNama.setForeground(new Color(107, 114, 128));
                lblSuara.setText(suaraAsli);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(
                        null,
                        namaHewan + " berkata: \"" + sapaan + "\"",
                        "Sapa " + namaHewan,
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        kartu.add(Box.createVerticalGlue());
        kartu.add(lblGambar);
        kartu.add(Box.createRigidArea(new Dimension(0, 10)));
        kartu.add(lblNama);
        kartu.add(Box.createRigidArea(new Dimension(0, 2)));
        kartu.add(lblSuara);
        kartu.add(Box.createVerticalGlue());

        return kartu;
    }

    private void konfirmasiKeluar() {
        String[] pilihanTombol = {"Ya", "Tidak"};

        int pilihan = JOptionPane.showOptionDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                pilihanTombol,
                pilihanTombol[1]
        );

        if (pilihan == 0) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new Soal1VTS().setVisible(true);
        });
    }
}