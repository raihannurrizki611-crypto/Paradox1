/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RPGGAME;

public class FallenSoldier extends Enemy {

    public FallenSoldier() {
        super("FallenSoldier", 80, 15,10,"undead");
    }

    @Override
    public void attackPlayer(Player player) {
        System.out.println("FallenSoldier menyerang dengan tombaknya!");
        player.takeDamage(getDmg());
    }
}
