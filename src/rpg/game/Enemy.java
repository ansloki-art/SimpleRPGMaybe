package rpg.game;

public class Enemy extends Character {

    private boolean stunned = false;
    private boolean canBeStunned = true;
    public Enemy(int hp, int attackDamage) {
        super(hp, attackDamage);
    }
    public void stun() {
        if (canBeStunned) {
            stunned = true;
            canBeStunned = false;
        }
    }
    public void attack(Player player) {

        if (stunned) {
            System.out.println("Enemy stunned skip turn.");
            stunned = false;
            return;
        }
        canBeStunned = true;

        int damage = attackDamage;
        damage = applyCrit(damage);
        System.out.println("Enemy attack.");
        player.takeDamage(damage);

    }
}
