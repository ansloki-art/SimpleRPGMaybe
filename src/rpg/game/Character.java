package rpg.game;

public abstract class Character {

    protected int hp;
    protected int maxHp;
    protected int attackDamage;

    public Character(int hp, int attackDamage){
        this.hp = hp;
        this.maxHp = hp;
        this.attackDamage = attackDamage;
    }

    public void takeDamage(int damage){
        hp -= damage;
    }
    public boolean isAlive(){
        return hp > 0 ;
    }

    public int getHp(){
        return hp;
    }
    protected int applyCrit(int damage){
        if(Math.random() < 0.2){
            System.out.println("CRITICAL!");
            return damage *= 2;
        }
        return damage;
    }
    public String hpBar(){
        int barLength = 10;
        int filled = (int)(((double) hp / maxHp) * barLength);

        String bar ="";
        for(int i=0; i<filled; i++) bar += "█";
        for(int i=filled; i<barLength; i++) bar += "░";

        return "[" + bar + "] " + hp + " / " + maxHp;
    }
}
