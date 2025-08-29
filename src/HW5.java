class Hero {
    private int health;
    private int damage;
    private String superAbility;

    public Hero(int health, int damage, String superAbility) {
        this.health   = health;
        this.damage = damage;
        this.superAbility =  superAbility;
    }

    public Hero(int health, int damage) {
        this.health = health;
        this.damage = damage;
        this.superAbility = "Нет";
    }



    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public String getSuperAbility() {
        return superAbility;
    }
}

class Boss {
    private int health;
    private int damage;

    private String defenceType;

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public String getDefenceType() {
        return defenceType;
    }

    public void setHealth  (int health) {
        this.health = health;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setDefenceType(String defenceType) {
        this.defenceType = defenceType;


    }
}

public class HW5 {
    public static void main(String[] args) {
        Boss boss = new Boss();
        boss.setHealth(700);
        boss.setDamage(50);
        boss.setDefenceType("Магическая защита");

        System.out.println("Информация о боссе:");
        System.out.println("Здоровье: " + boss.getHealth());
        System.out.println("Урон:  " + boss.getDamage());
        System.out.println(" Тип защиты: " + boss.getDefenceType());

        Hero[] heroes = createHeroes();

        System.out.println("\nИнформация о героях:");
        for (int i = 0; i < heroes.length; i++) {
            System.out.println("Герой " + (i+1) + ": здоровье = " + heroes[i].getHealth()
                    + ", урон = " + heroes[i].getDamage()
                    + ", cупперспособность = " + heroes[i].getSuperAbility());
        }
    }

    public static Hero[] createHeroes() {
        Hero hero1 = new Hero(250, 20, "Огненный шар");
        Hero hero2 =  new Hero(200, 25);
        Hero hero3 = new Hero(300, 15, "Лечение");

        Hero[] heroes = {hero1, hero2, hero3};
        return heroes;
    }
}
