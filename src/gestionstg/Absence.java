/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionstg;

import java.util.Date;


public class Absence {  
     private static  int c=0;
    private int idAbsence;  
    private Date dateAbsence;  
    private String motif;  

    public Absence( Date dateAbsence, String motif) {  
        this.idAbsence = ++c;  
        this.dateAbsence = dateAbsence;  
        this.motif = motif;  
    }  
     public Absence( ) {  
        this.idAbsence = ++c;  
       
    }  
   
    Absence(String formattedDate, String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
   

    public int getIdAbsence() {  
        return idAbsence;  
    }  

    public void setIdAbsence(int idAbsence) {  
        this.idAbsence = idAbsence;  
    }  

    public Date getDateAbsence() {  
        return dateAbsence;  
    }  

    public void setDateAbsence(Date dateAbsence) {  
        this.dateAbsence = dateAbsence;  
    }  

    public String getMotif() {  
        return motif;  
    }  

    public void setMotif(String motif) {  
        this.motif = motif;  
    }  

    public void ajouterAbsence() {  
        // Code pour ajouter une absence  
    } 
}
