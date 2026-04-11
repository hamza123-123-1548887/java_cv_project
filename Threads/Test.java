package IHM.Threads;

public class Test {
    public static void main(String[] args) {
        System.out.println("debut de programme pincipale");
        Traitement ta=new Traitement("A");
        Traitement tb=new Traitement("B");

        ta.start();

        try {
            ta.join();//tb attent la termination de ta
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        tb.start();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if(tb.isAlive())
            tb.interrupt();//killer le tb aprer 5s de sleep de main (s'il est tb encore vive)



        System.out.println("fin programme principale");
    }
}
