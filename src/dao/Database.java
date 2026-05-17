package dao;

import domaine.Commercial;
import domaine.Employe;
import domaine.Technicien;
import java.util.ArrayList;

public class Database
{
    // liste  polymorphe
    private ArrayList<Employe> liste = new ArrayList<Employe>();

    public void ajouterCommercial(Commercial com)
    {
        liste.add(com);
    }

    public void ajouterTechnicien(Technicien tech)
    {
        liste.add(tech);
    }

    public void afficherEmployes()
    {
        System.out.println("-------------- Début  --------------");
        for (Employe e : liste)

        {
            System.out.println("----------------------------");
            e.afficher();
            System.out.println("----------------------------");
        }
        System.out.println("--------------- Fin  -------------");
    }

    public void afficherTechniciens()
    {
        System.out.println("-------------- Début  --------------");
        for (Employe e : liste)
        {

            if (e instanceof Technicien)
            {
                System.out.println("----------------------------");

                Technicien t = (Technicien) e;
                t.afficher();

                System.out.println("----------------------------");
            }
        }
        System.out.println("--------------- Fin  -------------");
    }

    public void afficherCommerciaux()
    {
        System.out.println("-------------- Début  --------------");
        for (Employe e : liste)
        {

            if (e instanceof Commercial)
            {
                System.out.println("-----------------------");
                Commercial c = (Commercial) e;
                e.afficher();
                System.out.println("----------------------------");
            }
        }
        System.out.println("--------------- Fin  -------------");
    }

    public void afficherNets()
    {
        System.out.println("-------------- Début  --------------");
        for (Employe e : liste)
        {
            System.out.println("---------------------------------");
            e.salaire();
            System.out.println("----------------------------");
        }
        System.out.println("--------------- Fin  -------------");
    }

    public void afficherNetsCommerciaux()
    {
        System.out.println("-------------- Début  --------------");

        for (Employe e : liste)
        {
            if (e instanceof Commercial)
            {
                System.out.println("---------------------------------");
                Commercial c =(Commercial)e;
                e.salaire();
                System.out.println("----------------------------");

            }

        }
        System.out.println("--------------- Fin  -------------");
    }

    public void afficherNetsTechniciens()
    {
        System.out.println("-------------- Début  --------------");

        for (Employe e : liste)
        {
            if (e instanceof Technicien)
            {
                System.out.println("---------------------------------");
                Technicien t = ( Technicien ) e;
                t.salaire();
                System.out.println("----------------------------");

            }
            System.out.println("--------------- Fin  -------------");
        }



    }

    public ArrayList<Employe> obtenirListe()
    {
        return liste;
    }

}
