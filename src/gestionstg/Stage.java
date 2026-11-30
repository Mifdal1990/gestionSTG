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
public class Stage {  
    private int idStage;  
    private Date dateDebut;  
    private Date dateFin;  

    public Stage(int idStage, Date dateDebut, Date dateFin) {  
        this.idStage = idStage;  
        this.dateDebut = dateDebut;  
        this.dateFin = dateFin;  
    }  

    public int getIdStage() {  
        return idStage;  
    }  

    public void setIdStage(int idStage) {  
        this.idStage = idStage;  
    }  

    public Date getDateDebut() {  
        return dateDebut;  
    }  

    public void setDateDebut(Date dateDebut) {  
        this.dateDebut = dateDebut;  
    }  

    public Date getDateFin() {  
        return dateFin;  
    }  

    public void setDateFin(Date dateFin) {  
        this.dateFin = dateFin;  
    }  

    public long calculerDuree() {  
        long diff = this.dateFin.getTime() - this.dateDebut.getTime();  
        return diff / (1000 * 60 * 60 * 24); // retourne la durée en jours  
    }  
}  