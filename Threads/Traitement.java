package IHM.Threads;

public class Traitement extends Thread {
    String nom;
    public Traitement(String nom){
        this.nom=nom;
    }
    public void run(){
        int i=0;
        while(i<10){
            System.out.println("traitement num "+i+"de thread"+nom);
            i++;
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
//        currentThread();
    }

}
