package metier;
import domaine.*;
import dao.Database;

import java.util.ArrayList;

public class Calcul
{
    private Database bd;

    public Calcul(Database bd)
    {
        this.bd=bd;
    }

    public void statistiques()
    {
        ArrayList<Employe> liste= bd.obtenirListe();
        int cE=0, cT =0,cC=0; // compteurs pour les nb
        double somT=0,somC=0;
        for (Employe x : liste)
        {
            cE++;
            if (x instanceof Technicien)
            {
                cT++;
                somT+=x.salaire();
            }
            else
            {
                cC++;
                somC+=x.salaire();
            }
        }
        double somE= somT +somC;
        System.out.println("Nombre d'employés:"+ cE);
        System.out.println("Nombre de techniciens:"+ cT);
        System.out.println("Nombre de commerciaux:"+cC);
        System.out.println("Somme salaires Techniciens:"+somT);
        System.out.println("Somme salaires Commerciaux:"+somC);
        System.out.println("Masse salariale"+somE);

    }
}
