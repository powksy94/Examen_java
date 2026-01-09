package Examen;

public class Main {
    
    public static void main(String[] args) {
        // create Characters
        SuperHero hero = new SuperHero("Superman", 100, 20);
        Villain villain = new Villain("Ultron", 130, 18);
        Antihero antihero = new Antihero("Deadpool", 120, 22);

        System.out.println("======== ETAT INITIAL ========");
        System.out.println(hero);
        System.out.println(villain);
        System.out.println(antihero);
        System.out.println();

        int round = 1;
        
        // Fight loop

        while (!hero.isKO() && !villain.isKO() && !antihero.isKO()) {

            System.out.println("======== ROUND " + round + " ========");
            
            // Superhero attacks Villain
            System.out.println("\nAvant attaque :");
            System.out.println(hero);
            System.out.println(villain);

            hero.attack(villain);

            System.out.println("Après attaque :");
            System.out.println(hero);
            System.out.println(villain);

            if (villain.isKO()) break;

            // Villain attacks Antihero
            System.out.println("\nAvant attaque :");
            System.out.println(villain);
            System.out.println(antihero);

            villain.attack(antihero);

            System.out.println("Après attaque :");
            System.out.println(villain);
            System.out.println(antihero);

            if (antihero.isKO()) break;

            // Antihero attacks Superhero
            System.out.println("\nAvant attaque :");
            System.out.println(antihero);
            System.out.println(hero);

            antihero.attack(hero);

            System.out.println("Après attaque :");
            System.out.println(antihero);
            System.out.println(hero);

            if (hero.isKO()) break;

            round++;
            System.out.println();
        }

        // End Fighting
        System.out.println("\n======== FIN DU COMBAT ========");
        if (hero.isKO()) {
            System.out.println(hero.getName() + " est KO .");
        }
        if (villain.isKO()) {
            System.out.println(villain.getName() + " est KO .");
        }
        if (antihero.isKO()) {
            System.out.println(antihero.getName() + " est KO .");
        }
    }
    
}
