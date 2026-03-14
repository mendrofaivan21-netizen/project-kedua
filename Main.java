public class Main {
    public static void main(String[] args) {

        Hero hero1 = new Hero();
        hero1.name = "lisaifung";
        hero1.level = 5;
        hero1.hp = 150;

        hero1.showProfile();
        hero1.attack();

        Weapon pedangSakti = new Weapon();
        pedangSakti.name = "pedang api";
        pedangSakti.damage = 150;

        pedangSakti.showWeapon();
    }
}