
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("     CHARACTER MANAGER TP5 - AP6");
        System.out.println("======================================");

        // =====================================
        // BAGIAN 1: MEMBUAT KARAKTER
        // =====================================

        Character hero1 = new Character(
                "Arjuna", CharacterType.WARRIOR
        );

        Character hero2 = new Character(
                "Merlin", CharacterType.MAGE, 5, 80
        );

        Character hero3 = new Character(
                "Athena", CharacterType.ARCHER, 3
        );

        Character hero4 = new Character(
                "Raven", CharacterType.MAGE
        );

        hero4.setMana(200);

        System.out.println("\n--- DATA KARAKTER ---");
        System.out.println(hero1);
        System.out.println(hero2);
        System.out.println(hero3);
        System.out.println(hero4);

        // =====================================
        // BAGIAN 2: DEMO TP3
        // =====================================

        System.out.println("\n--- DEMO LEVEL UP ---");

        System.out.println("Sebelum: " + hero1);

        hero1.levelUp();

        System.out.println("Sesudah: " + hero1);

        System.out.println("\n--- DEMO MANA DAN IS ALIVE ---");

        System.out.println("Mana Raven: " + hero4.getMana());
        System.out.println("Raven masih hidup? " + hero4.isAlive());

        try {
            hero4.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Validasi mana: " + e.getMessage());
        }

        // =====================================
        // BAGIAN 3: CHARACTER MANAGER
        // =====================================

        CharacterManager manager = new CharacterManager();

        System.out.println("\n--- DEMO ADD CHARACTER ---");

        manager.addCharacter(hero1);
        manager.addCharacter(hero2);
        manager.addCharacter(hero3);
        manager.addCharacter(hero4);

        // =====================================
        // BAGIAN 4: DEMO DUPLICATE
        // =====================================

        System.out.println("\n--- DEMO DUPLICATE CHARACTER ---");

        Character duplicate = new Character(
                "Arjuna", CharacterType.MAGE, 10
        );

        System.out.println(
                "Apakah nama Arjuna sama? " + hero1.equals(duplicate)
        );

        manager.addCharacter(duplicate);

        // =====================================
        // BAGIAN 5: FIND BY NAME
        // =====================================

        System.out.println("\n--- DEMO FIND BY NAME ---");

        Character found = manager.findByName("Merlin");

        if (found != null) {
            System.out.println("Karakter ditemukan: " + found);
        } else {
            System.out.println("Karakter tidak ditemukan.");
        }

        // =====================================
        // BAGIAN 6: TOTAL DAN AVERAGE
        // =====================================

        System.out.println("\n--- DEMO ANALYTICS ---");

        System.out.println(
                "Total karakter: " + manager.getTotalCharacters()
        );

        System.out.println(
                "Rata-rata level: " + manager.getAverageLevel()
        );

        // =====================================
        // BAGIAN 7: FIND BY TYPE
        // =====================================

        System.out.println("\n--- DEMO FIND BY TYPE ---");

        ArrayList<Character> mageList =
                manager.findByType(CharacterType.MAGE);

        System.out.println("Daftar karakter MAGE:");

        for (Character c : mageList) {
            System.out.println(c);
        }

        // =====================================
        // BAGIAN 8: CUSTOM FEATURE
        // =====================================

        System.out.println("\n--- CUSTOM FEATURE: FIND STRONGEST ---");

        Character strongest = manager.findStrongest();

        if (strongest != null) {
            System.out.println("Karakter terkuat: " + strongest.getName());
            System.out.println(
                    "Attack Power: " + strongest.getAttackPower()
            );
        }

        // =====================================
        // BAGIAN 9: GET ALL CHARACTERS COPY
        // =====================================

        System.out.println("\n--- DEMO GET ALL CHARACTERS ---");

        ArrayList<Character> copiedList = manager.getAllCharacters();

        System.out.println("Jumlah data salinan: " + copiedList.size());

        copiedList.clear();

        System.out.println(
                "Jumlah data asli setelah salinan dihapus: "
                        + manager.getTotalCharacters()
        );

        // =====================================
        // BAGIAN 10: STATIC VARIABLE
        // =====================================

        System.out.println("\n--- DEMO STATIC VARIABLE ---");

        System.out.println(
                "Total objek Character dibuat: "
                        + Character.getTotalCharacterCreated()
        );

        // =====================================
        // BAGIAN 11: REFERENCE DAN OBJECT
        // =====================================

        System.out.println("\n--- DEMO REFERENCE DAN OBJECT ---");

        Character a = new Character(
                "Bima", CharacterType.WARRIOR, 2
        );

        Character b = a;

        b.setLevel(8);

        System.out.println("Level a: " + a.getLevel());
        System.out.println("Level b: " + b.getLevel());
        System.out.println("Apakah a == b? " + (a == b));

        Character independent = new Character(a);

        independent.setLevel(3);

        System.out.println(
                "Level a setelah membuat salinan independen: "
                        + a.getLevel()
        );

        System.out.println(
                "Level independent: " + independent.getLevel()
        );

        // =====================================
        // BAGIAN 12: REMOVE CHARACTER
        // =====================================

        System.out.println("\n--- DEMO REMOVE CHARACTER ---");

        manager.removeCharacter("Raven");

        System.out.println(
                "Total setelah penghapusan: "
                        + manager.getTotalCharacters()
        );

        // =====================================
        // BAGIAN 13: EMPTY LIST
        // =====================================

        System.out.println("\n--- DEMO EMPTY LIST ---");

        CharacterManager emptyManager = new CharacterManager();

        System.out.println(
                "Rata-rata level daftar kosong: "
                        + emptyManager.getAverageLevel()
        );

        System.out.println(
                "Karakter terkuat daftar kosong: "
                        + emptyManager.findStrongest()
        );

        System.out.println("\n======================================");
        System.out.println("       PROGRAM SELESAI");
        System.out.println("======================================");
    }
}
