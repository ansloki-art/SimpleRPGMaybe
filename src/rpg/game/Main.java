package rpg.game;

public class Main {
    public static void main(String[] args){
        Player player = new Player(1000, 50, 250);
        Enemy enemy = new BossEnemy(2000, 35);

        Game game = new Game(player, enemy);
        game.start();
    }
}
