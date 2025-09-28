package co.edu.unisabana.group1.abstraction;

import co.edu.unisabana.group1.implementation.INotificationPlatform;

public class Alert extends Notification {

    public Alert(INotificationPlatform platform) {
        super(platform);
    }

    @Override
    public void send(String title, String message) {
        platform.show("ALERTA: " + title, message.toUpperCase());
    }
}
