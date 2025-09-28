package co.edu.unisabana.group1.implementation;

public class Desktop implements INotificationPlatform {

    public Desktop() {
    }

    @Override
    public void show(String title, String message) {
        System.out.println("Notificacion de escritorio - " + title + ": " + message);
    }

}
