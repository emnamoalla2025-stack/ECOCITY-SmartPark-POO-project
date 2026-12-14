public class Barriere {

    // Attributs de la classe Barriere
    private String type;
    private boolean ouverte;

    // Methodes de la classe Barriere

    // Constructeur parametre
    public Barriere(String type) {
        this.setType(type);
        this.ouverte = false;
    }

    // Constructeur non parametre
    public Barriere() {
        this.type = "ENTREE";
        this.ouverte = false;
    }

    // Getters et Setters

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type.equalsIgnoreCase("ENTREE") ||
                type.equalsIgnoreCase("SORTIE")) {
            this.type = type.toUpperCase();
        } else {
            System.out.println("Type invalide !");
        }
    }

    public boolean isOuverte() {
        return ouverte;
    }

    public void ouvrir() {
        this.ouverte = true;
        System.out.println("La barriere est ouverte.");
    }

    public void fermer() {
        this.ouverte = false;
        System.out.println("La barriere est fermee.");
    }

    public boolean estOuverte() {
        return ouverte;
    }

    public void controlerAcces(Etudiant e) {
       //if (e != null && e.verifierAbonnement()) {
            System.out.println("Acces autorise pour " + e.getNom());
            ouvrir();
        }
        else
        {
            System.out.println("Acces refuse : abonnement invalide !");
        }
    }

}

