package cl.speedfast.model;

public class PedidoExpress extends pedido {

    public PedidoExpress(int id, String direccion, double distancia) {
        super(id, direccion, distancia);
    }

    @Override
    public int calcularTiempoEntrega() {
        return (int) (distanciaKm * 3);
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Pedido Express #" + idPedido + " | Dirección: " + direccionEntrega);
    }

    @Override
    public void cancelarPedido() {
        cancelado = true;
        System.out.println("Pedido express #" + idPedido + " cancelado");
    }

    @Override
    public void rastrearPedido() {
        System.out.println("Pedido express #" + idPedido + " despachado");
    }
}
