
package com.unpri.charactermanager.model;

import java.util.ArrayList;

/**
 * CharacterManager bertugas mengelola kumpulan karakter.
 * Class ini menyediakan fitur penambahan, pencarian,
 * penghapusan, dan analisis karakter.
 *
 * @author Tisa Kiranta Br Tarigan
 */
public class CharacterManager {

    private ArrayList<Character> characterList;

    /**
     * Membuat daftar karakter kosong.
     */
    public CharacterManager() {
        characterList = new ArrayList<>();
    }

    /**
     * Menambahkan karakter ke dalam daftar.
     * Nama karakter yang sudah terdaftar akan ditolak.
     *
     * @param character karakter yang akan ditambahkan
     * @return true jika berhasil, false jika gagal
     */
    public boolean addCharacter(Character character) {

        if (character == null || character.getName() == null) {
            return false;
        }

        if (findByName(character.getName()) != null) {
            System.out.println("Karakter sudah ada!");
            return false;
        }

        characterList.add(character);

        System.out.println("Karakter " + character.getName()
                + " berhasil ditambahkan.");

        return true;
    }

    /**
     * Mencari karakter berdasarkan nama.
     *
     * @param name nama karakter yang dicari
     * @return karakter yang ditemukan atau null
     */
    public Character findByName(String name) {

        for (Character c : characterList) {
            if (c.getName() != null &&
                    c.getName().equals(name)) {
                return c;
            }
        }

        return null;
    }

    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang akan dihapus
     * @return true jika berhasil dihapus
     */
    public boolean removeCharacter(String name) {

        Character target = findByName(name);

        if (target == null) {
            System.out.println("Karakter tidak ditemukan!");
            return false;
        }

        characterList.remove(target);

        System.out.println("Karakter " + name
                + " berhasil dihapus.");

        return true;
    }

    /**
     * Menghitung jumlah karakter dalam daftar.
     *
     * @return jumlah karakter
     */
    public int getTotalCharacters() {
        return characterList.size();
    }

    /**
     * Mengembalikan salinan daftar karakter.
     * Daftar asli tidak diberikan secara langsung.
     *
     * @return salinan ArrayList karakter
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characterList);
    }

    /**
     * Menghitung rata-rata level seluruh karakter.
     *
     * @return rata-rata level atau 0 jika daftar kosong
     */
    public double getAverageLevel() {

        if (characterList.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (Character c : characterList) {
            total += c.getLevel();
        }

        return (double) total / characterList.size();
    }

    /**
     * Mencari karakter berdasarkan jenis.
     *
     * @param type jenis karakter yang dicari
     * @return daftar karakter dengan jenis yang sesuai
     */
    public ArrayList<Character> findByType(CharacterType type) {

        ArrayList<Character> result = new ArrayList<>();

        for (Character c : characterList) {
            if (c.getType() == type) {
                result.add(c);
            }
        }

        return result;
    }

    /**
     * CUSTOM FEATURE:
     * Mencari karakter dengan attackPower tertinggi.
     *
     * @return karakter terkuat atau null jika daftar kosong
     */
    public Character findStrongest() {

        if (characterList.isEmpty()) {
            return null;
        }

        Character strongest = characterList.get(0);

        for (Character c : characterList) {
            if (c.getAttackPower() >
                    strongest.getAttackPower()) {
                strongest = c;
            }
        }

        return strongest;
    }
}
