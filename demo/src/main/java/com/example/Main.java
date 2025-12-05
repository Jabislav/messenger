package com.example;
import com.example.ru.itis503.User;
import com.example.ru.itis503.Group;
import com.example.ru.itis503.Channel;
import com.example.ru.itis503.Message;

public class Main {
    public static void main(String[] args) {
        User user = new User("JAB", "в сети");
        User user2 = new User("ИЛЮХА", "не в сети");
        User user3 = new User("Риф", "в сети");
        Group group = new Group("ITIS-503");
        Channel channel = new Channel("ВАЖНОЕ");
        group.addMember(user.getName());
        group.addMember(user2.getName());
        channel.addSubscriber(user.getName());
        channel.addSubscriber(user3.getName());
        Message message1 = new Message(user, user2, "Привет, ИЛЮХА!", "10:00");
        Message message2 = new Message(user2, group, "ЗДАРОВА ЧУВАКИ", "10:05");
        Message message3 = new Message(user3, channel, "ГО В КС", "10:10");
        System.out.println(user.userInfo());
        System.out.println(user2.userInfo());
        System.out.println(user3.userInfo());
        System.out.println(message1.getMessageInfo());
        System.out.println(message2.getMessageInfo());
        System.out.println(message3.getMessageInfo());
        
    }
}