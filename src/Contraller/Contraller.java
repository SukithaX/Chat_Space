/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Contraller;

import Model.Link;
import View.Chat;
/**
 *
 * @author Sukhitha
 */
public class Contraller {
    private static Link WindowList = new Link();
    public static void addChatWindow(Chat chat){
    WindowList.add(chat);
    }
    public static void removeChatWindow(Chat chat){
    WindowList.remove(chat);
    }
    
    public void sendMessage(String message, Chat user){
    Chat[] WindowList = this.WindowList.toArray();
    for (Chat chat : WindowList ){
        if(chat==user){
        chat.viewMsg("Me :"+ message);
    }else{
        chat.viewMsg(user.getUserName()+" : "+message);
        }
    }
    }
}
