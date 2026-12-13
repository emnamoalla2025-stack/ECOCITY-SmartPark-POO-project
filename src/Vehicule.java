import java.util.ArrayList;

//ATTRIBUTS CLASSE VEHICULE
public class Vehicule {

    private String matricule;
    private String marque;
    private String couleur;
    private String type;
    private Etudiant proprietaire;  //le proprietaire est un etudiant
    private static ArrayList<Vehicule> ListeVehicule = new ArrayList<>();

    public static ArrayList<Vehicule> getListeVehicule() {
        return ListeVehicule;
    }

    public static void setListeVehicule(ArrayList<Vehicule> listeVehicule) {
        ListeVehicule = listeVehicule;
    }


    //CONSTRUCTEUR
public void vehicule(String marque , String couleur , String type, Etudiant proprietaire) {
    this.setMarque(marque);
    this.setCouleur(couleur);
    this.setType(type);
    this.setProprietaire(proprietaire);
}
public void vehicule(){
    this.matricule= getMatricule();
}


    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Etudiant getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(Etudiant proprietaire) {
        this.proprietaire = proprietaire;
    }

    public String getMatricule() {
        return matricule;
    }

//Methode tostring()
    @Override
 public String toString()  {
    return "Proprietaire:" + proprietaire + "--" + "Matricule:" + getMatricule()+ "--"+ "Marque:"+ marque + "--"  +"Couleur:" + couleur+
            "Type:" + type + "--" ;
    }

//METHODE AJOUT VEHICULE
    public void ajout_vehicule(Vehicule v){
        for(Vehicule ve : ListeVehicule){
            if(ve.getMatricule().equals(v.getMatricule())){
                System.out.println("Vehicule existe deja!");
            }
        }
        ListeVehicule.add(v);
    }

    //METHODE MODIFIER VEHICULE































}
