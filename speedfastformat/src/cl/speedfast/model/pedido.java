package cl.speedfast.model;

import cl.speedfast.interfaces.*;

public abstract class pedido implements Despachable, Cancelable, Rastreable {

    protected int idPedido;
    protected String direccionEntrega;
    protected double distanciaKm;
    protected boolean cancelado;

    public pedido(int idPedido, String direccionEntrega, double distanciaKm) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;
        this.cancelado = false;
    }

    public abstract void mostrarResumen();

    public int getIdPedido() {
        return idPedido;
    }
}