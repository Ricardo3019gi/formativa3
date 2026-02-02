package cl.speedfast.model;

public class PedidoEncomienda extends pedido {

    public PedidoEncomienda(int id, String direccion, double distancia) {
        super(id, direccion, distancia);
    }

    @Override
    public int calcularTiempoEntrega() {
        return (int) (distanciaKm * 8);
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Pedido Encomienda #" + idPedido + " | Dirección: " + direccionEntrega);
    }

    @Override
    public void cancelarPedido() {
        cancelado = true;
        System.out.println("Pedido encomienda #" + idPedido + " cancelado");
    }

    @Override
    public void rastrearPedido() {
        System.out.println("Pedido encomienda #" + idPedido + " en camino");
    }
}