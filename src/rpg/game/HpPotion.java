package rpg.game;

public class HpPotion implements Item{

    @Override
   public void use(Player player){
        int beforeHp = player.getHp();
        int heal = (int) (player.maxHp*0.50);
        player.restoreHp(heal);
        int actualHeal = player.getHp() - beforeHp;
        if(actualHeal == 0){
            System.out.println("HP full. You waste potion. NICE JOB!");
        }
        else{
            System.out.println("Player use HP potion. +" + actualHeal + " HP");
        }
    }
}
