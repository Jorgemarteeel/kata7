package software.ulpgc.kata7.application;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public static void main(String[] args) {
        new Main().setVisible(true);
    }

    public Main() {
        this.setTitle("Kata7 Application");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
        this.setLayout(new FlowLayout());
        this.add(new JLabel("Welcome to Kata7 Application"));
        this.add(new JButton("Click Me!"));
    }
}
