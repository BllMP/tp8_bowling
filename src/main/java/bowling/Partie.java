package bowling;

import java.util.ArrayList;
import java.util.List;

public class Partie {

    private final List<Tour> tours;

    public Partie() {
        tours = new ArrayList<>();
        tours.add(new Tour(1));
    }

    public boolean ajouterLancer(int quilles) {

        Tour tour = getTourCourant();

        tour.ajouterLancer(quilles);

        // Tours 1 à 9
        if (tour.getNumero() < 10) {

            if (tour.estStrike()) {
                tours.add(new Tour(tour.getNumero() + 1));
                return false;
            }

            if (tour.nombreLancers() == 2) {
                tours.add(new Tour(tour.getNumero() + 1));
                return false;
            }

            return true;
        }

        // Tour 10
        return tourDixContinue();
    }

    private boolean tourDixContinue() {

        Tour tour = getTourCourant();

        int nbLancers = tour.nombreLancers();

        if (nbLancers == 1) {
            return true;
        }

        int premier = tour.getLancers().get(0);
        int second = tour.getLancers().get(1);

        // strike ou spare au 10e
        if (premier == 10 || premier + second == 10) {
            return nbLancers < 3;
        }

        // tour normal terminé
        return false;
    }

    public boolean estTerminee() {

        Tour tour = getTourCourant();

        // on n'est pas encore au 10e tour
        if (tour.getNumero() < 10) {
            return false;
        }

        int nbLancers = tour.nombreLancers();

        if (nbLancers < 2) {
            return false;
        }

        int premier = tour.getLancers().get(0);
        int second = tour.getLancers().get(1);

        // bonus après strike ou spare
        if (premier == 10 || premier + second == 10) {
            return nbLancers == 3;
        }

        return nbLancers == 2;
    }

    public int numeroTourCourant() {

        if (estTerminee()) {
            return 0;
        }

        return getTourCourant().getNumero();
    }

    public int numeroProchainLancer() {

        if (estTerminee()) {
            return 0;
        }

        Tour tour = getTourCourant();

        return tour.nombreLancers() + 1;
    }

    private Tour getTourCourant() {
        return tours.get(tours.size() - 1);
    }

    public int calculerScore() {

        List<Integer> lancers = tousLesLancers();

        int score = 0;
        int index = 0;

        for (int tour = 0; tour < 10; tour++) {

            if (valeur(lancers, index) == 10) {

                score += 10
                        + valeur(lancers, index + 1)
                        + valeur(lancers, index + 2);

                index++;
            }
            else if (valeur(lancers, index)
                    + valeur(lancers, index + 1) == 10) {

                score += 10
                        + valeur(lancers, index + 2);

                index += 2;
            }
            else {

                score += valeur(lancers, index)
                        + valeur(lancers, index + 1);

                index += 2;
            }
        }

        return score;
    }

    private List<Integer> tousLesLancers() {

        List<Integer> lancers = new ArrayList<>();

        for (Tour tour : tours) {
            lancers.addAll(tour.getLancers());
        }

        return lancers;
    }

    private int valeur(List<Integer> lancers, int index) {

        if (index < 0 || index >= lancers.size()) {
            return 0;
        }

        return lancers.get(index);
    }
}