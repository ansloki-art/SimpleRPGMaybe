package rpg.game;

public class MpPotion implements Item{

    @Override
    public void use(Player player){
        int beforeMp = player.getMp();
        int heal = (int) (player.getMaxMp()*0.50);
        player.restoreMp(heal);

        int actualHeal = player.getMp() - beforeMp;
        if(actualHeal == 0){
            System.out.println("MP full. You waste potion. NICE JOB!");
        }
        else{
            System.out.println("Player use MP potion. +" + actualHeal + " MP");
        }
    }
}
