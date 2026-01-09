package Hospital;

public class Doctor extends ProfessionalHeal {

    public Doctor(int numberId, String name, String lastname, String speciality) {
        super(numberId, name, lastname, speciality); 
        
    }

    boolean hospitalisationAuthorized;

    @Override
    public void afficherType() {
        System.out.println("Medecin");
    }
    
    public void prescrireTraitement(String traitement) {
        System.out.println("Le traitement \n " + traitement + " a été prescrit");
    }

   
   

    
    
}
