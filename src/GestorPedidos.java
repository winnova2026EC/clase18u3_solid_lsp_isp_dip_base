import java.util.Locale;

public class GestorPedidos {
    private final CanalNotificacion canal;

    public GestorPedidos(CanalNotificacion canal) {
        this.canal = canal;
    }

    public String confirmar(String codigoPedido, MetodoEnvio envio, double pesoKg) {
        double tarifa = envio.calcularTarifa(pesoKg);
        String mensaje = "Pedido: " + codigoPedido + " (" + envio.getNombre() + ", $"
                + String.format(Locale.US, "%.2f", tarifa) + ")";
        return canal.notificar(mensaje);
    }
}
