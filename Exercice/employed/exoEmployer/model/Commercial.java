package exoEmployer.model;

public class Commercial extends Employer{

    private int nbrVentes;
    private float multiplicateurParVente;

    public Commercial(String nom, String matricule, float indiceSalarial, int nbrVentes) {
        super(nom, matricule, indiceSalarial);
        this.nbrVentes = nbrVentes;
        this.multiplicateurParVente = 10;
    }

    @Override
    public float salaire() {
        return (this.nbrVentes * this.multiplicateurParVente) + super.salaire();
    }
}
