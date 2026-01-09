package Hospital;

public class Main {
    public static void main(String[] args) {

        Doctor medecin = new Doctor(1, "Jean","Dupont", "Cardiologie");
        Nurse infirmier = new Nurse(2, "Marie", "Durand", "Soins généraux");
        Pharmacist phamacien = new Pharmacist(3, "Paul", "Martin", "Pharmacie de Garde", 3);
        
        System.out.println(" Médecin ");
        medecin.afficherDetails();
        medecin.afficherType();
        medecin.prescrireTraitement("Antibiotiques" );

        System.out.println("\n Infirmier");
        infirmier.afficherDetails();
        infirmier.afficherType();
        infirmier.administrateMedicament("Paracétamol ");

        System.out.println("\n Pharmacien");
        phamacien.afficherDetails();
        phamacien.afficherType();
        phamacien.delivredMedicament("Ibuprophène ");
    }
}