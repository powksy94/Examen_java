package Exercice;
import java.util.ArrayList;

public class Responsable extends Employed {

   

    private ArrayList<Employed> subordinate;
    
    public Responsable(String name, String job, boolean isEmployed, int payScale) {
    super(name, job, isEmployed, payScale);
    this.subordinate = new ArrayList<>();
    
    }

}
