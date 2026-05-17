package domaine;

public class Technicien extends Employe {


         private int nombre_unites,taux_unite;

        public Technicien (String code, String nom, String prenom, double sal,int nu,int tu)
        {
            super(code,nom,prenom,sal);
            nombre_unites= nu;
            taux_unite=tu;

        }

        public int getNombre_unites() {
            return nombre_unites;
        }

        public double getTaux_unites() {
            return taux_unite;
        }

        public void setNombre_unites(int nu) {
            nombre_unites= nu;
        }

        public void setTaux(int taux) {
            this.taux_unite = taux;
        }

        public void afficher(){

            System.out.println(" Information du commercial :" + getCode() +"\n"
                    + "Code : "+getCode() +"\n"
                    + "Nom : "+getNom()
                    + "Prenom : "+getPrenom()
                    + "Salaire de Base "+ getSalBase()
                    + "Nombre Unites "+getNombre_unites()
                    + "Taux Unites"+ getTaux_unites()
            );

        }


        public  double salaire(){
            double brut = getSalBase()+nombre_unites*taux_unite;
            double impot = brut*0.1;
            double net = brut*0.9;
            System.out.println("Code: "+getCode());
            System.out.println("Brut: " +brut);
            System.out.println("Impot: "+impot);
            System.out.println("Net: "+net);

            return net;
        }



}
