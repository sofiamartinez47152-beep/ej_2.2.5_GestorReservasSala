import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("SIMULACIÓN CONCURRENTE DE LA SALA DE LECTURA:");
        //Obtenemos la instancia del Singleton
        GestorReservasSala gestor = GestorReservasSala.getInstance();
        //Hilos para simular 20 solicitudes simultáneas de diferentes socios
        int totalSolicitudes = 20;
        ExecutorService executor = Executors.newFixedThreadPool(10); // 10 hilos trabajando en paralelo
        System.out.println("Enviando " +totalSolicitudes+ " solicitudes concurrentes a los mostradores...\n");
        for (int i = 1; i <= totalSolicitudes; i++) {
            final String idSocio = "Socio-" + i;
            executor.submit(() -> {
                //Cada hilo ejecuta de forma concurrente la petición de reserva
                gestor.registrarReserva(idSocio);
            });
        }
        //Cerramos el executor y esperamos a que terminen todos los hilos de procesar
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
        //Consultamos el estado final de la sala tras las solicitudes
        gestor.consultarEstado();
        //Probamos las reglas de cancelación
        System.out.println("\nPRUEBAS DE CANCELACIÓN:");
        //Cancelación de un socio real que sí tiene lugar
        gestor.cancelarReserva("Socio-3");
        //Intento de cancelación de un socio inexistente (no debe alterar la disponibilidad)
        gestor.cancelarReserva("Socio-999");
        //Estado final
        gestor.consultarEstado();
    }
}
