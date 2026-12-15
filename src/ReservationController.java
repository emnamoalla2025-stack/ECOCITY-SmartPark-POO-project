import javafx.collections.FXCollections;

public class ReservationController {

    private final ReservationView vue;

    public ReservationController(ReservationView vue) {
	        this.vue = vue;
	        Outils.remplirEtudiants(vue.getCombo());
	        vue.getReserver().setOnAction(e -> reserver());
	        vue.getAnnuler().setOnAction(e -> annuler());
	        rafraichir();
	    }

	    private void reserver() {
	        Etudiant e = vue.getCombo().getValue();
	        if (e == null) {
	            Outils.erreur("Choisis un etudiant.");
	            return;
	        }
	        if (vue.getDate().getValue() == null) {
	            Outils.erreur("Choisis une date.");
	            return;
	        }
	        // reserverPlace() ne retourne rien : on compare le nombre de reservations avant/apres
	        int avant = Reservation.getListeReservations().size();
	        try {
	            e.reserverPlace(Donnees.PARKING, vue.getDate().getValue());
	        } catch (RuntimeException ex) {
	            Outils.erreur(ex.getMessage());
	            return;
	        }
	        if (Reservation.getListeReservations().size() > avant) {
	            Outils.info("Reservation effectuee !");
	        } else {
	            Outils.erreur("Reservation impossible : abonnement invalide, date non autorisee ou parking complet.");
	        }
	        rafraichir();
	    }

	    private void annuler() {
	        Reservation r = vue.getListe().getSelectionModel().getSelectedItem();
	        if (r == null) {
	            Outils.erreur("Selectionne une reservation.");
	            return;
	        }
	        r.annulerReservation();
	        rafraichir();
	    }

	    private void rafraichir() {
	        vue.getPlaces().setText(Donnees.PARKING.afficher());
	        vue.getListe().setItems(FXCollections.observableArrayList(Reservation.getListeReservations()));
	    }
	}





