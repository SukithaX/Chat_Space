package Main;

import Contraller.Contraller;
import View.Chat;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {

        
        com.formdev.flatlaf.FlatDarkLaf.setup();

        Contraller controller = new Contraller();

        
        Chat chatPanel = new Chat(controller, "Panda");

        
        JFrame frame = new JFrame("Chat - Panda");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(chatPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        controller.addChatWindow(chatPanel);
    }
}