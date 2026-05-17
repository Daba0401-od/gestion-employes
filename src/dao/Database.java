package dao;

import domaine.Commercial;
import domaine.Employe;
import domaine.Technicien;

import java.util.ArrayList;

public class Database {
// creation d'une liste
    private ArrayList<Employe> liste = new ArrayList<>();

    public void AjouterCommercial(Commercial commercial) {
        liste.add(commercial);// permet d'ajouter employe a la liste
    }

    public void AjouterTechnicien(Technicien technicien) {
        liste.add(technicien);// permet d'ajouter technicien a la liste
    }

    public void afficherEmploye() {
//parcourir la liste
        for (Employe x : liste) {

            System.out.println("---------------------");
            x.afficher();
        }

        System.out.println("---------------------");
    }

    public void afficherTechnicien() {

        for (Employe x : liste) {
// instanceof  permet de filtrer car on a plusieur methode afficher
            if (x instanceof Technicien) {

                System.out.println("---------------------");

                Technicien t = (Technicien) x;

                t.afficher();
                t.salaire();
            }
        }

        System.out.println("---------------------");
    }

    public void afficherNetEmploye() {

        for (Employe x : liste) {

            System.out.println("---------------------");
            x.salaire();
        }

        System.out.println("---------------------");
    }

    public void afficherNetCommercial() {

        for (Employe x : liste) {

            if (x instanceof Commercial) {

                System.out.println("---------------------");

                Commercial c = (Commercial) x;
                c.salaire();
            }
        }

        System.out.println("---------------------");
    }

    public void afficherNetTechnicien() {

        for (Employe x : liste) {

            if (x instanceof Technicien) {

                System.out.println("---------------------");

                Technicien t = (Technicien) x;
                t.salaire();
            }
        }

        System.out.println("---------------------");
    }

    public ArrayList<Employe> obtenirListe() {
        return liste;
    }
}