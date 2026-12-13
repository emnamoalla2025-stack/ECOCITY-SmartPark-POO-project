import java.time.LocalDate;
import java.util.ArrayList;

// CLASSE RESERVATION
// Une réservation lie un Etudiant (1) à une Place (1) pour une date donnée.
public class Reservation {

    // ATTRIBUTS (private => encapsulation)
    private int idReservation;
    private LocalDate dateReservation;
    private StatutReservation statut;
    private Etudiant etudiant;
    private Place place;

    // static : partagés par toute la classe, pas par un seul objet
    private static int compteur = 0;   // pour générer les id automatiquement
    private static ArrayList<Reservation> listeReservations = new ArrayList<>();


    // CONSTRUCTEUR PARAMETRE
    public Reservation(Etudiant etudiant, Place place, LocalDate dateReservation) {
        this.idReservation = ++compteur;          // id unique : 1, 2, 3, ...
        this.setEtudiant(etudiant);
        this.setPlace(place);
        this.setDateReservation(dateReservation);
        this.statut = StatutReservation.EN_ATTENTE; // toute réservation commence en attente
    }


    // GETTERS ET SETTERS (avec contrôles)
    public int getIdReservation() {
        return idReservation;
    }
    // pas de setIdReservation : l'id est généré automatiquement et ne doit pas changer

    public LocalDate getDateReservation() {
        return dateReservation;
    }

    public void setDateReservation(LocalDate dateReservation) {
        if (dateReservation == null || dateReservation.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La date de réservation ne peut pas être dans le passé.");
        }
        this.dateReservation = dateReservation;
    }

    public StatutReservation getStatut() {
        return statut;
    }
    // pas de setStatut public : le statut change seulement via confirmer/annuler

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        if (etudiant == null) {
            throw new IllegalArgumentException("Une réservation doit avoir un étudiant.");
        }
        this.etudiant = etudiant;
    }

    public Place getPlace() {
        return place;
    }

    public void setPlace(Place place) {
        if (place == null) {
            throw new IllegalArgumentException("Une réservation doit avoir une place.");
        }
        this.place = place;
    }

    public static ArrayList<Reservation> getListeReservations() {
        return listeReservations;
    }


    // METHODE VERIFIER DISPONIBILITE
    // La place est disponible si elle est libre ET qu'aucune autre réservation
    // active (non annulée) n'existe pour la même place à la même date.
    public boolean verifierDisponibilite() {
        if (!place.estDisponible()) {
            return false;
        }
        for (Reservation r : listeReservations) {
            if (r != this
                    && r.place == this.place
                    && r.dateReservation.equals(this.dateReservation)
                    && r.statut != StatutReservation.ANNULEE) {
                return false;
            }
        }
        return true;
    }


    // METHODE CREER RESERVATION (ajout à la liste)
    public void creerReservation() {
        if (listeReservations.contains(this)) {
            System.out.println("Cette réservation existe déjà !");
            return;
        }
        if (!verifierDisponibilite()) {
            System.out.println("Place non disponible pour cette date !");
            return;
        }
        listeReservations.add(this);
        System.out.println("Réservation n°" + idReservation + " créée (en attente de confirmation).");
    }


    // METHODE CONFIRMER RESERVATION
    public void confirmerReservation() {
    	
        if (statut != StatutReservation.EN_ATTENTE) {
            System.out.println("Seule une réservation en attente peut être confirmée !");
            return;
        }
        statut = StatutReservation.CONFIRMEE;
        place.reserver();   // on bloque la place (méthode de la classe Place)
        System.out.println("Réservation n°" + idReservation + " confirmée.");
    }
    }


   
