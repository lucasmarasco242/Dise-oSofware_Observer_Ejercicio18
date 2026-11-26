Ejercicio 18 - Refactorización de Código Acoplado hacia Bus de Eventos

Explicación del programa

En este ejercicio se refactorizó la modificación de stock de un producto hacia el patrón de diseño Observer, eliminando llamadas directas a módulos de facturación y estadísticas, sin utilizar librerías externas ni imports.
El programa cuenta con:
- Una interfaz ObservadorInventario con el método alCambiarStock(String producto, int stockAnterior, int stockNuevo, int delta).
- Dos clases observadoras (ModuloFacturacionInventario y ModuloEstadisticasInventario) que reaccionan ante cambios de stock.
- Una clase InventarioProducto que gestiona el stock y notifica a los observadores registrados.

Luego, dentro del método main, se crea el inventario de un producto, se suscriben ambos módulos y se realizan ajustes de stock.

Lógica utilizada

La lógica del programa consiste en:
- Definir una interfaz común ObservadorInventario para desacoplar InventarioProducto de los módulos receptores.
- Mantener en InventarioProducto únicamente la gestión del stock y la notificación a sus oyentes.
- Evitar que la clase de inventario o el cliente conozcan implementaciones concretas de facturación o estadísticas.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
[FACTURACION] Registrando salida de 5 unidad(es) de 'Monitor 24"'.
[ESTADISTICAS] 'Monitor 24"' stock: 20 -> 15 (delta: -5)
[ESTADISTICAS] 'Monitor 24"' stock: 15 -> 25 (delta: 10)

Captura de pantalla

<img width="774" height="202" alt="image" src="https://github.com/user-attachments/assets/6e792d4b-c00e-424e-8926-01437c6b550e" />
