/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionstg;

/**
 *
 * @author ASUS
 */
import java.util.Date;  

public class Stagiaires {  
    private int idStagiaire;  
    String nom;  
    String prenom;  
    private Date dateNaissance;  
    private String adresse;  
    private String email;  

    public Stagiaires(int idStagiaire, String nom, String prenom, Date dateNaissance, String adresse, String email) {  
        this.idStagiaire = idStagiaire;  
        this.nom = nom;  
        this.prenom = prenom;  
        this.dateNaissance = dateNaissance;  
        this.adresse = adresse;  
        this.email = email;  
    }  

    Stagiaires() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public int getIdStagiaire() {  
        return idStagiaire;  
    }  

    public void setIdStagiaire(int idStagiaire) {  
        this.idStagiaire = idStagiaire;  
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

    public Date getDateNaissance() {  
        return dateNaissance;  
    }  

    public void setDateNaissance(Date dateNaissance) {  
        this.dateNaissance = dateNaissance;  
    }  

    public String getAdresse() {  
        return adresse;  
    }  

    public void setAdresse(String adresse) {  
        this.adresse = adresse;  
    }  

    public String getEmail() {  
        return email;  
    }  

    public void setEmail(String email) {  
        this.email = email;  
    }  

    public void inscrireStage() {  
        // Code pour inscrire le stagiaire à un stage  
    }  

    public void suivrePresence() {  
        // Code pour suivre la présence du stagiaire  
    } 
} 