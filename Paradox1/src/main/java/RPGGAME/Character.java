/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RPGGAME;

public abstract class Character {
    private String name;
    private int hp;
    private float dmg;
    private float def;

    public Character(String name, int hp, float dmg, float def) {
        this.name = name;
        this.hp = hp;
        this.dmg = dmg;
        this.def = def;
    }

    // Getter & Setter
    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public float getDmg() {
        return dmg;
    }

    public float getDef() {
        return def;
    }

    // Method abstract
    public abstract void takeDamage(float damage);
}
