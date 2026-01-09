package Hospital;

public abstract class ProfessionalHeal {
    int numberId;
    String name;
    String lastname;
    String speciality;

    public ProfessionalHeal ( int numberId, String name, String lastname, String speciality) {
        this.numberId = numberId;
        this.name = name;
        this.lastname = lastname;
        this.speciality = speciality;
    }

    public abstract void afficherType();

    public void afficherDetails() {
        System.out.println("Numero d'identification: " + numberId);
        System.out.println("prénom: " + name);
        System.out.println("Nom: " + lastname);
        System.out.println("specialité: " + speciality);
        
    }
    
}
