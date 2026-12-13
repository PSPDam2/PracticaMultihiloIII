package ejercicio;

public class Contador implements Runnable {

    private volatile boolean parado = false;

    public void parar() {
        parado = true;
    }

    @Override
    public void run() {
        int segundos = 0;
        try {
            while (!parado) {
                System.out.println(segundos);
                segundos++;
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Contador parado");
    }
}

