package Hospital;

public class Pharmacist extends ProfessionalHeal {

    public Pharmacist(int numberId, String name, String lastname, String speciality, int licenceNumber) {
        super(numberId, name, lastname, speciality);
        this.licenceNumber = licenceNumber;

    }

    int licenceNumber;

    @Override
    public void afficherType() {
        System.out.println("Pharrmacien");
    }

    public void delivredMedicament(String medicament) {
        System.out.println("Le medicament \n" + medicament + "a été délivré");
    }
    
}
