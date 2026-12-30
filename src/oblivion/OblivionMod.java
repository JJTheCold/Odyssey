package oblivion;

import oblivion.content.OblivionBlocks;
import oblivion.content.OblivionItems;
import oblivion.content.OblivionUnitTypes;
import oblivion.entities.EntityRegister;
import mindustry.mod.Mod;
import mindustry.mod.Mods;
import oblivion.util.Utils;


public class OblivionMod extends Mod{
    public static Mods.LoadedMod MOD;
    public static final boolean DEBUG = true;

    @Override
    public void loadContent(){
        EntityRegister.load();
        Utils.init();
        EntityRegister.load();
        OblivionUnitTypes.load();
        OblivionBlocks.load();
        OblivionItems.load();
    }
}