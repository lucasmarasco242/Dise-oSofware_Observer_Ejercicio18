public class ModuloFacturacionInventario implements ObservadorInventario {
    public void alCambiarStock(String producto, int stockAnterior, int stockNuevo, int delta) {
        if (delta < 0) {
            System.out.println("[FACTURACION] Registrando salida de " + (-delta) + " unidad(es) de '" + producto + "'.");
        }
    }
}