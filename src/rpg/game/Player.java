package rpg.game;

public class Player extends Character{
    private Inventory inv;

    private boolean defending;
    private boolean lastStandUsed;
    private int mp;
    private int maxMp;
    private int defenseLock = 0;

    public Player(int hp, int attackDamage, int mp){
        super(hp, attackDamage);
        this.defending = false;
        this.mp = mp;
        this.maxMp = mp;

        this.inv = new Inventory();
    }
    public int getMp(){
        return mp;
    }
    public int getMaxMp(){
        return maxMp;
    }
    public void attack(Enemy enemy){

        int damage = attackDamage;
        damage = applyCrit(damage);
        System.out.println("Player attack.");
        enemy.takeDamage(damage);
    }
    public void defend(){
        if(defenseLock > 0){
            System.out.println("Defense is disabled. your stance broken.");
            return;
        }
        defending = true;
        System.out.println("Player is defending!");
    }
    public void lastStand(){
        if(lastStandUsed || hp > maxHp * 0.25){
            System.out.println("Last stand unavailable. ");
            return;
        }
        lastStandUsed = true;
        hp = (int) (maxHp*0.80);

        System.out.println("Player use last stand gain HP back!");
    }
    @Override
    public void takeDamage(int damage){

        if(defending){
            if(damage > 70){
                damage =  (int) (damage * 0.10);
                System.out.println("Damage reduced.");
                defending = false;
            }
        }
        hp -= damage;
    }
    public void powerAttack(Enemy enemy) {
        int cost = maxMp/4;
        if (mp >= cost) {
            int damage = attackDamage * 4;
            System.out.println("Player use power attack.");
            enemy.takeDamage(applyCrit(damage));
            defending = false;
            enemy.stun();
            mp -= cost;
        } else {
            System.out.println("Not enough MP. need " + cost + ", have " + mp + ".");
        }
    }
    public void takeTurn(int choice, Enemy enemy){
        if(defenseLock > 0){
            defenseLock--;
        }
        switch (choice){
            case 1 -> attack(enemy);
            case 2 -> useItem(choice);
            case 3 -> defend();
            case 4 -> powerAttack(enemy);
            case 5 -> lastStand();
            default -> System.out.println("Invalid choice. Turn waste LOL.");
        }
    }
    public void useItem(int choice){
        if(choice == 1){
            int count =  inv.getCount("HP_POTION");
            if(count <= 0){
                System.out.println("No item HP potion left.");
                return;
            }
            Item item = new HpPotion();
            item.use(this);
            inv.consume("HP_POTION");
        }
        else if(choice == 2){
            int count =  inv.getCount("MP_POTION");
            if(count <= 0){
                System.out.println("No item MP potion left.");
                return;
            }
           Item item = new MpPotion();
            item.use(this);
            inv.consume("MP_POTION");
        }
        else{
            System.out.println("INVALID CHOICE. TURN WASTE LOL");
        }
    }
    public void restoreMp(int amount){
        mp += amount;
        if(mp > maxMp){
            mp = maxMp;
        }
    }
    public void restoreHp(int amount){
        hp += amount;
        if(hp > maxHp){
            hp = maxHp;
        }
    }
    public int getItemCount(String item){
       return inv.getCount(item);
    }
    public boolean isDefending(){
        return defending;
    }
    public void lockDefense(int turn){
        defenseLock = turn;
    }

}
