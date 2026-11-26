public class Main {
    public static void main(String[] args) {
        InventarioProducto inventario = new InventarioProducto("Monitor 24\"", 20);

        ObservadorInventario facturacion = new ModuloFacturacionInventario();
        ObservadorInventario estadisticas = new ModuloEstadisticasInventario();

        inventario.suscribir(facturacion);
        inventario.suscribir(estadisticas);

        inventario.ajustarStock(-5);
        inventario.ajustarStock(10);
    }
}