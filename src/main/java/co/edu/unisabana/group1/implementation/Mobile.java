package co.edu.unisabana.group1.implementation;

public class Mobile implements INotificationPlatform {

    public Mobile() {
    }

    @Override
    public void show(String title, String message) {
        System.out.println("Notificacion movil - " + title + ": " + message);
    }
}
