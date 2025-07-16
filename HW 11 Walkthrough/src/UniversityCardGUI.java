import javax.swing.*;
/**
 * A Simple GUI that takes in details from the user and prints a University Card to the Terminal.
 *
 * <p>Purdue University -- CS18000 -- Fall 2022 -- Homework 11 -- Walkthrough</p>
 *
 * @author Purdue CS
 * @version June 13, 2022
 */
public class UniversityCardGUI {

    private static final String[] universityOptions = {"Purdue University", "Indiana University",
            "University of Illinois", "Ohio University"};

    private static final String[] standingOptions = {"Freshman", "Sophomore", "Junior", "Senior"};

    public static void main(String[] args) {
        String name;
        String email;
        String university;
        String classStanding;
        int age;

        showWelcomeMessageDialog();
        name = showNameInputDialog();
        age = showAgeInputDialog();
        email = showEmailInputDialog();
        university = showUniversityInputDialog();
        classStanding = showClassStandingInputDialog();
        showPrintingDetailsDialog();

        System.out.printf("Here are your University details:\n" +
                "University: %s\n" +
                "Name: %s\n" +
                "Email: %s\n" +
                "Class Standing: %s\n" +
                "Age: %d\n", university, name, email, classStanding, age);
    } //main

    public static void showWelcomeMessageDialog() {
        JOptionPane.showMessageDialog(null, "Welcome to University Card generator",
                "University Card", JOptionPane.INFORMATION_MESSAGE);
    } //showWelcomeMessageDialog

    public static String showNameInputDialog() {
        String name;
        do {
            name = JOptionPane.showInputDialog(null, "What is your full name?",
                    "University Card", JOptionPane.QUESTION_MESSAGE);
            if ((name == null) || (name.isEmpty())) {
                JOptionPane.showMessageDialog(null, "Name cannot be empty!", "University Card",
                        JOptionPane.ERROR_MESSAGE);

            } //end if

        } while ((name == null) || (name.isEmpty()));

        return name;
    } //showNameInputDialog

    public static int showAgeInputDialog() {
        int age = -1;
        boolean avail = false;
        do {
            String ageGiven = JOptionPane.showInputDialog(null, "What is your age?",
                    "University Card", JOptionPane.QUESTION_MESSAGE);
            try {
                age = Integer.parseInt(ageGiven);
                avail = true;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number!",
                        "University Card", JOptionPane.ERROR_MESSAGE);
            }
        } while (!avail); //showAgeInputDialog
        return age;
    }
    public static String showEmailInputDialog() {
            return JOptionPane.showInputDialog(null, "What is your email?",
                    "University Card", JOptionPane.QUESTION_MESSAGE);
    } //showEmailInputDialog

    public static String showUniversityInputDialog() {
        String university;
        do {
            university = (String) JOptionPane.showInputDialog(null, "Select your university",
                    "University Card", JOptionPane.QUESTION_MESSAGE, null, universityOptions,
                    universityOptions[0]);
            if (university == null) {
                JOptionPane.showMessageDialog(null, "Choice cannot be empty!", "University Card",
                        JOptionPane.ERROR_MESSAGE);

            } //end if

        } while (university == null);

        return university;
    } //showUniversityInputDialog

    public static String showClassStandingInputDialog() {
        String classStanding;
        do {
            classStanding = (String) JOptionPane.showInputDialog(null,
                    "Select your class standing", "University Card", JOptionPane.QUESTION_MESSAGE,
                    null, standingOptions, standingOptions[0]);
            if (classStanding == null || classStanding.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a valid class standing!",
                        "University Card", JOptionPane.ERROR_MESSAGE);
            }
        } while (classStanding == null || classStanding.isEmpty());
        return classStanding;
    } //showClassStandingInputDialog

    public static void showPrintingDetailsDialog() {
        JOptionPane.showMessageDialog(null, "Printing Details to Terminal...",
                "University Card", JOptionPane.INFORMATION_MESSAGE);
    } //showPrintingDetailsDialog
} //UniversityCard
