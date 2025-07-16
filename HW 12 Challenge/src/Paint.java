import java.util.Random;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
//import statements^

/**
 * HW-11 -- Paint.java
 * <p>
 * Creates a relatively complex Paint system.
 *
 * @author Aneeshkrishna Parthasarathy, L04
 * @version November 10, 2024
 */
//JAVA DOC^
public class Paint extends JComponent implements Runnable { //Start of Paint class.
    private int formerX; //Initialize a variable for the former X value of the mouse pointer.
    private int currentX; //Initialize a variable for current X value of mouse pointer.
    private int formerY; //Initialize a variable for the former Y value of the mouse pointer.
    private int currentY; //Initialize a variable for the current Y of the mouse pointer.
    private JTextField rText; //"R button of the RGB" used to declare how much red user wants in the color.
    private JTextField bText; //"B button of the RGB" used to declare how much blue user wants in the color.
    private JTextField gText; //"G button of the RGB" used to declare how much green user wants in the color.
    private JTextField hexText; //For when a user wants to choose a custom color using HEX value.
    private JButton rgbButton; //Initialize RGB button for user to manually choose a color using HEX.
    private JButton hexButton; //Hex button for user to manually enter HEX Code to choose a color manually.
    private JButton eraseButton; //Initialize an "Erase Button" to manually erase paint from screen.
    private JButton fillButton; //Initialize a "Fill Button" to fill the entire screen with one color.
    private JButton clrButton; //Initialize a "Clear Button" to erase the whole screen in one go.
    private JButton randomButton; //Initialize a "Random Button" to choose a random paint color.
    private Random random; //Initialize "random" to later enable the random button to choose a random color.
    private Graphics2D graphics2D; //Initialize 2d Graphics for the canvas.
    private Image image;

    public static void main(String[] args) { //start of main method.
        SwingUtilities.invokeLater(new Paint());
    } //end of main method.

    protected void paintComponent(Graphics g) { //start of paintComponent method.
        if (image == null) { //start of if statement.
            image = createImage(getSize().width, getSize().height);
            graphics2D = (Graphics2D) image.getGraphics();
            graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            //used help from the internet and did research to code the above few lines^
            clearCanvas();
        } //end of if statement.
        g.drawImage(image, 0, 0, null);
    } //end of paintComponent Method.

    private void erase() { //start of erase method.
        graphics2D.setPaint(Color.white); //set the color to white to virtually "erase" anything the mouse hovers over.
    } //end of erase method.

    private void clearCanvas() { //start of clearCanvas method.
        graphics2D.setPaint(Color.white); //sets the current color to white.
        graphics2D.fillRect(0, 0, getSize().width, getSize().height); //paints the whole canvas white.
        graphics2D.setPaint(Color.black); //resets the current color back to black.
        resetTextFieldsToDefault(); //resets "hexText, rText, gText, and bText".
        repaint(); //start over.
    } //end of clearCanvas method.

    private void fillCanvas() { //start of fillCanvas method.
        graphics2D.fillRect(0, 0, getSize().width, getSize().height); //fills the canvas with current color.
        graphics2D.setPaint(Color.black); //resets the current color back to black.
        resetTextFieldsToDefault(); //resets "hexText, rText, gText, and bText".
        repaint(); //start over.
    } //end of fillCanvas method.

    private void setCurrentColorThroughHexCode() { //start of setColorFromHex method.
        try { //start of try method.
            Color currentColor = Color.decode(hexText.getText()); //attempts to decode HEX Code to a certain color.
            graphics2D.setPaint(currentColor); //set current color to the specified Hex code, if applicable.
            updateTextFields(currentColor); //updates "rText, hText, bText, and hexText" to align with current color.
        } catch (NumberFormatException nfe) { //end of try block and start of catch block.
            JOptionPane.showMessageDialog(this, "Not a valid Hex Value", "Error",
                    JOptionPane.ERROR_MESSAGE); //shows an error message if invalid hex code is provided by user.
        } //end of catch block.
    } //end of setColorFromHex method.

    private void setCurrentColorThroughRGB() { //start of setCurrentColorThroughRGB method.
        try { //start of try block.
            int red; //initialize variable to represent red value.
            int green; //initialize variable to represent green value.
            int blue; //initialize variable to represent blue value.
            if (rText.getText().isEmpty()) { // start of if statement.
                red = 0; //sets red to equal to 0 by default.
            } else { //end of if statement & start of else statement.
                red = Integer.parseInt(rText.getText()); //sets red value to Integer representation of "rText".
            } // end of else statement.

            if (gText.getText().isEmpty()) { //start of if statement.
                green = 0; //sets green to equal 0 by default.
            } else { //end of if statement & start of else statement.
                green = Integer.parseInt(gText.getText()); //sets green value to Integer representation of "gText".
            } // end of else statement.

            if (bText.getText().isEmpty()) { //start of if statement.
                blue = 0; //sets blue to equal 0 by default.
            } else { //end of if statement & start of else statement.
                blue = Integer.parseInt(bText.getText()); //sets blue value to Integer representation of "bText".
            } // end of else statement.

            Color currentColor = new Color(red, green, blue); //set current color to the specified RGB values.
            graphics2D.setPaint(currentColor); //sets the paint color to currentColor.
            hexText.setText(String.format("#%02x%02x%02x", red, green, blue)); //resets hexText accordingly.
        } catch (NumberFormatException nfe) { //end of try block & start of catch block.
            JOptionPane.showMessageDialog(this, "Not a valid RGB Value", "Error",
                    JOptionPane.ERROR_MESSAGE); //displays an error message if user inputs invalid RGB value.
        } //end of catch block.
    } //end of setCurrentColorThroughRGB method.

