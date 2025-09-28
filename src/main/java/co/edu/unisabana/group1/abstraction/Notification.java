package co.edu.unisabana.group1.abstraction;

import co.edu.unisabana.group1.implementation.INotificationPlatform;

public abstract class Notification {

    protected INotificationPlatform platform;

    public Notification(INotificationPlatform platform) {
        this.platform = platform;
    }

    public abstract void send(String title, String message);
}
