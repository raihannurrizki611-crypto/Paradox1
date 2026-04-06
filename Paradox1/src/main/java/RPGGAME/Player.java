/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RPGGAME;

public class Player extends Character {

    public Player(String name, int hp, float dmg, float def) {
        super(name, hp, dmg, def);
    }

    public void attackEnemy(Enemy enemy) {
        System.out.println(getName() + " menyerang " + enemy.getName());
        enemy.takeDamage(getDmg());
    }

    @Override
    public void takeDamage(float damage) {
        float hasil = damage / getDef();
        setHp((int)(getHp() - hasil));
        System.out.println(getName() + " menerima damage: " + hasil);
    }

    public void showStatus() {
        System.out.println("HP: " + getHp());
    }

    public void heal() {
    int healAmount = 10;
    setHp(getHp() + healAmount);
    System.out.println(getName() + " heal +" + healAmount + " HP");
 }
}