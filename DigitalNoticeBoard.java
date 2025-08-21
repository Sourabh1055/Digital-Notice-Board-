import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DigitalNoticeBoard extends JFrame implements ActionListener {
    private JTextArea noticeArea;     
    private JTextField inputField;    
    private JButton postButton, clearButton;

    public DigitalNoticeBoard() {
        setTitle("Campus Digital Notice Board");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel(" Campus Digital Notice Board", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        noticeArea = new JTextArea();
        noticeArea.setEditable(false);
        noticeArea.setFont(new Font("Serif", Font.PLAIN, 16));
        noticeArea.setBackground(new Color(255, 255, 204)); 
        JScrollPane scrollPane = new JScrollPane(noticeArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputField = new JTextField();
        inputField.setFont(new Font("Serif", Font.PLAIN, 16));
        inputPanel.add(inputField, BorderLayout.CENTER);

        postButton = new JButton("Post Notice");
        clearButton = new JButton("Clear Board");
        postButton.addActionListener(this);
        clearButton.addActionListener(this);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(postButton);
        buttonPanel.add(clearButton);

        inputPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(inputPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == postButton) {
            String notice = inputField.getText().trim();
            if (!notice.isEmpty()) {
                noticeArea.append("➡ " + notice + "\n");
                inputField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a notice!");
            }
        } 
        else if (e.getSource() == clearButton) {
            int confirm = JOptionPane.showConfirmDialog(this, "Clear all notices?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                noticeArea.setText("");
            }
        }
    }

    public static void main(String[] args) {
        new DigitalNoticeBoard();
    }
}
