package hilos;

public interface ObservadorDescargas {
    void actualizarProgreso(int archivo, int porcentaje);

    void registrar(String mensaje);

    void descargasTerminadas();
}
