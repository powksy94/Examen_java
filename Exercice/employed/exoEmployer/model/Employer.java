package exoEmployer.model;

public class Employer {
    private String nom;
    private String matricule;
    private float indiceSalarial;
    private float multiplicateurSalarial;

    public Employer(String nom, String matricule, float indiceSalarial) {
        this.nom = nom;
        this.matricule = matricule;
        this.indiceSalarial = indiceSalarial;
        this.multiplicateurSalarial = 50;
    }

    /**
     * Cette méthode permet de calculer le salaire d'un employer
     * @return salaire
     */
    public float salaire(){
        return this.indiceSalarial * this.multiplicateurSalarial;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public float getIndiceSalarial() {
        return indiceSalarial;
    }

    public void setIndiceSalarial(float indiceSalarial) {
        this.indiceSalarial = indiceSalarial;
    }

    public float getMultiplicateurSalarial() {
        return multiplicateurSalarial;
    }

    @Override
    public String toString() {
        return "Employer{" +
                "nom='" + nom + '\'' +
                ", matricule='" + matricule + '\'' +
                ", salaire=" + this.salaire() +
                '}';
    }
}
