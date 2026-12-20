
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     CHARACTER MANAGER TP3");
        System.out.println("================================");

        // Membuat tiga karakter
        Character hero1 = new Character(
            "Arjuna", CharacterType.WARRIOR
        );

        Character hero2 = new Character(
            "Merlin", CharacterType.MAGE, 5, 80
        );

        Character hero3 = new Character(
            "Athena", CharacterType.ARCHER, 3, 90
        );

        // Menampilkan karakter
        System.out.println("\n--- DATA KARAKTER ---");
        System.out.println(hero1);
        System.out.println(hero2);
        System.out.println(hero3);

        // Demonstrasi level up
        System.out.println("\n--- DEMO LEVEL UP ---");
        System.out.println("Sebelum: " + hero1);

        hero1.levelUp();

        System.out.println("Sesudah: " + hero1);

        // Demonstrasi Mini-Challenge Mana
        System.out.println("\n--- DEMO MANA ---");

        hero1.setMana(150);

        System.out.println("Mana Arjuna: " + hero1.getMana());

        // Demonstrasi isAlive
        System.out.println("\n--- DEMO IS ALIVE ---");

        System.out.println(
            "Arjuna masih hidup? " + hero1.isAlive()
        );

        hero2.setHitPoints(0);

        System.out.println(
            "Merlin masih hidup? " + hero2.isAlive()
        );

        // Demonstrasi validasi mana
        System.out.println("\n--- DEMO VALIDASI MANA ---");

        try {
            hero1.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nProgram selesai.");
    }
}
