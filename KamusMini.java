import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.GridLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/**
 * KAMUS MINI - DEN-O EDITION
 * Tugas Struktur Data (Pertemuan 12 - HashMap)
 *
 * Fitur:
 *  - Menyimpan 100+ kosakata Inggris -> Indonesia di java.util.HashMap
 *  - Pencarian lewat GUI (tombol atau tekan Enter)
 *  - Exception: "Kata tidak ada di kamus" jika get(k) bernilai null
 *  - Tema warna 4 form Kamen Rider Den-O (Sword, Rod, Axe, Gun)
 *  - Ornamen: kereta Den-Liner yang berjalan di header
 */
public class KamusMini extends JFrame {

    // ====================== TEMA WARNA DEN-O ======================
    enum Form {
        SWORD("SWORD", "Sword Form - Momotaros", new Color(0xE5, 0x30, 0x35)),
        ROD("ROD", "Rod Form - Urataros", new Color(0x1E, 0x88, 0xE5)),
        AXE("AXE", "Axe Form - Kintaros", new Color(0xFF, 0xC1, 0x07)),
        GUN("GUN", "Gun Form - Ryutaros", new Color(0x8E, 0x44, 0xD6));

        final String label;
        final String deskripsi;
        final Color color;

        Form(String label, String deskripsi, Color color) {
            this.label = label;
            this.deskripsi = deskripsi;
            this.color = color;
        }
    }

    private static final Color BG = new Color(0x12, 0x10, 0x1E);
    private static final Color PANEL = new Color(0x26, 0x22, 0x3C);
    private static final Color SILVER = new Color(0xC9, 0xD1, 0xDB);
    private static final Color PEACH = new Color(0xFF, 0x8A, 0x9B);

    // ====================== EXCEPTION KUSTOM ======================
    static class WordNotFoundException extends Exception {
        WordNotFoundException(String kata) {
            super("Kata tidak ada di kamus: " + kata);
        }
    }

    // ====================== DATA KAMUS ======================
    private static final String[][] DATA = {
        // alam
        {"water", "air"}, {"fire", "api"}, {"earth", "tanah"}, {"wind", "angin"},
        {"sun", "matahari"}, {"moon", "bulan"}, {"star", "bintang"}, {"sky", "langit"},
        {"sea", "laut"}, {"river", "sungai"}, {"mountain", "gunung"}, {"tree", "pohon"},
        {"flower", "bunga"},
        // rumah & orang
        {"house", "rumah"}, {"school", "sekolah"}, {"teacher", "guru"}, {"student", "siswa"},
        {"friend", "teman"}, {"family", "keluarga"}, {"mother", "ibu"}, {"father", "ayah"},
        {"brother", "saudara laki-laki"}, {"sister", "saudara perempuan"}, {"child", "anak"},
        {"man", "pria"}, {"woman", "wanita"},
        // hewan
        {"dog", "anjing"}, {"cat", "kucing"}, {"bird", "burung"}, {"fish", "ikan"},
        {"horse", "kuda"}, {"cow", "sapi"}, {"chicken", "ayam"},
        // makanan
        {"apple", "apel"}, {"rice", "nasi"}, {"bread", "roti"}, {"milk", "susu"},
        {"egg", "telur"}, {"meat", "daging"}, {"fruit", "buah"}, {"vegetable", "sayur"},
        {"coffee", "kopi"}, {"tea", "teh"}, {"sugar", "gula"}, {"salt", "garam"},
        {"food", "makanan"}, {"peach", "persik"},
        // transportasi & tempat
        {"car", "mobil"}, {"bicycle", "sepeda"}, {"train", "kereta"}, {"airplane", "pesawat"},
        {"ship", "kapal"}, {"road", "jalan"}, {"city", "kota"}, {"village", "desa"},
        {"country", "negara"}, {"station", "stasiun"}, {"ticket", "tiket"},
        // waktu
        {"time", "waktu"}, {"day", "hari"}, {"night", "malam"}, {"morning", "pagi"},
        {"afternoon", "sore"}, {"week", "minggu"}, {"month", "bulan"}, {"year", "tahun"},
        {"today", "hari ini"}, {"tomorrow", "besok"}, {"yesterday", "kemarin"},
        {"future", "masa depan"}, {"past", "masa lalu"},
        // sifat
        {"big", "besar"}, {"small", "kecil"}, {"long", "panjang"}, {"short", "pendek"},
        {"tall", "tinggi"}, {"fast", "cepat"}, {"slow", "lambat"}, {"hot", "panas"},
        {"cold", "dingin"}, {"new", "baru"}, {"old", "lama"}, {"good", "baik"},
        {"bad", "buruk"}, {"beautiful", "cantik"}, {"happy", "bahagia"}, {"sad", "sedih"},
        {"angry", "marah"}, {"strong", "kuat"}, {"weak", "lemah"}, {"easy", "mudah"},
        {"difficult", "sulit"},
        // warna
        {"red", "merah"}, {"blue", "biru"}, {"yellow", "kuning"}, {"green", "hijau"},
        {"black", "hitam"}, {"white", "putih"}, {"purple", "ungu"},
        // kata kerja
        {"eat", "makan"}, {"drink", "minum"}, {"sleep", "tidur"}, {"walk", "berjalan"},
        {"run", "berlari"}, {"read", "membaca"}, {"write", "menulis"}, {"speak", "berbicara"},
        {"listen", "mendengarkan"}, {"see", "melihat"}, {"come", "datang"}, {"go", "pergi"},
        {"buy", "membeli"}, {"sell", "menjual"}, {"learn", "belajar"}, {"teach", "mengajar"},
        {"think", "berpikir"}, {"love", "cinta"}, {"help", "membantu"},
        // teknologi
        {"computer", "komputer"}, {"keyboard", "papan ketik"}, {"mouse", "tetikus"},
        {"screen", "layar"}, {"program", "program"}, {"data", "data"},
        {"network", "jaringan"}, {"password", "kata sandi"}, {"file", "berkas"},
        {"memory", "ingatan"},
        // sapaan
        {"hello", "halo"}, {"thank you", "terima kasih"}, {"sorry", "maaf"},
        {"please", "silakan"}, {"yes", "ya"}, {"no", "tidak"},
        // tema Den-O
        {"hero", "pahlawan"}, {"monster", "monster"}, {"sword", "pedang"},
        {"power", "kekuatan"}, {"battle", "pertempuran"}, {"victory", "kemenangan"},
        {"journey", "perjalanan"}
    };

