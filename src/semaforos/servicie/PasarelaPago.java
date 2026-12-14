package semaforos.servicie;

import semaforos.models.Pedido;

public class PasarelaPago {
    public boolean procesar(Pedido pedido) throws InterruptedException{
        System.out.println(pedido + "-> Procesando pago");
        Thread.sleep(2000);

        System.out.println(pedido + "-> Pago aprovado");
        return true;
    }
    
}
