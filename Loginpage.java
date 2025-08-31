import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.geom.RoundRectangle2D;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.swing.border.AbstractBorder;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Loginpage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel lblMessage; // now a field so we can update it

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Loginpage frame = new Loginpage();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Loginpage() {
        setTitle("Java Mug - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 600);
        setLocationRelativeTo(null);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(253, 245, 230));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(255, 255, 255, 200));
        mainPanel.setBounds(50, 50, 350, 480);
        mainPanel.setLayout(null);
        contentPane.add(mainPanel);

        JLabel lblTitle = new JLabel("JAVA MUG");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 36));
        lblTitle.setForeground(new Color(90, 50, 30));
        lblTitle.setBounds(10, 40, 330, 45);
        mainPanel.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Caffeine Bean Inventory");
        lblSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        lblSubtitle.setForeground(new Color(150, 120, 100));
        lblSubtitle.setBounds(10, 85, 330, 20);
        mainPanel.add(lblSubtitle);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 12));
        lblUsername.setForeground(new Color(90, 50, 30));
        lblUsername.setBounds(40, 140, 100, 15);
        mainPanel.add(lblUsername);

        usernameField = new JTextField();
        usernameField.setBackground(new Color(240, 220, 180));
        usernameField.setForeground(Color.BLACK);
        usernameField.setBounds(40, 160, 270, 40);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBorder(new RoundBorder(15, new Color(253, 245, 230)));
        usernameField.setColumns(10);
        mainPanel.add(usernameField);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        lblPassword.setForeground(new Color(90, 50, 30));
        lblPassword.setBounds(40, 220, 100, 15);
        mainPanel.add(lblPassword);

        passwordField = new JPasswordField();
        passwordField.setBounds(40, 240, 270, 40);
        passwordField.setBackground(new Color(240, 220, 180));
        passwordField.setForeground(Color.BLACK);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        mainPanel.add(passwordField);

        lblMessage = new JLabel(" ");
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
        lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));
        lblMessage.setForeground(Color.RED);
        lblMessage.setBounds(40, 290, 270, 15);
        mainPanel.add(lblMessage);

        JLabel lblForgotPassword = new JLabel("Forgot Password?");
        lblForgotPassword.setFont(new Font("Arial", Font.PLAIN, 11));
        lblForgotPassword.setForeground(new Color(0, 128, 192));
        lblForgotPassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblForgotPassword.setBounds(40, 320, 100, 15);
        mainPanel.add(lblForgotPassword);

     // === WIRE TO RESET PASSWORD PAGE ===
     lblForgotPassword.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
             Loginpage.this.dispose();
             Resetpassword_frame reset = new Resetpassword_frame();
             reset.setVisible(true);
         }
     });

        JLabel lblRegisterNow = new JLabel("Register Now");
        lblRegisterNow.setHorizontalAlignment(SwingConstants.RIGHT);
        lblRegisterNow.setFont(new Font("Arial", Font.PLAIN, 11));
        lblRegisterNow.setForeground(new Color(0, 128, 192));
        lblRegisterNow.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblRegisterNow.setBounds(210, 320, 100, 15);
        mainPanel.add(lblRegisterNow);

     // === WIRE TO REGISTER PAGE ===
     lblRegisterNow.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
             Loginpage.this.dispose();
             Register_frame register = new Register_frame();
             register.setVisible(true);
         }
     });

        JButton btnLogin = new JButton("LOGIN");
        btnLogin.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));
        btnLogin.setForeground(new Color(90, 50, 30));
        btnLogin.setBackground(new Color(222, 184, 135));
        btnLogin.setBounds(40, 360, 270, 50);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(new RoundBorder(25, new Color(240, 220, 180)));
        mainPanel.add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loginUser(usernameField.getText(), new String(passwordField.getPassword()));
            }
        });
    }

    private void loginUser(String username, String password) {
        try {
            URL url = new URL("http://localhost:8080/api/login");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String jsonInputString = String.format(
                "{\"username\": \"%s\", \"password\": \"%s\"}", username, password
            );

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int code = conn.getResponseCode();
            if (code == 200) {
                lblMessage.setText("");
                this.dispose();
                new Home_frame().setVisible(true);
            } else {
                lblMessage.setText("Incorrect username or password");
            }

        } catch (Exception ex) {
            lblMessage.setText("Error: " + ex.getMessage());
        }
    }

    private static class RoundBorder extends AbstractBorder {
        private int radius;
        private Color color;

        RoundBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setColor(color);
            g2d.draw(new RoundRectangle2D.Double(x, y, width - 1, height - 1, radius, radius));
            g2d.dispose();
        }

        @Override
        public Insets getBorderInsets(Comp