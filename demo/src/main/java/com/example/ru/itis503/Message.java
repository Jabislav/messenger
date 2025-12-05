package com.example.ru.itis503;

public class Message {
    private User user;
    private Group group;
    private Channel channel;
    private Object recipient;
    private String message;
    private String time;
    
    public Message(User user, Object recipient, String message, String time) {
        this.user = user;
        this.recipient = recipient;
        this.message = message;
        this.time = time;
    }

    public String getMessageInfo() {
        String recipientInfo;
        if (recipient instanceof User) {
            recipientInfo = "Пользователь: " + ((User) recipient).getName();
        } else if (recipient instanceof Group) {
            recipientInfo = "Группа: " + ((Group) recipient).getGroupName();
        } else if (recipient instanceof Channel) {
            recipientInfo = "Канал: " + ((Channel) recipient).getChannelName();
        } else {
            recipientInfo = "Неизвестный получатель";
        }
        return "От: " + user.getName() + ", Кому: " + recipientInfo + ", Сообщение: " + message + ", Время: " + time;
    }

    
}
