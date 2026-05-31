import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import javax.swing.*;

public class SimpleUserInterface extends JFrame {

    private JTextArea textBox;
    private Random random;

    public SimpleUserInterface() {
        random = new Random();

        // Basic frame setup
        setTitle("User Interface Program");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Text box in the center
        textBox = new JTextArea();
        textBox.setEditable(false);
        add(new JScrollPane(textBox), BorderLayout.CENTER);

        // Create the top menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem dateTimeItem = new JMenuItem("Show Date and Time");
        JMenuItem saveItem = new JMenuItem("Save to log.txt");
        JMenuItem colorItem = new JMenuItem("Change Green Color");
        JMenuItem exitItem = new JMenuItem("Exit");

        // First menu item: show date and time
        dateTimeItem.addActionListener(e -> {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter format = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
            textBox.setText("Current date and time: " + now.format(format));
        });

        // Second menu item: save text box contents to log.txt
        saveItem.addActionListener(e -> {
            try {
                FileWriter writer = new FileWriter("log.txt");
                writer.write(textBox.getText());
                writer.close();
                JOptionPane.showMessageDialog(this, "Saved to log.txt");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving file.");
            }
        });

        // Third menu item: change background to a random shade of green
        colorItem.addActionListener(e -> {
            int green = 100 + random.nextInt(156); // keeps green strong
            int red = random.nextInt(80);
            int blue = random.nextInt(80);

            Color randomGreen = new Color(red, green, blue);
            getContentPane().setBackground(randomGreen);
            textBox.setBackground(randomGreen);

            String hexColor = String.format("#%02X%02X%02X", red, green, blue);
            colorItem.setText("Green Color: " + hexColor);
        });

        // Fourth menu item: exit program
        exitItem.addActionListener(e -> {
            System.exit(0);
        });

        // Add items to menu
        menu.add(dateTimeItem);
        menu.add(saveItem);
        menu.add(colorItem);
        menu.add(exitItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        setVisible(true);
    }

    public static void main(String[] args) {
        new SimpleUserInterface();
    }
}