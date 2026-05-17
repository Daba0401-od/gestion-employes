package domaine;

public class Commercial extends Employe{

    private double chiffre_affaires, taux;

    public Commercial(String code, String nom, String prenom, double sal,double ca,double t)
    {
        super(code,nom,prenom,sal);
        chiffre_affaires = ca;
        taux =t;

    }

    public double getChiffre_affaires() {
        return chiffre_affaires;
    }

    public double getTaux() {
        return taux;
    }

    public void setChiffre_affaires(double chiffre_affaires) {
        this.chiffre_affaires = chiffre_affaires;
    }

    public void setTaux(double taux) {
        this.taux = taux;
    }

    public void afficher(){

        System.out.println(" Information du commercial :" + getCode() +"\n"
                + "Code : "+getCode() +"\n"
                + "Nom : "+getNom() +"\n"
                + "Prenom : "+getPrenom() +"\n"
                + "Salaire de Base : "+ getSalBase() +"\n"
                + "Chiffre d' Affaire : "+getChiffre_affaires() +"\n"
                + "Taux : "+ getTaux() +"\n"
        );

    }


    public  double salaire(){
        double brut = getSalBase()+taux*chiffre_affaires;
        double impot = brut*0.1;
        double net = brut*0.9;
        System.out.println("Code: "+getCode());
        System.out.println("Brut: " +brut);
        System.out.println("Impot: "+impot);
        System.out.println("Net: "+net);

        return net;
    }

}
