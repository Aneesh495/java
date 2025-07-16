import javax.swing.*;

public class OrderFormGUI {
    public static void main(String[] args) {
     //While loop for repeated orders
        while (true) {
            /** DO NOT CHANGE VALUES BELOW **/
            boolean hoodieInStock = true;
            boolean tshirtInStock = false;
            boolean longsleeveInStock = true;
            String item = "";
            int quantity = 0;
            String name = "";
            /** DO NOT CHANGE VALUES ABOVE **/

            //While loop to check order is in stock
            while (true) {
                String[] options = {"Hoodie", "T-shirt", "Long sleeve"};
                item = (String) JOptionPane.showInputDialog(null, "Select item style ", "Order Form",
                        JOptionPane.PLAIN_MESSAGE, null, options, null);
                if (item == null) {
                    JOptionPane.showMessageDialog(null, "order cancelled", "order form",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                } else if (item.equals("Hoodie") && !hoodieInStock) {
                    JOptionPane.showMessageDialog(null, "Out of Stock", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } else if (item.equals("T-shirt") && !tshirtInStock) {
                    JOptionPane.showMessageDialog(null, "Out of Stock", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } else if (item.equals("Long sleeve") && !longsleeveInStock) {
                    JOptionPane.showMessageDialog(null, "Out of Stock", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } else break;
            }

            //While loop to ensure quantity is a positive integer
            while (true) {
                //String to store order quantity
                String quantityValue = JOptionPane.showInputDialog(null,
                        "Enter quantity", "Order Form", JOptionPane.QUESTION_MESSAGE);
                try {
                    quantity = Integer.parseInt(quantityValue);
                    if (quantity > 0) break;
                    else {
                        JOptionPane.showMessageDialog(null, "Enter a number greater than 0",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(null,
                            "Enter an integer", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

            //While loop to ensure customer's full name is given
            while (true) {
                //String to store customer name
                name = JOptionPane.showInputDialog(null, "Enter your Name", "Order Form",
                        JOptionPane.QUESTION_MESSAGE);
                if (name != null && name.trim().contains(" ")) break;
                else JOptionPane.showMessageDialog(null, "Enter first and last name",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }

            /** Order Confirmation Message **/
            //information string for order
            String resultMessage = "Name: " + name + "\nItem: " + item + "\nQuantity: " + quantity;
            JOptionPane.showMessageDialog(null, resultMessage, "Order Confirmation",
                    JOptionPane.INFORMATION_MESSAGE);

            //int to check if customer wants to place another order
            int again = JOptionPane.showConfirmDialog(null,
                    "Would you like to place another order?", "Order Form", JOptionPane.YES_NO_OPTION);
            if (again != JOptionPane.YES_OPTION) break;
        } //end of repeated order while loop
    } //end of main method
} //end of order form gui class