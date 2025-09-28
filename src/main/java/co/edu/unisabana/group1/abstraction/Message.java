package co.edu.unisabana.group1.abstraction;

import co.edu.unisabana.group1.implementation.INotificationPlatform;

public class Message extends Notification{

    public Message(INotificationPlatform platform) {
        super(platform);
    }
    @Override
    public void send(String title, String message) {
        platform.show("MENSAJE: " + title, message.toUpperCase());
    }
}
