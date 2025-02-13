import javax.swing.*;

abstract class Gui {
    public static void main(String[] args) {
        JFrame frame = new JFrame();

        // Show the instructions dialog
        JOptionPane.showMessageDialog(frame,
            "Program uses Java GUI message and input dialogs.\nProgram evaluates integers as even or odd.\nNote: Program *does* perform data validation, prompting user until correct data entered.\n\nDeveloped by: Avionne E Douglas",
            "Number Test Dialog",
            JOptionPane.INFORMATION_MESSAGE);

        // Declare a variable to hold the user's input
        String input = "";
        boolean validInput = false;

        // Repeat asking for input until the user enters a valid integer
        while (!validInput) {
            // Prompt the user for an integer (only once per loop)
            input = JOptionPane.showInputDialog(frame, "Please enter an integer:", "Number Dialog Test", JOptionPane.PLAIN_MESSAGE);

            // Check if the user pressed Cancel or closed the dialog
            if (input == null) {
                JOptionPane.showMessageDialog(frame, "Operation canceled.", "Canceled", JOptionPane.INFORMATION_MESSAGE);
                return; // Exit if Cancel is clicked
            }

            // Try parsing the input integer
            try {
                int val = Integer.parseInt(input);  // Try parsing the input to an integer

                // If successful, set validInput to true, break the loop
                validInput = true;

                // Show the result dialog after valid input
                if (val % 2 == 0) {
                    JOptionPane.showMessageDialog(frame, val + " is an even number.", "Message", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, val + " is an odd number.", "Message", JOptionPane.INFORMATION_MESSAGE);
                }

            } catch (NumberFormatException exception) {
                // Show error dialog for invalid input
                JOptionPane.showMessageDialog(frame, "Invalid integer. Please enter a valid integer.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // No further input prompts after displaying the result
        frame.setVisible(false); // Hide the frame after processing is complete
    }
}

