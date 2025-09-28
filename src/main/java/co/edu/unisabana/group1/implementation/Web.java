package co.edu.unisabana.group1.implementation;

public class Web implements INotificationPlatform {

    public Web() {
    }

    @Override
    public void show(String title, String message) {
        System.out.println("Notificacion web - " + title + ": " + message);
    }
}
