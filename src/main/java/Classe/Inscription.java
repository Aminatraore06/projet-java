/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classe;

/**
 *
 * @author AMINA
 */
public class Inscription {
    private String Matricule;
    private String Nom;
    private String prenom;
    private String filière;
    private String niveau;
    private int tel;

    public Inscription(String Matricule, String Nom, String prenom, String filière, String niveau, int tel) {
        this.Matricule = Matricule;
        this.Nom = Nom;
        this.prenom = prenom;
        this.filière = filière;
        this.niveau = niveau;
        this.tel = tel;
    }

    public String getMatricule() {
        return Matricule;
    }

    public void setMatricule(String Matricule) {
        this.Matricule = Matricule;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String Nom) {
        this.Nom = Nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getFilière() {
        return filière;
    }

    public void setFilière(String filière) {
        this.filière = filière;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public int getTel() {
        return tel;
    }

    public void setTel(int tel) {
        this.tel = tel;
    }
    
    
    
}
