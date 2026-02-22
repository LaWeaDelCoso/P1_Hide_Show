import javax.swing.*;
import java.awt.*;
import java.io.*;

public class HideShowApp extends JFrame {

    private File selectedImage;
    private File selectedTxt;
    private final Controller controller = new Controller();

    public HideShowApp() {

        setTitle("Práctica 1");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Práctica 1. \"Hide/Show\" Introduction to Criptography", SwingConstants.CENTER);
        JLabel name = new JLabel("Elena Arriaga Eliot Uriel",SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        name.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(6,1));

        JRadioButton hideRadio = new JRadioButton("Hide");
        JRadioButton showRadio = new JRadioButton("Show");
        ButtonGroup group = new ButtonGroup();
        group.add(hideRadio);
        group.add(showRadio);

        JButton imgBtn = new JButton("Subir Imagen BMP");
        JButton txtBtn = new JButton("Subir TXT");
        JButton execBtn = new JButton("Ejecutar");

        imgBtn.setVisible(false);
        txtBtn.setVisible(false);
        execBtn.setVisible(false);

        hideRadio.addActionListener(e -> {

            imgBtn.setVisible(true);
            txtBtn.setVisible(true);
            execBtn.setVisible(true);

        });

        showRadio.addActionListener(e -> {

            imgBtn.setVisible(true);
            txtBtn.setVisible(false);
            execBtn.setVisible(true);

        });

        imgBtn.addActionListener(e -> {

            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
                selectedImage = fc.getSelectedFile();

        });

        txtBtn.addActionListener(e -> {

            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
                selectedTxt = fc.getSelectedFile();

        });

        execBtn.addActionListener(e -> {

            try {

                if (hideRadio.isSelected())
                    controller.hide(selectedImage, selectedTxt);
                else
                    controller.show(selectedImage);

                JOptionPane.showMessageDialog(this, "Proceso completado.");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }

        });

        panel.add(name);
        panel.add(hideRadio);
        panel.add(showRadio);
        panel.add(imgBtn);
        panel.add(txtBtn);
        panel.add(execBtn);

        add(panel, BorderLayout.CENTER);

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HideShowApp().setVisible(true));
    }

}
