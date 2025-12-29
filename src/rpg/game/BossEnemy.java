package rpg.game;

public class BossEnemy extends Enemy{

    private boolean isStunned = false;
    private boolean stunReady = true;
    private int turn;
    private int stunResistance = 0;
    private boolean isBerserk = false;

    public BossEnemy(int hp, int attackDamage){
        super(hp, attackDamage);
    }
    @Override
    public void stun(){
        if(stunReady){
            isStunned = true;
            stunResistance++;
        }
    }
    @Override
    public void attack(Player player) {
        turn++;

        if (handleStun()) {
            return;
        }
        int damage = attackDamage;
        damage = applyCrit(damage);

        if (!isBerserk && isLowHp()) {
            isBerserk = true;
            System.out.println("Boss phase 2 *BERSERK*");
            System.out.println("Enemy goes AGGRESSIVE!");
        }
        else if (isBerserk) {
            damage *= 2;
            damage = applyCrit(damage);
        }
        if (turn % 3 == 0) {
            int cost = (int) (maxHp *(isBerserk ? 0.08 : 0.05));
            hp -= cost;
            System.out.println("Boss bleed from heavy Strike.");

            damage *= 3;
            System.out.println("Boss use heavy strike.");
            damage = applyCrit(damage);
            System.out.println("Enemy attack.");
            int beforeHp = player.getHp();
            player.takeDamage(damage);

            if(!player.isDefending()){
                player.lockDefense(3);
                System.out.println("Heavy strike break stance.");
            }

            int dealt = beforeHp - player.getHp();
            int lifesteal = dealt;
            hp += lifesteal;
            if(hp > maxHp){
                hp = maxHp;
            }
            System.out.println("Boss lifesteal " + lifesteal + " HP.");

            return;
        }
        System.out.println("Enemy attack.");
        player.takeDamage(damage);
    }

    public boolean isLowHp() {
        return hp <= maxHp * 0.5;
    }
    @Override
    public void takeDamage(int damage){
        int reduced = (int) (damage * 0.7);
        System.out.println("Boss shrugs off some damage!");
        super.takeDamage(reduced);
    }
    public boolean handleStun(){
        if (!isStunned) return false;

        if (stunResistance <= 2) {
            System.out.println("Enemy stunned skip turn.");
            isStunned = false;
            return true;
        }
        System.out.println("Enemy resist the stun.");
        isStunned = false;
        return false;
    }
    @Override
    public int applyCrit(int damage){
        double chance = isBerserk ? 0.6 : 0.2;
        if(Math.random() < chance){
            System.out.println("CRITICAL!");
            return damage * 2;
        }
        return damage;
    }
}
