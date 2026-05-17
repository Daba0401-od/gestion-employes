package metier;
import dao.Database;
import domaine.Commercial;
import domaine.Employe;
import domaine.Technicien;
import java.util.ArrayList;
public class Calcul {
    //class calcul sert à faire les calculs statistiques.
    private Database bd;

    public Calcul(Database bd) {
        this.bd = bd;
    }
    public void statistiques() {
        // Recuperation de la liste
        ArrayList<Employe> liste = bd.obtenirListe();

        int nbCommercial = 0;
        int nbTechnicien = 0;

        double sommeCommercial = 0;
        double sommeTechnicien = 0;
//Parcourt tous les employés un par un
        for (Employe x : liste) {
//Vérifie si x est un commercial
            if (x instanceof Commercial) {

                nbCommercial++;

                Commercial c = (Commercial) x;//Transforme x en objet Commercial.
                sommeCommercial += c.salaire();//Ajoute le salaire du commercial à la somme.

            }
  //Vérifie si l’employé est un technicien.
            if (x instanceof Technicien) {

                nbTechnicien++;

                Technicien t = (Technicien) x;//Transforme x en objet Technicien.
                sommeTechnicien += t.salaire();
            }
        }

        int total = nbCommercial + nbTechnicien;

        double pourcentageCommercial = 0;
        double pourcentageTechnicien = 0;

        double moyenneCommercial = 0;
        double moyenneTechnicien = 0;

        if (total != 0) {

            pourcentageCommercial = (double) nbCommercial * 100 / total;

            pourcentageTechnicien = (double) nbTechnicien * 100 / total;
        }

        if (nbCommercial != 0) {

            moyenneCommercial = sommeCommercial / nbCommercial;
        }

        if (nbTechnicien != 0) {

            moyenneTechnicien = sommeTechnicien / nbTechnicien;
        }

        System.out.println("Nombre commerciaux : " + nbCommercial);
        System.out.println("Nombre techniciens : " + nbTechnicien);

        System.out.println("Pourcentage commerciaux : " + pourcentageCommercial + "%");

        System.out.println("Pourcentage techniciens : " + pourcentageTechnicien + "%");

        System.out.println("Somme salaires commerciaux : " + sommeCommercial);

        System.out.println("Somme salaires techniciens : " + sommeTechnicien);

        System.out.println("Moyenne commerciaux : " + moyenneCommercial);

        System.out.println("Moyenne techniciens : " + moyenneTechnicien);
    }
}