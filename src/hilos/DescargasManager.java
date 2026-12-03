package hilos;

public class DescargasManager {
    public static final int total = 3;
    private ObservadorDescargas obs;
    private volatile boolean cancelado;
    private int terminados;
    private int completados;

    public DescargasManager(ObservadorDescargas obs) {
        this.obs = obs;
    }

    public void iniciar() {
        cancelado = false;
        reiniciarContadores();
        Thread[] hilos = new Thread[total];
        for (int i = 0; i < total; i++) {
            hilos[i] = new Thread(new Descarga(i+1, this, obs));
        }
        for (int i = 0; i < total; i++) {
            hilos[i].start();
        }
        obs.registrar("Descargas iniciadas");
    }

    public void cancelar() {
        cancelado = true;
        obs.registrar("Descargas canceladas.");
    }

    public boolean isCancelado(){
        return cancelado;
    }

    private synchronized void reiniciarContadores() {
        terminados = 0;
        completados = 0;
    }

    public synchronized void hiloTerminado(boolean completo) {
        terminados++;
        if (completo) {
            completados++;
        }
        if (terminados == total) {
            if (completados == total) {
                obs.registrar("Todas las descargas han finalizado.");
            } else {
                obs.registrar("Descargas canceladas. Completadas: "+completados+"/"+total);
            }
            obs.descargasTerminadas();
        }


    }


}
