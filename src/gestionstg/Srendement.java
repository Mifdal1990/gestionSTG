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
public class Srendement {
   
     private static int counter = 0;
    private int id_sr;
    private double objectifMensuel;
    private double rendementActuel;
    private double tauxRendement;
     

    public Srendement(String nomStagiaire, String idStagiaire, double objectifMensuel) {
        this.id_sr=++counter;
        this.objectifMensuel = objectifMensuel;
        this.rendementActuel = 0.0;
        this.tauxRendement = 0.0;
    }
    public Srendement() {
        this.id_sr=++counter;
 
    }

   public int getIdsr() {
        return id_sr;
    }

    public double getObjectifMensuel() {
        return objectifMensuel;
    }

    public double getRendementActuel() {
        return rendementActuel;
    }

    public double getTauxRendement() {
        return tauxRendement;
    }

    public void ajouterRendement(double rendement) {
        this.rendementActuel += rendement;
        calculerTauxRendement();
    }

    private void calculerTauxRendement() {
        if (objectifMensuel != 0) {
            this.tauxRendement = (rendementActuel / objectifMensuel) * 100;
        }
    }

   
}

    

