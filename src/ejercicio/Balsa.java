package ejercicio;

public class Balsa implements Runnable {

    private static final int PLAZAS = 15;

    private int id;
    private Playa playa;
    private int rescatados;

    public Balsa(int id, Playa playa) {
        this.id = id;
        this.playa = playa;
        this.rescatados = 0;
    }

    public int getId() {
        return id;
    }

    public int getRescatados() {
        return rescatados;
    }

    @Override
    public void run() {
        System.out.println("La balsa actual es Balsa " + id + " y tiene " + PLAZAS + " plazas");
        try {
            while (playa.hayNaufragos()) {
                playa.entrar(id);
                int subidos = playa.recoger(PLAZAS);
                // subir a los naufragos 
                Thread.sleep((long) (Math.random() * 1000 + 2000));
                rescatados = rescatados + subidos;
                System.out.println("La balsa actual es Balsa " + id + " y rescatamos a " + subidos);
                playa.salir();
                // ir al barco y volver
                Thread.sleep((long) (Math.random() * 200 + 1800));
            }
            System.out.println("Ya no quedan naufragos y la Balsa " + id
                    + " esta volviendo a su puesto. Ha rescatado " + rescatados + " naufragos en total");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}