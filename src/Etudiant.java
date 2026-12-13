import java.util.ArrayList;

//ATTRIBUTS DE LA CLASSE ETUDIANT
    public class Etudiant {
    private String CIN;
    private String nom;
    private String prenom;
    private int numetudiant;
    private String email;
    private String tel;
    private static ArrayList<Etudiant> ListeEtudiants = new ArrayList<>();  //Static car elle appartient pas a un seul objet mais toutte la classe.


    //METHODES DE LA CLASSE ETUDIANT
  //CONSTRUCTEUR PARAMETREE
  public void etudiant(String nom , String prenom, int numetudiant, String email, String tel)  {
      this.setNom(nom);
      this.setPrenom(prenom);
      this.setNumetudiant(numetudiant);
      this.setTel(tel);
      this.setEmail(email);
  }

  //CONSTRUCTEUR NON PARAMETREE POUR CIN
  public void etudiant(){
      this.CIN= getCIN();
  }


  //L'ENCAPSULATION
       public String getNom() {
           return nom;
       }

       public void setNom(String nom) {
       this.nom = nom;
           if (nom == null || !nom.matches("[\\p{L} '-]+")) { //\p{L} correspond au lettres de toutes les languages
               throw new IllegalArgumentException("Name must contain only letters.");
           }
               throw new IllegalArgumentException("Nom doit contenir que des lettres.");
           }


       public String getPrenom() {
           return prenom;
       }

       public void setPrenom(String prenom) {
           this.prenom = prenom;
       }

       public int getNumetudiant() {
           return numetudiant;
       }

       public void setNumetudiant(int numetudiant) {
           this.numetudiant = numetudiant;
           if(numetudiant ==0){
               System.out.println("Numero etudiant ne peut pas etre null!");
           }
       }

       public String getEmail() {
           return email;
       }

       public void setEmail(String email) {
           this.email = email;
       }

       public String getTel() {
           return tel;
       }

       public void setTel(String tel) {
           this.tel = tel;
           if(tel.length()!=8){
               System.out.println("Le numero de telephone doit etre 8 chiffres !");
           }
       }

       public String getCIN() {
           return CIN;
       }



       //METHODE AJOUT ETUDIANT  ( l'ajout d'un etudiant a la liste etudiant)
       public static void Ajout_etudiant(Etudiant e){
       if (e== null){
           System.out.println("Rempli les données de l'etudiant!");
           return;
       }
       for( Etudiant et : ListeEtudiants){
           if(et.getCIN().equals(e.getCIN())){
               System.out.println("Cet etudiant existe deja !");
               return;
           }
       }

          ListeEtudiants.add(e);
           System.out.println("Etudiant ajouté avec succes!");
       }


       //METHODE MODIFIER ETUDIANT
       public static void mod_etudiant(String CIN,String nouv_nom, String nouv_prenom, String nouv_email, String nouv_tel ){
       for(Etudiant e : ListeEtudiants){
           if(e.getCIN().equals(CIN)){
               e.setNom(nouv_nom);
               e.setPrenom(nouv_prenom);
               e.setEmail(nouv_email);
               e.setTel(nouv_tel);
               System.out.println("Etudiant modifié avec succès!");
               return;
           }
       }

           System.out.println("Etudiant introuvable!");
       }


       //METHODE SUPPRIMER ETUDIANT
    public static void supp_etudiant(Etudiant e){
      for(Etudiant et: ListeEtudiants){
          if(et.getCIN().equals(e.getCIN())) {
              ListeEtudiants.remove(et);
              System.out.println("Etudiant supprimé avec succès!");
              return;
          }
      }
        System.out.println("Etudiant introuvable!");
    }


    //FONCTION TOSTRING
    //jai deux options pour utiliser tostring
    //Option 1: Utiliser ma propre methode , qui peut avoir etudiant comme parametre
    //Option 2: Override la methode qui est reside deja dans bibliotheque java
    //j'utilise option 2

    @Override
    public String toString(){
      return    "CIN:" + getCIN() +
                "\nNom:" + nom +
                "\nPrenom:" + prenom +
                "\nEmail:" + email +
                "\nTelephone:"+ tel;
    }


    //METHODE AFFICHER ETUDIANT (en utilisant methode toString())
    public static void aff_etudiant(Etudiant e){

      for(Etudiant et: ListeEtudiants){
          if(et.getCIN().equals(e.getCIN())){
              System.out.println(et.toString());
              return;
          }
      }
        System.out.println("Etudiant introuvable!");
    }






































   }
