/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RPGGAME;

import java.util.Scanner;

public class NPC extends Character {
    private String role;

    public NPC(String name, String role) {
        super(name, 100, 0, 1);
        this.role = role;
    }

    public void talk() {
        System.out.println(getName() + ": terimakasih karena sudah menyelamtkan ");
    }

    public void shop(Player player) {
        Scanner input = new Scanner(System.in);

        System.out.println("NPC ");
        System.out.println("1. terima");
        System.out.println("2. mennolak");

        int pilihan = input.nextInt();
    }

    @Override
    public void takeDamage(float damage) {
        // NPC tidak ikut battle
    }
}
