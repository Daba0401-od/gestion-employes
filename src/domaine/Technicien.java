package domaine;

public class Technicien extends Employe{
    private int nombre_unite;
    private int taux_unite;

    public Technicien(String code, String nom, String prenom, double salbase, int nombre_unite, int taux_unite) {
        super(code, nom, prenom, salbase);
        this.nombre_unite = nombre_unite;
        this.taux_unite = taux_unite;
    }

    public int getNombre_unite() {
        return nombre_unite;
    }

    public void setNombre_unite(int nombre_unite) {
        this.nombre_unite = nombre_unite;
    }

    public int getTaux_unite() {
        return taux_unite;
    }

    public void setTaux_unite(int taux_unite) {
        this.taux_unite = taux_unite;
    }
    public void afficher(){
        System.out.println("code:" + getCode());
        System.out.println("nom:" + getNom());
        System.out.println("prenom:" + getPrenom());
        System.out.println("salbase:" + getSalbase());
        System.out.println("nombre_unite:" + nombre_unite);
        System.out.println("taux_unite" + taux_unite);
    }
    @Override
    public double salaire(){
        double brut=getSalbase() + nombre_unite * taux_unite;
        double impot=0.1*brut;
        double net=brut-impot;
        System.out.println("code:"+getCode());
        System.out.println("brut:"+brut);
        System.out.println("impot:"+impot);
        System.out.println("net:"+net);
        return net;
    }
}
