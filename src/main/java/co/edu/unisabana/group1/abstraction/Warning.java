package co.edu.unisabana.group1.abstraction;

import co.edu.unisabana.group1.implementation.INotificationPlatform;

public class Warning extends Notification{

    public Warning(INotificationPlatform platform) {
        super(platform);
    }

    @Override
    public void send(String title, String message) {
        platform.show("ADVERTENCIA: " + title, message.toUpperCase());
    }
}
