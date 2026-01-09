package Examen;

// Class Superhero

public class SuperHero extends Personnage {


    public SuperHero(String name, int hp, int atk) {
        super(name, hp, atk);
    }

    // System of damage from Superhero to Villain

    @Override
    public void attack(Personnage p) {
        if (this.isKO()) {
            System.out.println(getName() + " est KO et ne peux plus attaquer .");
            return;
        }

        int degats = getAtk();
    
        if (p instanceof Villain) {
            degats =(int) (degats * 0.8);
        }

        p.setHp(p.getHp() - degats);
        System.out.println(getName() + " attaque " + p.getName() + " et inflige " + degats + " dégâts. ");

        if (p.isKO()) {
            System.out.println(p.getName() + " est KO .");
        }
    }
    
}
