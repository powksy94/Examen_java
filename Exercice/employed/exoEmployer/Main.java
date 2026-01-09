package exoEmployer;

import exoEmployer.model.Commercial;
import exoEmployer.model.Employer;
import exoEmployer.model.Responsable;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Employer e1 = new Employer("e1","m1", 100);
        Employer e2 = new Employer("e2","m2", 100);
        Employer e3 = new Employer("e3","m3", 110);

        List<Employer> list = new ArrayList<>();
        list.add(e2);
        list.add(e3);
        Responsable r1 = new Responsable("r1","mr1", 140,list );

        Commercial c1 = new Commercial("c1","mc1", 90, 20);

        List<Employer> employerList = new ArrayList<>();
        employerList.add(e1);
        employerList.add(e2);
        employerList.add(e3);
        employerList.add(r1);
        employerList.add(c1);

        float salaireTotal = 0;
        for (Employer employer : employerList){
            salaireTotal += employer.salaire();
        }

        System.out.println("salaire total :" + salaireTotal);
    }
}
