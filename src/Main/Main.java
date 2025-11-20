/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Contraller.Contraller;
import View.Chat;
/**
 *
 * @author Sukhitha
 */
public class Main {
    public static void main (String[]args){
        Contraller controller = new Contraller();
        controller.addChatWindow(new Chat(controller, "Panda"));
}
    
}
