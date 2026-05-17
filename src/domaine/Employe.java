package domaine;



// classe de base
public abstract class Employe
{
    private String code;
    private String nom;
    private String prenom;
    private double salBase;

    public Employe(String code, String nom, String prenom, double sal) {
        this.code = code;
        this.nom = nom;
        this.prenom = prenom;
        salBase = sal;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }


    public void setSalBase (double sal)
    {
        salBase = sal;
    }

    public double getSalBase ()
    {
        return salBase;
    }


    public abstract void afficher();

    public abstract double salaire();
}
