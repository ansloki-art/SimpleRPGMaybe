package rpg.game;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private Map<String, Integer> items = new HashMap<>();

    public Inventory(){
        items.put("HP_POTION", 3);
        items.put("MP_POTION", 3);
    }
    public int getCount(String item){
        return items.getOrDefault(item, 0);
    }
    public void consume(String item){
        int count = getCount(item);
        if(count > 0){
            items.put(item, count - 1);
        }
    }
}
