package rpg.game;

import java.util.Scanner;

public class Game {

    Player player;
    Enemy enemy;
    private Scanner scanner = new Scanner(System.in);

    public Game(Player player, Enemy enemy){
        this.player = player;
        this.enemy = enemy;
    }
    public void start(){
        while (player.isAlive() && enemy.isAlive()){
            playerTurn();
            if(enemy.isAlive()){
                enemyTurn();
            }
        }
        endGame();
    }
    private void playerTurn(){
        System.out.println("\n Player HP : " + player.hpBar());
        System.out.println(" Player MP : " + player.getMp());
        System.out.println("\n1. Attack");
        System.out.println("2. Use item");
        System.out.println("3. Defend");
        System.out.println("4. Power attack");
        System.out.println("5. Last stand");
        System.out.print("Choose action: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if(choice == 2){
            System.out.println("Choose item.");
            System.out.println("1. HP potion (x" + player.getItemCount("HP_POTION") + ")");
            System.out.println("2. MP potion (x" + player.getItemCount("MP_POTION") + ")");
            System.out.print("Choose : ");

            int itemChoice = scanner.nextInt();
            scanner.nextLine();

            player.useItem(itemChoice);
            return;
        }

        player.takeTurn(choice , enemy);
    }
    private void enemyTurn(){
        enemy.attack(player);
        System.out.println("\n Enemy HP : " +enemy.hpBar());
    }
    private void endGame(){
        if(player.isAlive()){
            System.out.println("Player wins.");
        }
        else {
            System.out.println("Enemy wins.");
        }
    }

}
