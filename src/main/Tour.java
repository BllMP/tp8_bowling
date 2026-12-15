import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

public class Tour {
    private final int numero;
    private final List<Integer> lancers;

    public Tour(int numero){
        this.numero = numero;
        this.lancers = new ArrayList<>();
    }

    public void ajouterLancer(int quilles){
        lancers.add(quilles);
    }

    public List<Integer> getLancers(){
        return lancers;
    }

    public int nombreLancers(){
        return lancers.size();
    }

    public int getNumero(){
        return numero;  
    }

    public boolean estStrike(){
        return !lancers.isEmpty() && lancers.get(0) == 10;
    }

    public boolean estSpare() {
        return lancers.size() >= 2
                && lancers.get(0) + lancers.get(1) == 10
                && !estStrike();
    }

}
