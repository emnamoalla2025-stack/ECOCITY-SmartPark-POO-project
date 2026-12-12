
   //attributs de la classe étudiant
    public class Etudiant {
    private String CIN;
    private String nom;
    private String prenom;
    private int numetudiant;
    private String email;
    private String tel;


    //Methodes de la classe étudiant
  //Constructeur paramétré
  public void Etudiant(String nom , String prenom, int numetudiant, String email, String tel)  {
      this.setNom(nom);
      this.setPrenom(prenom);
      this.setNumetudiant(numetudiant);
      this.setTel(tel);
      this.setEmail(email);
  }
  //Constructeur non paramétré pour CIN
  public void Etudiant(){
      this.CIN= getCIN();
  }


       public String getNom() {
           return nom;
       }

       public void setNom(String nom) {
           this.nom = nom;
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



































   }
