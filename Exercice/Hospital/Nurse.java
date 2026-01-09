package Hospital;

public class Nurse extends ProfessionalHeal{

    public Nurse(int numberId, String name, String lastname, String speciality) {
        super(numberId, name, lastname, speciality);
    }

    int experience;

    @Override
    public void afficherType() {
        System.out.println("Infirmier");
    }

    public void administrateMedicament(String medicament) {
        System.out.println(" Le médiament \n" + medicament + "a eté administré");
    }
    
    
}
