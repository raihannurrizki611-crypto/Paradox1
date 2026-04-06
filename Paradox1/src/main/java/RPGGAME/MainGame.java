/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RPGGAME;

import java.util.Scanner;


public class MainGame {

    public static void tekanEnter(Scanner input) {
        System.out.println("\n(Tekan ENTER untuk lanjut...)");
        input.nextLine();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Player player = new Player("Rei", 100, 20, 2);
        Enemy enemy = new Enemy("FallenSoldier", 80, 20, 2, "Monster");

boolean lanjut = false;
boolean bantuNPC = false; // penentu masuk battle atau tidak

while (!lanjut) {
    //permulaan cerita
    System.out.println("kamu adalah pahlawan di dunia yang sudah hancur");
    tekanEnter(input);
    System.out.println("\n=== PILIH AKSI ===");
    System.out.println("1. Biarkan NPC diserang");
    System.out.println("2. Selamatkan NPC");

    int pilih = input.nextInt();

    if (pilih == 1) {
        System.out.println("\nNPC itu pun dibunuh FallenSoldier...");
        System.out.println("Kamu memilih untuk pergi dan mengabaikannya.");
        lanjut = true;
        bantuNPC = false;
    } else if (pilih == 2) {
        System.out.println("\nKamu memutuskan untuk menyelamatkan NPC!");
        lanjut = true;
        bantuNPC = true;
    } else {
        System.out.println("Pilihan tidak valid!");
    }
}
if (bantuNPC) {
    System.out.println("\n=== BATTLE DIMULAI ===");

    while (player.getHp() > 0 && enemy.getHp() > 0) {
        System.out.println("\nPilih aksi:");
        System.out.println("1. Serang");
        System.out.println("2. Heal");

        int pilihan = input.nextInt();

        if (pilihan == 1) {
            player.attackEnemy(enemy);
        } else if (pilihan == 2) {
            player.heal();
        }

        if (enemy.getHp() > 0) {
            enemy.attackPlayer(player);
        }

        player.showStatus();
        enemy.showStatus();
    }

    if (player.getHp() > 0) {
        System.out.println("Kamu berhasil menyelamatkan NPC!");
    } else {
        System.out.println("Kamu gagal... NPC tetap mati.");
    }

} else {
    System.out.println("\nKamu melanjutkan perjalanan...");
    System.out.println("Namun rasa bersalah menghantuimu...");
}}}   