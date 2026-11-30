/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionstg;

import java.util.Date;

/**
 *
 * @author ASUS
 */
public class Rapport {
    
    private static int counter = 0;
    private int idRapport;
    private String titre;
    private Date dateRapport;
    private String contenu;

    public Rapport(String titre, Date dateRapport, String contenu) {
        this.idRapport = ++counter;
        this.titre = titre;
        this.dateRapport = dateRapport;
        this.contenu = contenu;
    }
    public Rapport() {
        this.idRapport = ++counter;
        
    }

    public int getIdRapport() {
        return idRapport;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public Date getDateRapport() {
        return dateRapport;
    }

    public void setDateRapport(Date dateRapport) {
        this.dateRapport = dateRapport;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    
}
