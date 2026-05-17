package domaine;

public   class Commercial extends Employe {

    private double chiffre_Aiffaire;
    private double taux;

    public Commercial(String code, String nom, String prenom, double salbase, double chiffre_Aiffaire, double taux) {
        super(code, nom, prenom, salbase);
        this.chiffre_Aiffaire = chiffre_Aiffaire;
        this.taux = taux;
    }


        public double getChiffre_Aiffaire () {
            return chiffre_Aiffaire;
        }

        public void setChiffre_Aiffaire ( double chiffre_Aiffaire){
            this.chiffre_Aiffaire = chiffre_Aiffaire;
        }

        public double getTaux () {
            return taux;
        }
        public void setTaux ( double taux){
            this.taux = taux;
        }
        public void afficher () {
            System.out.println("code:" + getCode());
            System.out.println("nom:" + getNom());
            System.out.println("prenom:" + getPrenom());
            System.out.println("salbase:" + getSalbase());
            System.out.println("chiffre_Affaire:" + chiffre_Aiffaire);
            System.out.println("taux" + taux);
        }
      @Override
        public double salaire () {
          //getSalbase()  car salbase c un attribut prive
            double brut=getSalbase() + taux * chiffre_Aiffaire;
            double impot=0.1 * brut;
            double net= brut - impot;
            System.out.println("code"+getCode());
            System.out.println("brut"+brut);
            System.out.println("impot"+impot);
            System.out.println("net"+net);
            return net;
        }

    }
