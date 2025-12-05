package com.example.ru.itis503;

public class Channel {
    private String channelName;
    private String[] subscribers;
    
    public Channel(String channelName) {
        this.channelName = channelName;
        this.subscribers = new String[1000]; 
    }
    public String getChannelName() {
        return channelName;
    }

    public String addSubscriber(String subscriber) {
        for (int i = 0; i < subscribers.length; i++) {
            if (subscribers[i] == null) {
                subscribers[i] = subscriber;
                return subscriber + " добавлен в канал " + channelName;
            }
        }
        return "Канал " + channelName + " полон. Не удалось добавить " + subscriber;
    }

    public String removeSubscriber(String subscriber) {
        for (int i = 0; i < subscribers.length; i++) {
            if (subscriber.equals(subscribers[i])) {
                subscribers[i] = null;
                return subscriber + " удален из канала " + channelName;
            }
        }
        return subscriber + " не найден в канале " + channelName;
    }

/*    public void setRole(String subscriber, Role role) {

    } 
*/
    public String[] getSubscribers() {
        return subscribers;
    }
}
