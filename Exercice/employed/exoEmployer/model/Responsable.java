package exoEmployer.model;

import java.util.List;

public class Responsable extends Employer{

    private List<Employer> employerList;

    public Responsable(String nom, String matricule, float indiceSalarial, List<Employer> employerList) {
        super(nom, matricule, indiceSalarial);
        this.employerList = employerList;
    }

    public void displaySub(){
        if (this.employerList == null){
            System.err.println("Aucun employer");
            return; // sortir de la fonction
        }

        for(Employer employer : this.employerList){
            System.out.println(employer);
        }
    }

    public List<Employer> getEmployerList() {
        return employerList;
    }

    public void setEmployerList(List<Employer> employerList) {
        this.employerList = employerList;
    }
}
