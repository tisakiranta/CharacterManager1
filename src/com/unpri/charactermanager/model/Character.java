
package com.unpri.charactermanager.model;

import java.util.Objects;

public class Character {

    // Menghitung jumlah objek Character yang pernah dibuat
    private static int totalCharacterCreated = 0;

    private int id;
    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int mana;

    // Constructor TP3
    public Character(String name, CharacterType type) {
        this(0, name, type, 1, 100, 15);
    }

    // Constructor TP3 dengan level dan HP
    public Character(String name, CharacterType type,
                     int level, int hitPoints) {
        this(0, name, type, level, hitPoints,
                10 + (level * 5));
    }

    // Constructor AP6
    public Character(String name, CharacterType type, int level) {
        this(0, name, type, level,
                100 + (level * 10),
                10 + (level * 5));
    }

    // Constructor lengkap
    public Character(int id, String name, CharacterType type,
                     int level, int hitPoints, int attackPower) {

        if (level < 1) {
            throw new IllegalArgumentException(
                    "Level minimal adalah 1!");
        }

        this.id = id;
        this.name = name;
        this.type = type;
        this.level = level;
        this.hitPoints = hitPoints;
        this.attackPower = attackPower;
        this.mana = 100;

        totalCharacterCreated++;
    }

    // Copy constructor untuk membuat objek independen
    public Character(Character other) {
        this(other.id, other.name, other.type,
                other.level, other.hitPoints, other.attackPower);
        this.mana = other.mana;
    }

    private int calculateBaseHP() {
        return 100 + (level * 10);
    }

    private int calculateBaseAttack() {
        return 10 + (level * 5);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        this.type = type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {

        if (level < 1) {
            throw new IllegalArgumentException(
                    "Level minimal adalah 1!");
        }

        this.level = level;
        this.hitPoints = calculateBaseHP();
        this.attackPower = calculateBaseAttack();
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {

        if (mana < 0) {
            throw new IllegalArgumentException(
                    "Mana tidak boleh negatif!");
        }

        this.mana = mana;
    }

    public static int getTotalCharacterCreated() {
        return totalCharacterCreated;
    }

    // Menaikkan level karakter
    public void levelUp() {
        level++;
        hitPoints += 10;
        attackPower = calculateBaseAttack();
    }

    // Memeriksa apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // Membandingkan karakter berdasarkan nama
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Character)) {
            return false;
        }

        Character other = (Character) obj;

        return Objects.equals(this.name, other.name);
    }

    // Hash code harus konsisten dengan equals
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Character{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", level=" + level +
                ", hitPoints=" + hitPoints +
                ", attackPower=" + attackPower +
                ", mana=" + mana +
                '}';
    }
}