    private void setCurrentColorRandomly() { //start of setCurrentColorRandomly method.
        int red = random.nextInt(256); //randomly assigns a value from 0-256 to variable "red"
        int green = random.nextInt(256); //randomly assigns a value from 0-256 to variable "green"
        int blue = random.nextInt(256); //randomly assigns a value from 0-256 to variable "blue"
        Color newRandomColor = new Color(red, green, blue); //Assigns said RGB values to current color.
        graphics2D.setPaint(newRandomColor); //sets paint color to the random color.
        updateTextFields(newRandomColor); //updates all text fields accordingly.
    } //end of setCurrentColorRandomly method.

    private void resetTextFieldsToDefault() { //start of reset textFieldsToDefault method.
        hexText.setText("#"); //resets "hexText" to default value of "#".
        rText.setText(""); //resets "rText" to default value of "".
        gText.setText(""); //resets "gText" to default value of "".
        bText.setText(""); //resets "bText" to default value of "".
    } //end of resetTextFieldsToDefault method.

    private void updateTextFields(Color color) { //start of updateTextFields method.
        hexText.setText(String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue()));
        rText.setText(String.valueOf(color.getRed())); //sets "rText" to the red value of current color.
        gText.setText(String.valueOf(color.getGreen())); //sets "gText" to the green value of current color.
        bText.setText(String.valueOf(color.getBlue())); //sets "bText" to the blue value of current color.
    } //end of updateTextFields method.

    private void mouseTracking() { //start of mouseTracking method.
        //Used to listen to the mouse for drawing.
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) { //start of mousePressed method.
                formerX = e.getX(); //initializes "formerX" to the previous X value of the mouse pointer.
                formerY = e.getY(); //initializes "formerY" to the previous Y value of the mouse pointer.
            } //end of mousePressed method.
        });
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) { //start of mouseDragged method.
                currentX = e.getX(); //initializes "currentX" to the current X value of the mouse pointer.
                currentY = e.getY(); //initializes "currentY" to the current Y value of the mouse pointer.
                graphics2D.setStroke(new BasicStroke(5)); // sets pen drawer size to 5.
                graphics2D.drawLine(formerX, formerY, currentX, currentY); //draws lines based on mouse movement.
                repaint();
                formerX = currentX; //resets "formerX" to "currentX" to draw new line (horizontal axis).
                formerY = currentY; //resets "formerY" to "currentY" to draw new line (vertical axis).
            } //end of mouseDragged method.
        });
        //set the actions for buttons:
        clrButton.addActionListener(e -> clearCanvas()); //assigns "clr button" to clearCanvas method.
        fillButton.addActionListener(e -> fillCanvas()); //assigns "fill button" to fillCanvas method.
        eraseButton.addActionListener(e -> erase()); //assigns "erase button" to erase method button.
        randomButton.addActionListener(e -> setCurrentColorRandomly()); //assigns "random button" to random method.
        hexButton.addActionListener(e -> setCurrentColorThroughHexCode()); //assigns "hex button" to hex method.
        rgbButton.addActionListener(e -> setCurrentColorThroughRGB());  //assigns "rgbButton" to rgb method.
    } //end of mouseTracking method.

    public void run() { //start of run.
        JFrame paintCanvas = new JFrame("Paint"); //creates new JFrame "Paint Canvas" and names the title "Paint."
        paintCanvas.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //configures exit system.
        paintCanvas.setSize(800, 600); //sets canvas size to 800 width and 600 height.
        paintCanvas.setLocationRelativeTo(null);

        Container paint = paintCanvas.getContentPane();
        paint.setLayout(new BorderLayout());
        paint.add(this, BorderLayout.CENTER);

        //Fill the top of the panel with the necessary buttons.
        JPanel topPanel = new JPanel();
        clrButton = new JButton("Clear"); //Initializes clear button.
        fillButton = new JButton("Fill"); //Initializes fill button.
        eraseButton = new JButton("Erase"); //Initializes erase button.
        randomButton = new JButton("Random"); //Initializes random button.
        topPanel.add(randomButton); //adds random button.
        topPanel.add(clrButton); //adds clear button.
        topPanel.add(eraseButton); //adds erase button.
        topPanel.add(fillButton); //adds fill button.
        paint.add(topPanel, BorderLayout.NORTH);

        //Fill the bottom of the panel with the necessary color buttons and controls.
        JPanel bottomPanel = new JPanel();
        hexText = new JTextField("#", 10);
        rText = new JTextField("", 5); //initializes and places rText on the canvas.
        gText = new JTextField("", 5); //initializes and places gText on the canvas.
        bText = new JTextField("", 5); //initializes and places bText on the canvas.
        hexButton = new JButton("Hex"); //initializes hexButton.
        rgbButton = new JButton("RGB"); //initializes rgbButton.

        //add the buttons to the bottom panel.
        bottomPanel.add(hexText); //adds hexText.
        bottomPanel.add(hexButton); //adds hexButton.
        bottomPanel.add(new JLabel("R:")); //adds R: indicator.
        bottomPanel.add(rText); //adds rText text field.
        bottomPanel.add(new JLabel("G:")); //adds G: indicator.
        bottomPanel.add(gText); //adds gText text field.
        bottomPanel.add(new JLabel("B:")); //adds B: indicator.
        bottomPanel.add(bText); //adds bText text field.
        bottomPanel.add(rgbButton); //adds rgbButton.
        paint.add(bottomPanel, BorderLayout.SOUTH);

        random = new Random();

        mouseTracking();

        paintCanvas.setVisible(true); //makes the Canvas visible to user
    } //end of run.
} //end of Paint class.