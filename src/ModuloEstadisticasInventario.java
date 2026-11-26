public class ModuloEstadisticasInventario implements ObservadorInventario {
    public void alCambiarStock(String producto, int stockAnterior, int stockNuevo, int delta) {
        System.out.println("[ESTADISTICAS] '" + producto + "' stock: " + stockAnterior + " -> " + stockNuevo + " (delta: " + delta + ")");
    }
}