package cl.speedfast.app;

import cl.speedfast.model.*;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class main {

    public static void main(String[] args) {

        List<pedido> pedidos1 = List.of(
                new PedidoComida(1, "Av. España 123", 5),
                new PedidoExpress(2, "Las Condes 456", 3)
        );

        List<pedido> pedidos2 = List.of(
                new PedidoEncomienda(3, "Providencia 789", 8),
                new PedidoComida(4, "Ñuñoa 321", 4)
        );

        List<pedido> pedidos3 = List.of(
                new PedidoExpress(5, "Maipú 654", 6),
                new PedidoEncomienda(6, "La Florida 987", 7)
        );

        Repartidor r1 = new Repartidor("Carlos", pedidos1);
        Repartidor r2 = new Repartidor("María", pedidos2);
        Repartidor r3 = new Repartidor("Pedro", pedidos3);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.execute(r1);
        executor.execute(r2);
        executor.execute(r3);

        executor.shutdown();
    }
}
