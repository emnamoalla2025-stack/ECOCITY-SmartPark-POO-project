public class place {

    private int numero;
    private String etat; // Libre, Occupee, Reservee
    private String type; // Normale, Handicapé

    public Place(int numero, String etat, String type) {
        this.numero = numero;
        this.etat = etat;
        this.type = type;
    }
    public void changerEtat(String nouvelEtat) {
        this.etat = nouvelEtat;
    }
    public boolean estDisponible() {
        return etat.equals("Libre");
    }

    public void reserver() {
        if (estDisponible()) {
            etat = "Reservee";
            System.out.println("Place reservee avec succes.");
        } else {
            System.out.println("Place non disponible.");
        }
    }


    public void liberer() {
        etat = "Libre";
        System.out.println("Place liberee avec succes.");
    }


    public void afficherPlace() {
        System.out.println("Numero : " + numero);
        System.out.println("Etat : " + etat);
        System.out.println("Type : " + type);
    }
}
