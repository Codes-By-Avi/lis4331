import javax.swing.*;
import java.awt.event.*;

abstract class Gui implements ActionListener {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Enter Integer:");
        JButton button = new JButton("Enter");
        JTextField integerEnter = new JTextField(20);

        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 10));
        panel.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setTitle("Number Test Dialog");
        frame.add(panel);

        // Main dialog with instructions
        JOptionPane.showMessageDialog(frame, "Program uses Java GUI message and input dialogs.\nProgram evaluates integers as even or odd.\nNote: Program *does* perform data validation, prompting user until correct data entered.", "Number Test Dialog", JOptionPane.INFORMATION_MESSAGE);

        label.setBounds(10, 20, 150, 25);
        panel.add(label);
        integerEnter.setBounds(100, 75, 100, 25);
        panel.add(integerEnter);
        button.setBounds(112, 125, 75, 25);
        panel.add(button);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int val = Integer.parseInt(integerEnter.getText());

                    // Show result dialog with the number being evaluated
                    if (val % 2 == 0) {
                        JOptionPane.showMessageDialog(frame, val + " is an even number.", "Message", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, val + " is an odd number.", "Message", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (NumberFormatException exception) {
                    // Show error dialog for invalid input
                    JOptionPane.showMessageDialog(frame, "Invalid integer. Please enter an integer.", "Number Test Dialog", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        frame.setVisible(true);
    }
}

