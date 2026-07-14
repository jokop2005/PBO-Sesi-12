import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AplikasiBiodata extends JFrame {
    // Komponen Input
    private JTextField txtNim, txtNama, txtProdi;
    // Komponen Tombol
    private JButton btnTampilkan, btnReset;
    // Komponen Output
    private JTextArea txtOutput;

    public AplikasiBiodata() {
        // Mengatur properti Window/Frame utama
        setTitle("Aplikasi Biodata Mahasiswa");
        setSize(550, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // Menggunakan Absolute Layout agar tata letak persis

        // --- PANEL INPUT DATA ---
        JPanel panelInput = new JPanel();
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Data"));
        panelInput.setBounds(10, 10, 515, 120);
        panelInput.setLayout(null);

        JLabel lblNim = new JLabel("NIM");
        lblNim.setBounds(15, 25, 100, 20);
        panelInput.add(lblNim);

        txtNim = new JTextField();
        txtNim.setBounds(180, 25, 320, 22);
        panelInput.add(txtNim);

        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(15, 55, 100, 20);
        panelInput.add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(180, 55, 320, 22);
        panelInput.add(txtNama);

        JLabel lblProdi = new JLabel("Program Studi");
        lblProdi.setBounds(15, 85, 100, 20);
        panelInput.add(lblProdi);

        txtProdi = new JTextField();
        txtProdi.setBounds(180, 85, 320, 22);
        panelInput.add(txtProdi);

        add(panelInput);

        // --- TOMBOL / BUTTONS ---
        btnTampilkan = new JButton("Tampilkan");
        btnTampilkan.setBounds(140, 140, 110, 30);
        add(btnTampilkan);

        btnReset = new JButton("Reset");
        btnReset.setBounds(260, 140, 90, 30);
        add(btnReset);

        // --- PANEL OUTPUT ---
        JPanel panelOutput = new JPanel();
        panelOutput.setBorder(BorderFactory.createTitledBorder("Output"));
        panelOutput.setBounds(10, 180, 515, 240);
        panelOutput.setLayout(new BorderLayout());

        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12)); // Agar spasi sejajar rapi
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        panelOutput.add(scrollPane, BorderLayout.CENTER);

        add(panelOutput);

        // --- ACTION LISTENERS (Logika Tombol) ---
        
        // 2. Ketika klik Tampilkan, data muncul di bagian output
        btnTampilkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nim = txtNim.getText();
                String nama = txtNama.getText();
                String prodi = txtProdi.getText();

                String hasil = "========== BIODATA MAHASISWA ==========\n\n"
                             + "NIM           : " + nim + "\n"
                             + "Nama          : " + nama + "\n"
                             + "Program Studi : " + prodi;
                
                txtOutput.setText(hasil);
            }
        });

        // 3. Ketika klik Reset, output menjadi bersih dan input dikosongkan
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNim.setText("");
                txtNama.setText("");
                txtProdi.setText("");
                txtOutput.setText("");
            }
        });
    }

    public static void main(String[] args) {
        // Menjalankan GUI di thread yang aman (Event Dispatch Thread)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AplikasiBiodata().setVisible(true);
            }
        });
    }
}