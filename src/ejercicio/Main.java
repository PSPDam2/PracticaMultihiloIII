package ejercicio;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {
        Playa playa = new Playa();
        int naufragosIniciales = playa.getNaufragos();
        System.out.println("Hay " + naufragosIniciales + " naufragos en la isla");

        Balsa[] balsas = new Balsa[5];
        for (int i = 0; i < balsas.length; i++) {
            balsas[i] = new Balsa(i + 1, playa);
        }
        Contador contador = new Contador();

        ExecutorService executorContador = Executors.newSingleThreadExecutor();
        ExecutorService executorBalsas = Executors.newFixedThreadPool(5);

        long inicio = System.currentTimeMillis();

        executorContador.execute(contador);
        for (int i = 0; i < balsas.length; i++) {
            executorBalsas.execute(balsas[i]);
        }

        // esperamos a que acaben las balsas
        executorBalsas.shutdown();
        while (!executorBalsas.isTerminated()) {
           
        }

        // ya ha acabado, paro el contador
        contador.parar();
        executorContador.shutdown();

        long fin = System.currentTimeMillis();
        System.out.println("El rescate ha concluido");

        System.out.println();
        System.out.println("INFORME");
        System.out.println("Tiempo tardado: " + (fin - inicio) / 1000.0 + " segundos");
        int total = 0;
        for (int i = 0; i < balsas.length; i++) {
            System.out.println("Balsa " + balsas[i].getId() + " ha rescatado " + balsas[i].getRescatados() + " naufragos");
            total = total + balsas[i].getRescatados();
        }
        System.out.println("Total rescatados: " + total + " de " + naufragosIniciales);
    }
}
