
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     CHARACTER MANAGER TP3");
        System.out.println("================================");

        // BAGIAN A: Membuat tiga karakter
        Character hero1 = new Character(
            "Arjuna", CharacterType.WARRIOR
        );

        Character hero2 = new Character(
            "Merlin", CharacterType.MAGE, 5, 80
        );

        Character hero3 = new Character(
            "Athena", CharacterType.ARCHER, 3, 90
        );

        // Menampilkan tiga karakter
        System.out.println("\n--- DATA KARAKTER ---");
        System.out.println(hero1);
        System.out.println(hero2);
        System.out.println(hero3);

        // Demonstrasi level up
        System.out.println("\n--- DEMO LEVEL UP ---");
        System.out.println("Sebelum: " + hero1);

        hero1.levelUp();

        System.out.println("Sesudah: " + hero1);

        // BAGIAN B: Membuat karakter baru Raven
        System.out.println("\n--- DEMO MANA DAN IS ALIVE ---");

        Character hero4 = new Character(
            "Raven", CharacterType.MAGE
        );

        // Mengatur mana Raven menjadi 200
        hero4.setMana(200);

        // Menampilkan informasi Raven
        System.out.println("Karakter baru: " + hero4);
        System.out.println("Mana Raven: " + hero4.getMana());

        // Memeriksa status kehidupan Raven
        System.out.println(
            "Raven masih hidup? " + hero4.isAlive()
        );

        // Demonstrasi validasi mana negatif
        System.out.println("\n--- DEMO VALIDASI MANA ---");

        try {
            hero4.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nProgram selesai.");
    }
}
