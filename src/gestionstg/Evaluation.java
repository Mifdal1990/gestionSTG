/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionstg;

import java.util.Date;  

public class Evaluation {  
    private int idEvaluation;  
    private Date dateEvaluation;  
    private int note;  
    private String commentaire;  

    public Evaluation(int idEvaluation, Date dateEvaluation, int note, String commentaire) {  
        this.idEvaluation = idEvaluation;  
        this.dateEvaluation = dateEvaluation;  
        this.note = note;  
        this.commentaire = commentaire;  
    }  

    public int getIdEvaluation() {  
        return idEvaluation;  
    }  

    public void setIdEvaluation(int idEvaluation) {  
        this.idEvaluation = idEvaluation;  
    }  

    public Date getDateEvaluation() {  
        return dateEvaluation;  
    }  

    public void setDateEvaluation(Date dateEvaluation) {  
        this.dateEvaluation = dateEvaluation;  
    }  

    public int getNote() {  
        return note;  
    }  

    public void setNote(int note) {  
        this.note = note;  
    }  

    public String getCommentaire() {  
        return commentaire;  
    }  

    public void setCommentaire(String commentaire) {  
        this.commentaire = commentaire;  
    }  

    public void enregistrerEvaluation() {  
        // Code pour enregistrer l'évaluation  
    }  
} 
