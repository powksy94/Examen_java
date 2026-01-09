package Examen;

public class Antihero extends Personnage {

    public Antihero(String name, int hp, int atk) {
        super(name, hp, atk);

    }

    @Override
    public void takeDamage(int dmg) {
        int increasedDamage = (int) (dmg * 1.1);
        super.takeDamage(increasedDamage);
    }
    
}
