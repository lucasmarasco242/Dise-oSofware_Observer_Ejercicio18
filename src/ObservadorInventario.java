public interface ObservadorInventario {
    void alCambiarStock(String producto, int stockAnterior, int stockNuevo, int delta);
}