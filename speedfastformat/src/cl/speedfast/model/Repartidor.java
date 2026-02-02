package cl.speedfast.model;

import java.util.List;
import java.util.Random;

public class Repartidor implements Runnable {

    private String nombre;
    private List<pedido> pedidos;

    public Repartidor(String nombre, List<pedido> pedidos) {
        this.nombre = nombre;
        this.pedidos = pedidos;
    }

    @Override
    public void run() {
        Random random = new Random();

        System.out.println("🚴 Repartidor " + nombre + " inicia sus entregas");

        for (pedido pedido : pedidos) {
            System.out.println("📦 " + nombre + " entregando pedido #" + pedido.getIdPedido());
            pedido.mostrarResumen();

            try {
                int pausa = 1000 + random.nextInt(2000);
                Thread.sleep(pausa);
            } catch (InterruptedException e) {
                System.out.println("⚠️ Repartidor interrumpido: " + nombre);
            }

            System.out.println("✅ Pedido #" + pedido.getIdPedido() + " entregado por " + nombre);
        }

        System.out.println("🏁 Repartidor " + nombre + " terminó todas sus entregas");
    }
}