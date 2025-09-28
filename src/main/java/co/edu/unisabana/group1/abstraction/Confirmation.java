package co.edu.unisabana.group1.abstraction;

import co.edu.unisabana.group1.implementation.INotificationPlatform;

public class Confirmation extends Notification{

    public Confirmation(INotificationPlatform platform) {
        super(platform);
    }

    @Override
    public void send(String title, String message) {
        platform.show("CONFIRMACION: " + title, message.toUpperCase());
    }
}
