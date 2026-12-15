package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AdditionalGameTest {

    /*Des tests supplémentaires ont été ajoutés afin de vérifier 
    les cas limites du 10ᵉ tour, le calcul du score en cours de partie 
    et la gestion des bonus des spares et strikes. Cela améliore 
    la couverture et la robustesse de la solution. */

    private PartieMonoJoueur partie;

    @BeforeEach
    void setUp() {
        partie = new PartieMonoJoueur();
    }

    /**
     * Une partie vide vaut 0 point.
     */
    @Test
    void scoreInitial() {
        assertEquals(0, partie.score());
    }

    /**
     * Spare sans lancer bonus encore joué.
     */
    @Test
    void spareIncomplet() {

        partie.enregistreLancer(7);
        partie.enregistreLancer(3);

        assertEquals(10, partie.score());
    }

    /**
     * Strike sans lancer bonus encore joué.
     */
    @Test
    void strikeIncomplet() {

        partie.enregistreLancer(10);

        assertEquals(10, partie.score());
    }

    /**
     * Spare au dernier tour.
     */
    @Test
    void spareAuDernierTour() {

        lancerPlusieurs(18, 0);

        partie.enregistreLancer(5);
        partie.enregistreLancer(5);
        partie.enregistreLancer(7);

        assertEquals(17, partie.score());
        assertTrue(partie.estTerminee());
    }

    /**
     * Strike au dernier tour.
     */
    @Test
    void strikeAuDernierTour() {

        lancerPlusieurs(18, 0);

        partie.enregistreLancer(10);
        partie.enregistreLancer(5);
        partie.enregistreLancer(3);

        assertEquals(18, partie.score());
        assertTrue(partie.estTerminee());
    }

    /**
     * Triple strike au dernier tour.
     */
    @Test
    void tripleStrikeAuDernierTour() {

        lancerPlusieurs(18, 0);

        partie.enregistreLancer(10);
        partie.enregistreLancer(10);
        partie.enregistreLancer(10);

        assertEquals(30, partie.score());
        assertTrue(partie.estTerminee());
    }

    /**
     * Vérification des bonus d'un spare suivi d'un strike.
     */
    @Test
    void sparePuisStrike() {

        partie.enregistreLancer(5);
        partie.enregistreLancer(5);

        partie.enregistreLancer(10);

        assertEquals(30, partie.score());
    }

    private void lancerPlusieurs(int nombre, int quilles) {

        for (int i = 0; i < nombre; i++) {
            partie.enregistreLancer(quilles);
        }
    }
}