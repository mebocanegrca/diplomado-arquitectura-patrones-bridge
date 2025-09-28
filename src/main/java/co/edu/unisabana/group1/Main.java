package co.edu.unisabana.group1;

import  co.edu.unisabana.group1.abstraction.*;
import  co.edu.unisabana.group1.implementation.*;


public class Main {
    public static void main(String[] args) {

    Notification notificacion1 = new Alert(new Desktop());
    notificacion1.send("Alerta de seguridad", "Se ha detectado una actividad inusual en su cuenta.");

    Notification notificacion2 = new Warning(new Mobile());
    notificacion2.send("Advertencia de almacenamiento", "Su dispositivo se esta quedando sin espacio de almacenamiento.");

    Notification notification3 = new Message(new Web());
    notification3.send("Mensaje de bienvenida", "Bienvenido a nuestra plataforma en linea!");

    Notification notification4 = new Confirmation(new Mobile());
    notification4.send("Confirmacion de pedido", "Su pedido ha sido confirmado y se esta procesando.");

    }
}