    private final HashMap<String, String> kamus = new HashMap<>();

    // ====================== KOMPONEN & STATE ======================
    private Form current = Form.SWORD;
    private Color accent = Form.SWORD.color;

    private JTextField tfKata;
    private JTextField tfArti;
    private JLabel statusLabel;
    private JList<String> listKata;

    public KamusMini() {
        super("Kamus Mini - Den-O Edition");
        isiKamus();
        buatUI();
        applyForm(Form.SWORD);
    }

    private void isiKamus() {
        for (String[] pasangan : DATA) {
            kamus.put(pasangan[0], pasangan[1]); // HashMap.put(key, value)
        }
    }

    // ====================== LOGIKA PENCARIAN ======================
    private String cariArti(String kata) throws WordNotFoundException {
        String key = kata.trim().toLowerCase();
        String arti = kamus.get(key); // HashMap.get(key) -> null jika tidak ada
        if (arti == null) {
            throw new WordNotFoundException(kata);
        }
        return arti;
    }

    private void terjemahkan() {
        String kata = tfKata.getText().trim();
        if (kata.isEmpty()) {
            tfArti.setText("");
            JOptionPane.showMessageDialog(this, "Silakan masukkan kata terlebih dahulu.",
                    "Input Kosong", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try {
            String arti = cariArti(kata);
            tfArti.setText(arti);
            setStatus("Ore, sanjo! Kata ditemukan.");
        } catch (WordNotFoundException ex) {
            tfArti.setText("");
            setStatus("Kata tidak ada di kamus.");
            JOptionPane.showMessageDialog(this, "Kata tidak ada di kamus",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void resetForm() {
        tfKata.setText("");
        tfArti.setText("");
        listKata.clearSelection();
        setStatus(current.deskripsi);
        tfKata.requestFocusInWindow();
    }

    private void setStatus(String msg) {
        statusLabel.setText(msg);
    }

    private void applyForm(Form f) {
        current = f;
        accent = f.color;
        tfKata.setCaretColor(accent);
        listKata.setSelectionBackground(accent);
        listKata.setSelectionForeground(textOn(accent));
        statusLabel.setForeground(accent);
        setStatus("Henshin! " + f.deskripsi);
        getContentPane().repaint();
    }

    private static Color textOn(Color c) {
        double l = 0.299 * c.getRed() + 0.587 * c.getGreen() + 0.114 * c.getBlue();
        return l > 150 ? new Color(0x14, 0x12, 0x1E) : Color.WHITE;
    }

    // ====================== MEMBANGUN UI ======================
    private void buatUI() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        add(new HeaderPanel(), BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(14, 22, 8, 22));

        // pilih form
        content.add(buatLabel("PILIH FORM DEN-O"));
        JPanel formRow = new JPanel(new GridLayout(1, 4, 8, 0));
        formRow.setOpaque(false);
        formRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        formRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        for (Form f : Form.values()) {
            RoundButton b = new RoundButton(f.label, f.color, f);
            b.setToolTipText(f.deskripsi);
            b.addActionListener(e -> applyForm(f));
            formRow.add(b);
        }
        content.add(formRow);
        content.add(Box.createVerticalStrut(12));

        // input kata
        content.add(buatLabel("KATA (INGGRIS)"));
        tfKata = buatField(true);
        tfKata.addActionListener(e -> terjemahkan());
        content.add(tfKata);
        content.add(Box.createVerticalStrut(10));

        // hasil terjemahan
        content.add(buatLabel("TERJEMAHAN (INDONESIA)"));
        tfArti = buatField(false);
        content.add(tfArti);
        content.add(Box.createVerticalStrut(12));

        // tombol aksi
        JPanel aksi = new JPanel(new GridLayout(1, 2, 8, 0));
        aksi.setOpaque(false);
        aksi.setAlignmentX(Component.LEFT_ALIGNMENT);
        aksi.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        RoundButton btnTerjemah = new RoundButton("TERJEMAHKAN", null, null);
        btnTerjemah.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnTerjemah.addActionListener(e -> terjemahkan());
        RoundButton btnReset = new RoundButton("RESET", new Color(0x4A, 0x46, 0x62), null);
        btnReset.addActionListener(e -> resetForm());
        aksi.add(btnTerjemah);
        aksi.add(btnReset);
        content.add(aksi);
        content.add(Box.createVerticalStrut(10));

        // status
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 13));
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(statusLabel);
        content.add(Box.createVerticalStrut(10));

        // daftar kosakata
        List<String> kunci = new ArrayList<>(kamus.keySet());
        Collections.sort(kunci);
        DefaultListModel<String> model = new DefaultListModel<>();
        for (String k : kunci) {
            model.addElement(k);
        }
        content.add(buatLabel("DAFTAR KOSAKATA (" + kamus.size() + " KATA) - KLIK UNTUK MENERJEMAHKAN"));
        listKata = new JList<>(model);
        listKata.setBackground(PANEL);
        listKata.setForeground(Color.WHITE);
        listKata.setFont(new Font("SansSerif", Font.PLAIN, 14));
        listKata.setFixedCellHeight(24);
        listKata.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listKata.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && listKata.getSelectedValue() != null) {
                tfKata.setText(listKata.getSelectedValue());
                terjemahkan();
            }
        });
        JScrollPane sp = new JScrollPane(listKata);
        sp.setBorder(new AccentBorder());
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setPreferredSize(new Dimension(100, 150));
        content.add(sp);

