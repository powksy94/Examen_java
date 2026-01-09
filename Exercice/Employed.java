package Exercice;
public class Employed {
    
    private String name;
    private String job; 
    private boolean isEmployed;
    private int payScale;
    private static final int COEFFICIENT = 50;


    public Employed(String name, String job, boolean isEmployed, int payScale) {
        this.name = name;
        this.job = job;
        this.isEmployed = isEmployed;
        this.payScale = payScale;

    }

    public int calculateSalary() {
        return payScale * COEFFICIENT;
    }

    public void showEmployed() {
        System.out.println("Nom : " + name);
        System.out.println("Poste : " + job);
        System.out.println("Employé : " + (isEmployed ? "Oui" : "Nom"));
        System.out.println("Salaire : " + calculateSalary() + " €");
    }
   

}
