/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classe;

/**
 *
 * @author AMINA
 */
public class Facture {
    private int idFact;
    private String mois;
    private int Solde;
    private String reliquat;
    private String Matricule;

    public Facture(int idFact, String mois, int Solde, String reliquat, String Matricule) {
        this.idFact = idFact;
        this.mois = mois;
        this.Solde = Solde;
        this.reliquat = reliquat;
        this.Matricule = Matricule;
    }

    public int getIdFact() {
        return idFact;
    }

    public void setIdFact(int idFact) {
        this.idFact = idFact;
    }

    public String getMois() {
        return mois;
    }

    public void setMois(String mois) {
        this.mois = mois;
    }

    public int getSolde() {
        return Solde;
    }

    public void setSolde(int Solde) {
        this.Solde = Solde;
    }

    public String getReliquat() {
        return reliquat;
    }

    public void setReliquat(String reliquat) {
        this.reliquat = reliquat;
    }

    public String getMatricule() {
        return Matricule;
    }

    public void setMatricule(String Matricule) {
        this.Matricule = Matricule;
    }
    
    
    
}
