package Examen;

// Class Personnage

public class Personnage {
    
   private String name;
    private int hp;
    private int atk;

    public Personnage (String name, int hp, int atk) {
        this.name = name;
        this.hp = hp;
        this.atk = atk;
    }

    public boolean isKO() {
        return this.hp <= 0;
    }

    // Global system of damage

    public void attack(Personnage p) {
        if (this.isKO()) {
            System.out.println(this.name + "est KO et ne peut plus attaquer .");
        } else {
            p.takeDamage(this.atk);
            System.out.println(this.name + " attaque" + p.name + " et inflige " + this.atk + "dégâts.");
            if (p.isKO()) {
                System.out.println(p.name + "est KO .");
            }

        }
    }


    public void takeDamage(int dmg) {
        this.hp -= dmg;
    }

    @Override
    public String toString() {
        return "Name: " + this.name + " | HP: " + this.hp + " | ATK: " + this.atk;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getAtk() {
        return atk;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }
}


