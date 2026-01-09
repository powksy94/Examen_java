package Examen;

// Class Villain 

public class Villain extends Personnage{

    public Villain(String name, int hp, int atk) {
        super(name, hp, atk);
    }

    // System of damage from Villain to Superhero
    @Override
    public void attack(Personnage p) {
        if (this.isKO()) {
            System.out.println(getName() + " est KO et ne peut plus attaquer .");
            return;
        }

        int degats = getAtk();

        if (p instanceof SuperHero) {
            degats = (int) (degats * 1.2);
        }

        p.setHp(p.getHp() - degats);
        System.out.println(getName() + " attaque " + p.getName() + " et inflige " + degats + " dégâts. ");

        if (p.isKO()) {
            System.out.println(p.getName() + " est KO .");
        }
    }
    
}
