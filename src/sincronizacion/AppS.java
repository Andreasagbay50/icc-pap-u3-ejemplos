package sincronizacion;

public class AppS {
    public static void main(String[] args) throws Exception {
        // runEjemplo1();
        runEjemplo2();
        runEjemplo3();

    }
    /**
     * Acceso con sincronizacion pero no a todo el bloque del metodo
     * solo protege lo necesario 
     * 
     * ambos hilos pueden ejecutar parte del metodo de manera paralela
     * y parte de metodo de maneria corriente 
     * 
     * 
     */

    private static void runEjemplo3 ()throws InterruptedException {
  System.out.println("\nE3 -> Con Sincronizacion especifica" );
        ReservaMonitor reserva = new ReservaMonitor(1);
        HiloReserva hiloReserva1 = new HiloReserva("JUAN", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("PEPE", reserva);

        hiloReserva1.start();
        hiloReserva2.start();

        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles " + reserva.getDisponibles());

    }

    private static void runEjemplo2() throws InterruptedException {
        System.out.println("\nE2 -> Sincronizacion");
        ReservaSincronizada reserva = new ReservaSincronizada(1);
        HiloReserva hiloReserva1 = new HiloReserva("JUAN", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("PEPE", reserva);

        hiloReserva1.start();
        hiloReserva2.start();

        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles " + reserva.getDisponibles());

    }

    // acceso sin sincronizacion
    private static void runEjemplo1() throws InterruptedException {
        System.out.println("\nE1 -> Sin sincronizacion");
        Reserva reserva = new Reserva(1);
        HiloReserva hiloReserva1 = new HiloReserva("JUAN", reserva);
        HiloReserva hiloReserva2 = new HiloReserva("PEPE", reserva);

        hiloReserva1.start();
        hiloReserva2.start();

        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles " + reserva.getDisponibles());

    }

}
