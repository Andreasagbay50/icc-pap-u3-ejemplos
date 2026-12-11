package sincronizacion;

public class ReservaSincronizada extends Reserva{
    public ReservaSincronizada (int disponibilidad){
        super(disponibilidad);
    }
    @Override
    public synchronized boolean reservar() {
        // el hilo adquiere auntomaticamnete el monitor this
        //Ningun otro puede adquirirlo mientras el primero lo usa 
        // es decir mientras este metodo este metodo este en ejecucion
        //se ñogra adicionando sycronized al metodo
        return super.reservar();
        
    }
    
}
