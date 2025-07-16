import javax.swing.JOptionPane;
import java.awt.*;
import java.io.*;
import java.net.*;
import java.util.*;
import java.awt.event.*;

public class SocialClient {

    public static void main(String[] args) {
        String username = JOptionPane.showInputDialog(null,
                "Enter Username", "Login", JOptionPane.QUESTION_MESSAGE);
        String password = JOptionPane.showInputDialog(null,
                "Enter Password", "Login", JOptionPane.QUESTION_MESSAGE);
        if (!password.equals(username.getPassword())) {
            throws new
        }
    }
}