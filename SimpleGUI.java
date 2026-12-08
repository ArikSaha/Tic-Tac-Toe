import javax.swing.*;

public class SimpleGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("আমার প্রথম GUI");
        JButton button = new JButton("ক্লিক করো");

        button.addActionListener(e -> 
            JOptionPane.showMessageDialog(frame, "হ্যালো, তুমি ক্লিক করেছো!")
        );

        frame.add(button);
        frame.setSize(2000, 1500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}