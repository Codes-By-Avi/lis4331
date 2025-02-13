import java.awt.event.ActionListener;
import javax.swing.*;
import java.util.InputMismatchException;
import java.text.DecimalFormat;

abstract class PaintCalc implements ActionListener {
    public static void main(String args[]) {

        String paintCostString = "", lengthString = "", widthString = "", heightString = "";
        double paintCost = 0.0, length = 0.0, width = 0.0, height = 0.0, area = 0.0, total = 0.0, gallons = 0.0;

        DecimalFormat moneyFormat = new DecimalFormat("$#,###,##0.00");
        DecimalFormat numberFormat = new DecimalFormat("#,###,##0.00");

        JOptionPane.showMessageDialog(null, "Program uses Java GUI message and input dialogs.\nProgram determines paint cost per room \nFor paint area simplicity: use length X height X 2 + width X height\nFormat numbers as per below\nProgram performs data validation.\n\nDeveloped by: Avionne E Douglas");

        // Handle Paint Cost input
        paintCostString = JOptionPane.showInputDialog(null, "Paint price per gallon:", "Paint Cost Calculator", JOptionPane.INFORMATION_MESSAGE);
        while (paintCost == 0.0) {
            try {
                paintCost = Double.parseDouble(paintCostString);
            } catch (NumberFormatException exception) {
                paintCostString = JOptionPane.showInputDialog(null, "Not a valid value. Please enter paint price per gallon:", "Paint Cost Calculator", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Handle Length input
        while (length == 0.0) {
            lengthString = JOptionPane.showInputDialog(null, "Room/house length:", "Paint Cost Calculator", JOptionPane.INFORMATION_MESSAGE);
            try {
                length = Double.parseDouble(lengthString);
            } catch (NumberFormatException exception) {
                lengthString = JOptionPane.showInputDialog(null, "Not a valid value. Please enter room/house length:", "Paint Cost Calculator", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Handle Width input
        while (width == 0.0) {
            widthString = JOptionPane.showInputDialog(null, "Room/house width:", "Paint Cost Calculator", JOptionPane.INFORMATION_MESSAGE);
            try {
                width = Double.parseDouble(widthString);
            } catch (NumberFormatException exception) {
                widthString = JOptionPane.showInputDialog(null, "Not a valid value. Please enter room/house width:", "Paint Cost Calculator", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Handle Height input
        while (height == 0.0) {
            heightString = JOptionPane.showInputDialog(null, "Room/house height:", "Paint Cost Calculator", JOptionPane.INFORMATION_MESSAGE);
            try {
                height = Double.parseDouble(heightString);
            } catch (NumberFormatException exception) {
                heightString = JOptionPane.showInputDialog(null, "Not a valid value. Please enter room/house height:", "Paint Cost Calculator", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Calculate the area and total cost
        area = (length * height * 2) + (width * height * 2);
        gallons = area / 350;
        total = gallons * paintCost;

        // Show the results in a message dialog
        JOptionPane.showMessageDialog(null, "Paint = " + moneyFormat.format(paintCost) + " per gallon.\nArea of room/house = " + numberFormat.format(area) + " sq ft.\nTotal cost = " + moneyFormat.format(total));
    }
}
