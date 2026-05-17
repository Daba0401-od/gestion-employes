package presentation;

import dao.Database;
import domaine.*;
import metier.Calcul;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Vue {

    public static void main(String[] args) {

        Database bd = new Database();
        Calcul cl = new Calcul(bd);
        Scanner sc = new Scanner(System.in);

        int choix = 0;

        do {

            try {

                System.out.println("\n====== MENU ======");
                System.out.println("1. Ajouter un Commercial");
                System.out.println("2. Ajouter un Technicien");
                System.out.println("3. Lister les employés");
                System.out.println("4. Lister les commerciaux");
                System.out.println("5. Lister les techniciens");
                System.out.println("6. Lister tous les salaires");
                System.out.println("7. Lister les salaires des commerciaux");
                System.out.println("8. Lister les salaires des techniciens");
                System.out.println("9. Statistiques");
                System.out.println("10. Sortie");
                System.out.print("Votre choix : ");

                choix = sc.nextInt();
                sc.nextLine();

                switch (choix) {

                    case 1:

                        try {

                            System.out.print("Code : ");
                            String code = sc.nextLine();

                            System.out.print("Nom : ");
                            String nom = sc.nextLine();

                            System.out.print("Prénom : ");
                            String prenom = sc.nextLine();

                            System.out.print("Salaire de base : ");
                            double salBase = sc.nextDouble();

                            if (salBase < 0)
                                throw new IllegalArgumentException("Salaire invalide");

                            System.out.print("Chiffre d'affaires : ");
                            double chiffreAffaires = sc.nextDouble();

                            if (chiffreAffaires < 0)
                                throw new IllegalArgumentException("Chiffre d'affaires invalide");

                            System.out.print("Taux : ");
                            double taux = sc.nextDouble();

                            if (taux < 0)
                                throw new IllegalArgumentException("Taux invalide");

                            sc.nextLine();

                            Commercial c = new Commercial(
                                    code,
                                    nom,
                                    prenom,
                                    salBase,
                                    chiffreAffaires,
                                    taux
                            );

                            bd.ajouterCommercial(c);

                            System.out.println("Commercial ajouté avec succès.");

                        } catch (InputMismatchException e) {

                            System.out.println("Erreur : veuillez entrer une valeur numérique valide.");
                            sc.nextLine();

                        } catch (IllegalArgumentException e) {

                            System.out.println("Erreur : " + e.getMessage());

                        }

                        break;

                    case 2:

                        try {

                            System.out.print("Code : ");
                            String code = sc.nextLine();

                            System.out.print("Nom : ");
                            String nom = sc.nextLine();

                            System.out.print("Prénom : ");
                            String prenom = sc.nextLine();

                            System.out.print("Salaire de base : ");
                            double salBase = sc.nextDouble();

                            System.out.print("Nombre d'unités : ");
                            int nombreUnites = sc.nextInt();

                            System.out.print("Taux unité : ");
                            int tauxUnite = sc.nextInt();

                            sc.nextLine();

                            if (salBase < 0 || nombreUnites < 0 || tauxUnite < 0) {
                                throw new IllegalArgumentException("Valeurs négatives interdites");
                            }

                            Technicien t = new Technicien(
                                    code,
                                    nom,
                                    prenom,
                                    salBase,
                                    nombreUnites,
                                    tauxUnite
                            );

                            bd.ajouterTechnicien(t);

                            System.out.println("Technicien ajouté avec succès.");

                        } catch (InputMismatchException e) {

                            System.out.println("Erreur : saisie numérique invalide.");
                            sc.nextLine();

                        } catch (IllegalArgumentException e) {

                            System.out.println("Erreur : " + e.getMessage());

                        }

                        break;

                    case 3:
                        bd.afficherEmployes();
                        break;

                    case 4:
                        bd.afficherCommerciaux();
                        break;

                    case 5:
                        bd.afficherTechniciens();
                        break;

                    case 6:
                        bd.afficherNets();
                        break;

                    case 7:
                        bd.afficherNetsCommerciaux();
                        break;

                    case 8:
                        bd.afficherNetsTechniciens();
                        break;

                    case 9:
                        cl.statistiques();
                        break;

                    case 10:
                        System.out.println("Fermeture...");
                        break;

                    default:
                        System.out.println("Choix invalide.");

                }

            } catch (InputMismatchException e) {

                System.out.println("Veuillez entrer un nombre valide pour le menu.");
                sc.nextLine();

            }

        } while (choix != 10);

        System.out.println("Fin d'exécution");
        sc.close();
    }
}