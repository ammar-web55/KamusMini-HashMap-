import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

/**
 * Tugas: Kamus Mini (Inggris -> Indonesia)
 * Struktur Data - HashMap
 */
public class KamusMini extends JFrame {

    // Exception khusus bila kata tidak ditemukan
    static class KataTidakDitemukanException extends Exception {
        public KataTidakDitemukanException(String message) {
            super(message);
        }
    }

    private final HashMap<String, String> kamus = new HashMap<>();

    private JTextField inputField;
    private JLabel hasilLabel;

    public KamusMini() {
        isiKamus();
        buatGUI();
    }

    // Mencari kata di HashMap; lempar exception jika get(k) == null
    private String cariKata(String kata) throws KataTidakDitemukanException {
        String hasil = kamus.get(kata.trim().toLowerCase());
        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    private void prosesCari() {
        String kata = inputField.getText();
        if (kata.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kata terlebih dahulu!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            String arti = cariKata(kata);
            hasilLabel.setText(kata.trim().toLowerCase() + "  =  " + arti);
            hasilLabel.setForeground(new Color(0, 120, 0));
        } catch (KataTidakDitemukanException e) {
            hasilLabel.setText("-");
            hasilLabel.setForeground(Color.RED);
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void buatGUI() {
        setTitle("Kamus Mini Inggris - Indonesia");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(480, 280);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel judul = new JLabel("KAMUS MINI (Inggris → Indonesia)", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 18));
        judul.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        add(judul, BorderLayout.NORTH);

        JPanel tengah = new JPanel(new GridLayout(3, 1, 5, 10));
        tengah.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        JPanel barisInput = new JPanel(new BorderLayout(8, 0));
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));
        JButton cariBtn = new JButton("Cari");
        barisInput.add(new JLabel("Kata (Inggris): "), BorderLayout.WEST);
        barisInput.add(inputField, BorderLayout.CENTER);
        barisInput.add(cariBtn, BorderLayout.EAST);

        hasilLabel = new JLabel("-", SwingConstants.CENTER);
        hasilLabel.setFont(new Font("Arial", Font.BOLD, 20));
        hasilLabel.setBorder(BorderFactory.createTitledBorder("Hasil Terjemahan"));

        JLabel jumlahLabel = new JLabel("Total kosakata: " + kamus.size(), SwingConstants.CENTER);

        tengah.add(barisInput);
        tengah.add(hasilLabel);
        tengah.add(jumlahLabel);
        add(tengah, BorderLayout.CENTER);

        cariBtn.addActionListener(e -> prosesCari());
        inputField.addActionListener(e -> prosesCari()); // tekan Enter
    }

    private void tambah(String inggris, String indonesia) {
        kamus.put(inggris.toLowerCase(), indonesia);
    }

    // Data minimal 100 kosakata
    private void isiKamus() {
        // Benda & alam
        tambah("apple", "apel");           tambah("book", "buku");
        tambah("water", "air");            tambah("fire", "api");
        tambah("house", "rumah");          tambah("car", "mobil");
        tambah("cat", "kucing");           tambah("dog", "anjing");
        tambah("bird", "burung");          tambah("fish", "ikan");
        tambah("sun", "matahari");         tambah("moon", "bulan");
        tambah("star", "bintang");         tambah("sky", "langit");
        tambah("earth", "bumi");           tambah("tree", "pohon");
        tambah("flower", "bunga");         tambah("river", "sungai");
        tambah("mountain", "gunung");      tambah("sea", "laut");
        tambah("rain", "hujan");           tambah("wind", "angin");
        // Makanan & minuman
        tambah("food", "makanan");         tambah("beverage", "minuman");
        tambah("rice", "nasi");            tambah("bread", "roti");
        tambah("milk", "susu");            tambah("egg", "telur");
        tambah("meat", "daging");          tambah("fruit", "buah");
        tambah("vegetable", "sayur");      tambah("sugar", "gula");
        tambah("salt", "garam");           tambah("coffee", "kopi");
        tambah("tea", "teh");
        // Perabot & tempat
        tambah("chair", "kursi");          tambah("table", "meja");
        tambah("door", "pintu");           tambah("window", "jendela");
        tambah("bed", "tempat tidur");     tambah("room", "kamar");
        tambah("kitchen", "dapur");        tambah("school", "sekolah");
        tambah("city", "kota");            tambah("village", "desa");
        tambah("road", "jalan");
        // Orang
        tambah("teacher", "guru");         tambah("student", "siswa");
        tambah("friend", "teman");         tambah("family", "keluarga");
        tambah("father", "ayah");          tambah("mother", "ibu");
        tambah("brother", "saudara laki-laki");
        tambah("sister", "saudara perempuan");
        tambah("child", "anak");           tambah("man", "pria");
        tambah("woman", "wanita");         tambah("boy", "anak laki-laki");
        tambah("girl", "anak perempuan");
        // Anggota tubuh
        tambah("head", "kepala");          tambah("hand", "tangan");
        tambah("foot", "kaki");            tambah("eye", "mata");
        tambah("ear", "telinga");          tambah("nose", "hidung");
        tambah("mouth", "mulut");          tambah("heart", "hati");
        // Sifat
        tambah("big", "besar");            tambah("small", "kecil");
        tambah("long", "panjang");         tambah("short", "pendek");
        tambah("hot", "panas");            tambah("cold", "dingin");
        tambah("new", "baru");             tambah("old", "tua");
        tambah("good", "baik");            tambah("bad", "buruk");
        tambah("happy", "senang");         tambah("sad", "sedih");
        tambah("beautiful", "cantik");     tambah("fast", "cepat");
        tambah("slow", "lambat");          tambah("high", "tinggi");
        tambah("low", "rendah");
        // Warna
        tambah("red", "merah");            tambah("blue", "biru");
        tambah("green", "hijau");          tambah("yellow", "kuning");
        tambah("black", "hitam");          tambah("white", "putih");
        // Kata kerja
        tambah("run", "lari");             tambah("walk", "berjalan");
        tambah("eat", "makan");            tambah("drink", "minum");
        tambah("sleep", "tidur");          tambah("read", "membaca");
        tambah("write", "menulis");        tambah("speak", "berbicara");
        tambah("listen", "mendengarkan");  tambah("see", "melihat");
        tambah("buy", "membeli");          tambah("sell", "menjual");
        tambah("come", "datang");          tambah("go", "pergi");
        tambah("play", "bermain");         tambah("study", "belajar");
        tambah("work", "bekerja");         tambah("open", "membuka");
        tambah("close", "menutup");
        // Lain-lain
        tambah("love", "cinta");           tambah("time", "waktu");
        tambah("day", "hari");             tambah("night", "malam");
        tambah("morning", "pagi");         tambah("money", "uang");
        tambah("computer", "komputer");    tambah("phone", "telepon");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}