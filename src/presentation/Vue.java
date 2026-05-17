package presentation;

import dao.Database;
import domaine.Commercial;
import domaine.Technicien;
import metier.Calcul;

import java.util.Scanner;

public class Vue {

    //Cette classe sert à communiquer avec l’utilisateur
    //methode main utilise uniquement dans la vue

    public static void main(String[] args) {

        //scanner permet de lire les donnees saisis au clavier
        Scanner sc = new Scanner(System.in);

        //bd est un objet de type Database,il contient la liste des employés.
        Database bd = new Database();

        //cal sert à faire les statistiques.On lui envoie bd pour qu’il puisse accéder aux employés.
        Calcul cal = new Calcul(bd);

        int choix;

        do {

            //affichons le menu
            System.out.println("1-Ajouter Commercial");
            System.out.println("2-Ajouter Technicien");
            System.out.println("3-Lister Employes");
            System.out.println("4-Lister Commerciaux");
            System.out.println("5-Lister Techniciens");
            System.out.println("6-Statistiques");
            System.out.println("7-Quitter");

            choix = sc.nextInt();

            switch (choix) {

                case 1:

                    //1.Ajouter Commercial symbolise par c
                    System.out.println("Code");
                    String codec = sc.next();

                    System.out.println("Nom");
                    String nomc = sc.next();

                    System.out.println("Prenom");
                    String prenomc = sc.next();

                    System.out.println("Salaire base");
                    double salc = sc.nextDouble();

                    System.out.println("Chiffre affaire");
                    double ca = sc.nextDouble();

                    System.out.println("Taux");
                    double taux = sc.nextDouble();

                    Commercial c = new Commercial(codec, nomc, prenomc, salc, ca, taux);

                    //On ajoute le commercial dans la base de données.
                    bd.AjouterCommercial(c);

                    break;

                case 2:

                    //2-Ajouter Technicien
                    System.out.println("Code");
                    String codet = sc.next();

                    System.out.println("Nom");
                    String nomt = sc.next();

                    System.out.println("Prenom");
                    String prenomt = sc.next();

                    System.out.println("Salaire base");
                    double salt = sc.nextDouble();

                    System.out.println("Nombre unites");
                    int nb = sc.nextInt();

                    System.out.println("Taux unite");
                    int tu = sc.nextInt();

                    Technicien t = new Technicien(codet, nomt, prenomt, salt, nb, tu);

                    //On ajoute le Technicien dans la base de données.
                    bd.AjouterTechnicien(t);

                    break;

                case 3:

                    //3-Lister Employes

                    //affiche les informations des employes
                    bd.afficherEmploye();

                    //Affiche salaire net des employes
                    bd.afficherNetEmploye();

                    break;

                case 4:

                    //4-Lister Commerciaux

                    //Affiche les commerciaux et leurs salaires.
                    bd.afficherNetCommercial();

                    break;

                case 5:

                    //5-Lister Techniciens en utilsant l objet bd de la classe Database

                    //Affiche les Techniciens et leurs salaires.
                    bd.afficherNetTechnicien();

                    break;

                case 6:

                    //6-Statistiques

                    //Appelle la méthode statistiques de la classe Calcul.
                    cal.statistiques();

                    break;

                case 7:

                    //7-Quitter
                    System.out.println("Fin programme");

                    break;

                default:

                    System.out.println("Choix invalide !");
            }

            //tant que le choix est different de 7 le menu recommence
        } while (choix != 7);

    }
}