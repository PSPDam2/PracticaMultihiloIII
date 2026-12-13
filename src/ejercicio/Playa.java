package ejercicio;

public class Playa {

    private static final int CAPACIDAD = 2;

    private int naufragos;
    private int ocupadas = 0;
    private int balsa1Esperando = 0;

    public Playa() {
        // entre 800 y 1000
        this.naufragos = (int) (Math.random() * 201) + 800;
    }

    /**
     * La balsa entra en la playa, si esta llena espera.
     * La balsa 1 tiene prioridad.
     */
    public synchronized void entrar(int id) throws InterruptedException {
        if (id == 1) {
            balsa1Esperando++;
        }
        // espera si esta llena o si la balsa 1 esta esperando
        while (ocupadas >= CAPACIDAD || (id != 1 && balsa1Esperando > 0)) {
            wait();
        }
        if (id == 1) {
            balsa1Esperando--;
        }
        ocupadas++;
    }

    /**
     * La balsa sale de la playa y avisa a las demas.
     */
    public synchronized void salir() {
        ocupadas--;
        notifyAll();
    }

    /**
     * Coge naufragos para la balsa. Si quedan menos que plazas, solo los que queden.
     */
    public synchronized int recoger(int plazas) {
        int recogidos = Math.min(plazas, naufragos);
        naufragos -= recogidos;
        System.out.println("Quedan " + naufragos + " naufragos");
        return recogidos;
    }

    public synchronized int getNaufragos() {
        return naufragos;
    }

    public synchronized boolean hayNaufragos() {
        return naufragos > 0;
    }
}
