
package gestionstg;

public class Encadrant {  
     private static  int c=0;
    private int idEncadrant;  
    private String nom;  
    private String prenom;  
    private String email;  
    private String telephone;  

    public Encadrant(int idEncadrant, String nom, String prenom, String email, String telephone) {  
        this.idEncadrant = ++c;  
        this.nom = nom;  
        this.prenom = prenom;  
        this.email = email;  
        this.telephone = telephone;  
    }  
     public Encadrant(int idEncadrant) {  
        this.idEncadrant = ++c;  
        
    }  

    Encadrant() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public int getIdEncadrant() {  
        return idEncadrant;  
    }  

    public void setIdEncadrant(int idEncadrant) {  
        this.idEncadrant = idEncadrant;  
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

    public String getEmail() {  
        return email;  
    }  

    public void setEmail(String email) {  
        this.email = email;  
    }  

    public String getTelephone() {  
        return telephone;  
    }  

    public void setTelephone(String telephone) {  
        this.telephone = telephone;  
    }  

    public void attribuerStage() {  
        // Code pour attribuer un stage  
    }  
}  
