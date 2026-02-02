package cl.speedfast.model;

public class PedidoComida extends pedido {

    public PedidoComida(int id, String direccion, double distancia) {
        super(id, direccion, distancia);
    }

    @Override
    public int calcularTiempoEntrega() {
        return (int) (distanciaKm * 5);
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Pedido Comida #" + idPedido + " | Dirección: " + direccionEntrega);
    }

    @Override
    public void cancelarPedido() {
        cancelado = true;
        System.out.println("Pedido comida #" + idPedido + " cancelado");
    }

    @Override
    public void rastrearPedido() {
        System.out.println("Pedido comida #" + idPedido + " en ruta");
    }
}
