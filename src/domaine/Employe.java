package domaine;

public  abstract class  Employe {
    private String code;
    private String nom;
    private String prenom;
    private double salbase;

    public Employe(String code, String nom, String prenom, double salbase) {
        this.code = code;
        this.nom = nom;
        this.prenom = prenom;
        this.salbase = salbase;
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

    public double getSalbase() {
        return salbase;
    }

    public void setSalbase(double salbase) {
        this.salbase = salbase;
    }
    public abstract void afficher();
    public abstract double salaire();

}
