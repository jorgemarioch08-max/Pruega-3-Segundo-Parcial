package hilos;

import javax.swing.*;
import java.util.Random;

public class Descarga implements Runnable{
    private int num;
    private int ret;
    private DescargasManager manager;
    private ObservadorDescargas  obs;

    public Descarga(int num, DescargasManager manager, ObservadorDescargas obs){
        this.num = num;
        this.manager = manager;
        this.obs = obs;

        ret = 30 + new Random().nextInt(91);
    }

    @Override
    public void run() {
        String fileN = "Archivo "+num;
        int progreso = 0;
        while(progreso < 100 && !manager.isCancelado()){
            try {
                Thread.sleep(ret);
            } catch (InterruptedException e) {
                break;
            }
            progreso++;
            obs.actualizarProgreso(num, progreso);
            if (progreso % 10 == 0 && progreso < 100) {
                obs.registrar(fileN+": descarga al "+progreso+"%");
            }
        }

        if (progreso == 100) {
            obs.registrar(fileN+": descarga completada.");
            manager.hiloTerminado(true);
        } else  {
            obs.registrar(fileN+": descarga cancelada al "+progreso+"%");
            manager.hiloTerminado(false);
        }
    }
}
