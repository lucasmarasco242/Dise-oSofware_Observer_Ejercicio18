 public class InventarioProducto {
    private String producto;
    private int stock;
    private ObservadorInventario[] observadores = new ObservadorInventario[10];
    private int cantidad = 0;

    public InventarioProducto(String producto, int stockInicial) {
        this.producto = producto;
        this.stock = stockInicial >= 0 ? stockInicial : 0;
    }

    public void suscribir(ObservadorInventario observador) {
        if (observador == null || cantidad >= observadores.length) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                return;
            }
        }
        observadores[cantidad] = observador;
        cantidad++;
    }

    public void desuscribir(ObservadorInventario observador) {
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                for (int j = i; j < cantidad - 1; j++) {
                    observadores[j] = observadores[j + 1];
                }
                observadores[cantidad - 1] = null;
                cantidad--;
                return;
            }
        }
    }

    public void ajustarStock(int delta) {
        if (delta == 0 || stock + delta < 0) {
            return;
        }
        int anterior = this.stock;
        this.stock = this.stock + delta;
        notificar(anterior, this.stock, delta);
    }

    public int getStock() {
        return stock;
    }

    private void notificar(int stockAnterior, int stockNuevo, int delta) {
        for (int i = 0; i < cantidad; i++) {
            observadores[i].alCambiarStock(producto, stockAnterior, stockNuevo, delta);
        }
    }
}
