package oblivion.unit;

import arc.struct.ObjectSet;
import mindustry.content.StatusEffects;
import mindustry.type.unit.ErekirUnitType;
import mindustry.world.meta.Env;
import oblivion.graphics.OblivionPal;

public class HadeanUnitType extends ErekirUnitType {

    public HadeanUnitType(String name) {
        super(name);
        outlineColor = OblivionPal.OdysseyUnitOutline;
        envDisabled = Env.space;
        outlineRadius = 4;
        immunities = ObjectSet.with(StatusEffects.burning, StatusEffects.melting);
        researchCostMultiplier = 7.5f;
    }
}