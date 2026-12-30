package oblivion.content;

import arc.graphics.Color;
import mindustry.type.Item;

public class OblivionItems {
    public static Item
    titanite, colossusAlloy;
    public static void load(){
        titanite = new Item("titanite", Color.valueOf("b18f71")){{
           cost = 1;
           hardness = 3;
        }};
        colossusAlloy = new Item("colossus-alloy", Color.valueOf("d2baa4")){{
            cost = 5;
            hardness = 7;
        }};
    }
}