        add(content, BorderLayout.CENTER);
        add(new FooterPanel(), BorderLayout.SOUTH);

        setSize(520, 800);
        setMinimumSize(new Dimension(480, 760));
        setLocationRelativeTo(null);
    }

    private JLabel buatLabel(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(new Font("SansSerif", Font.BOLD, 12));
        l.setForeground(SILVER);
        l.setBorder(new EmptyBorder(0, 0, 5, 0));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private JTextField buatField(boolean editable) {
        JTextField tf = new JTextField();
        tf.setEditable(editable);
        tf.setBackground(PANEL);
        tf.setForeground(Color.WHITE);
        tf.setCaretColor(accent);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 17));
        tf.setBorder(new AccentBorder());
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        tf.setPreferredSize(new Dimension(100, 40));
        return tf;
    }

    // ====================== KOMPONEN KUSTOM ======================
    private class AccentBorder extends AbstractBorder {
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(accent);
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(x + 1, y + 1, w - 3, h - 3, 8, 8);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(6, 10, 6, 10);
        }
    }

    private class RoundButton extends JButton {
        private final Color fixed;
        private final Form form;

        RoundButton(String text, Color fixed, Form form) {
            super(text);
            this.fixed = fixed;
            this.form = form;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            Color base = fixed != null ? fixed : accent;
            Color c = getModel().isPressed() ? base.darker()
                    : getModel().isRollover() ? base.brighter() : base;
            g.setPaint(new GradientPaint(0, 0, c, 0, getHeight(), c.darker()));
            g.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            if (form != null && form == current) {
                g.setColor(Color.WHITE);
                g.setStroke(new BasicStroke(3f));
                g.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 16, 16);
            }
            g.setFont(getFont());
            FontMetrics fm = g.getFontMetrics();
            int tx = (getWidth() - fm.stringWidth(getText())) / 2;
            int ty = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g.setColor(textOn(base));
            g.drawString(getText(), tx, ty);
            g.dispose();
        }
    }

    /** Header: judul, buah persik (visor Den-O), dan kereta Den-Liner yang berjalan. */
    private class HeaderPanel extends JPanel {
        private int trainX = -10;

        HeaderPanel() {
            setPreferredSize(new Dimension(520, 170));
            new javax.swing.Timer(30, e -> {
                trainX += 3;
                if (trainX > getWidth() + 210) {
                    trainX = -10;
                }
                repaint();
            }).start();
        }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();

            // latar gradasi merah tua -> biru tua
            g.setPaint(new GradientPaint(0, 0, new Color(0x3A, 0x0E, 0x18), w, h, new Color(0x0E, 0x1A, 0x40)));
            g.fillRect(0, 0, w, h);

            // 4 garis diagonal warna form Den-O
            Form[] fs = Form.values();
            for (int i = 0; i < fs.length; i++) {
                int x = w - 190 + i * 38;
                Polygon p = new Polygon(
                        new int[]{x, x + 30, x - 20, x - 50},
                        new int[]{0, 0, h - 30, h - 30}, 4);
                Color c = fs[i].color;
                g.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 210));
                g.fill(p);
            }

            // ornamen buah persik (visor Den-O / Momotaros)
            g.setColor(new Color(0, 0, 0, 80));
            g.fillOval(26, 24, 40, 40);
            g.setColor(PEACH);
            g.fillOval(22, 20, 40, 40);
            g.setColor(new Color(0xFF, 0xB3, 0xBD));
            g.fillOval(30, 27, 12, 12);
            g.setColor(new Color(0x43, 0xA0, 0x47));
            g.fillOval(38, 12, 22, 11);

            // judul
            g.setFont(new Font("SansSerif", Font.BOLD, 40));
            g.setColor(new Color(0, 0, 0, 120));
            g.drawString("KAMUS MINI", 77, 57);
            g.setColor(Color.WHITE);
            g.drawString("KAMUS MINI", 75, 55);
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            g.setColor(Form.AXE.color);
            g.drawString("DEN-O EDITION  \u2022  RIDE ON TIME", 77, 80);

            // rel kereta
            g.setColor(SILVER);
            g.setStroke(new BasicStroke(3f));
            g.drawLine(0, h - 26, w, h - 26);
            g.setStroke(new BasicStroke(2f));
            g.setColor(new Color(0x7A, 0x72, 0x96));
            for (int x = 0; x < w; x += 14) {
                g.drawLine(x, h - 30, x, h - 14);
            }

            // kereta Den-Liner: 4 gerbong warna Sword, Rod, Axe, Gun
            int by = h - 62;
            for (int i = 0; i < fs.length; i++) {
                int x = trainX - i * 66;
                g.setColor(fs[i].color);
                g.fillRoundRect(x, by, 60, 28, 10, 10);
                g.setColor(new Color(255, 255, 255, 210));
                g.fillRoundRect(x + 8, by + 6, 12, 9, 4, 4);
                g.fillRoundRect(x + 24, by + 6, 12, 9, 4, 4);
                g.fillRoundRect(x + 40, by + 6, 12, 9, 4, 4);
                g.setColor(new Color(0, 0, 0, 90));
                g.fillRect(x, by + 20, 60, 4);
                g.setColor(SILVER);
                g.fillOval(x + 8, by + 24, 10, 10);
                g.fillOval(x + 42, by + 24, 10, 10);
                if (i > 0) {
                    g.fillRect(x + 60, by + 13, 6, 4);
                }
            }
            // lampu depan
            g.setColor(new Color(0xFF, 0xF1, 0x76));
            g.fillOval(trainX + 54, by + 10, 9, 9);

            // garis aksen sesuai form terpilih
            g.setColor(accent);
            g.fillRect(0, h - 5, w, 5);
            g.dispose();
        }
    }

    /** Footer dengan strip 4 warna Den-O. */
    private class FooterPanel extends JPanel {
        FooterPanel() {
            setPreferredSize(new Dimension(520, 44));
            setBackground(BG);
            setLayout(new BorderLayout());
            JLabel l = new JLabel("Copyright by UMM 2026  \u2022  Struktur Data (G)  \u2022  Ore, sanjo!", SwingConstants.CENTER);
            l.setForeground(SILVER);
            l.setFont(new Font("SansSerif", Font.PLAIN, 12));
            add(l, BorderLayout.CENTER);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Form[] fs = Form.values();
            int seg = getWidth() / fs.length + 1;
            for (int i = 0; i < fs.length; i++) {
                g.setColor(fs[i].color);
                g.fillRect(i * seg, 0, seg, 5);
            }
        }
    }

    // ====================== MAIN ======================
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        UIManager.put("OptionPane.background", PANEL);
        UIManager.put("Panel.background", PANEL);
        UIManager.put("OptionPane.messageForeground", Color.WHITE);
        UIManager.put("OptionPane.messageFont", new Font("SansSerif", Font.BOLD, 14));
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}
