/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RPGGAME;

public class Enemy extends Character {
    private String type;
    private boolean died;

    public Enemy(String name, int hp, float dmg, float def, String type) {
        super(name, hp, dmg, def);
        this.type = type;
        this.died = false;
    }

    public void attackPlayer(Player player) {
        System.out.println(getName() + " menyerang " + player.getName());
        player.takeDamage(getDmg());
    }

    @Override
    public void takeDamage(float damage) {
        float hasil = damage / getDef();
        setHp((int)(getHp() - hasil));
        System.out.println(getName() + " menerima damage: " + hasil);

        if (getHp() <= 0) {
            died = true;
            System.out.println(getName() + " mati!");
        }
    }

    public void showStatus() {
        System.out.println(getName() + " (" + type + ") HP: " + getHp());
    }
}
