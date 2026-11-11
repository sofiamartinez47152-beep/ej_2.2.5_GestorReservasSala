import java.util.HashSet;
import java.util.Set;
public class GestorReservasSala {
    //Instancia estática volátil para asegurar visibilidad correcta entre hilos concurrentes
    private static volatile GestorReservasSala instanciaUnica;
    //Capacidad máxima de la sala de lectura
    private static final int CAPACIDAD_MAXIMA = 10;
    //Estructura interna para almacenar los identificadores de los socios con reserva activa
    private Set<String> reservasActivas;
    //Constructor privado para evitar que usen 'new GestorReservasSala()' afuera
    private GestorReservasSala(){
        this.reservasActivas = new HashSet<>();
        System.out.println("Gestor Concurrente de Reservas inicializado (Capacidad máxima: " +CAPACIDAD_MAXIMA+ " lugares).");
    }
    //Metodo estático de acceso público con "Double-Checked Locking" para la seguridad ante la concurrencia de hilos
    public static GestorReservasSala getInstance(){
        //Si la instancia es única nadie la creó todavía
        if (instanciaUnica == null){
            synchronized (GestorReservasSala.class){
                if (instanciaUnica == null){
                    //Se crea por primera vez
                    instanciaUnica = new GestorReservasSala();
                }
            }
        }
        //Devolvemos la instancia que se creo recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
    //Metodo para registrar reserva
    public synchronized boolean registrarReserva(String socio) {
        //Rechazar reservas duplicadas del mismo socio
        if (reservasActivas.contains(socio)) {
            System.out.println("Aviso: El socio [" +socio+ "] ya cuenta con una reserva activa.");
            return false;
        }
        //Rechazar si la sala está llena
        if (reservasActivas.size() >= CAPACIDAD_MAXIMA) {
            System.out.println("Solicitud rechazada para [" +socio+ "]: Sala completa (10/10 lugares ocupados).");
            return false;
        }
        //Si hay lugar y no está duplicado, registramos la reserva
        reservasActivas.add(socio);
        System.out.println("[" +socio+ "] ¡Reserva exitosa! Lugares ocupados: " + reservasActivas.size() + "/" + CAPACIDAD_MAXIMA);
        return true;
    }
    //Metodo para cancelar reserva
    public synchronized boolean cancelarReserva(String socio){
        //Cancelar una reserva inexistente no debe alterar la disponibilidad
        if (!reservasActivas.contains(socio)){
            System.out.println("Error de cancelación: El socio [" +socio+ "] no registra ninguna reserva activa.");
            return false; //No modifica el estado
        }
        reservasActivas.remove(socio);
        int disponibles = CAPACIDAD_MAXIMA - reservasActivas.size();
        System.out.println("[" +socio+ "] Cancelación exitosa. Lugar liberado. Lugares disponibles: " + disponibles);
        return true;
    }
    //Consultar reservas activas y lugares disponibles
    public synchronized void consultarEstado() {
        int disponibles = Math.max(0, CAPACIDAD_MAXIMA - reservasActivas.size());
        System.out.println("\nESTADO ACTUAL DE LA SALA DE LECTURA:");
        System.out.println("-Lugares ocupados: " +reservasActivas.size()+ "/" +CAPACIDAD_MAXIMA);
        System.out.println("-Lugares disponibles: " +disponibles);
        System.out.println("-Socios con reserva activa: " +reservasActivas);
    }
}