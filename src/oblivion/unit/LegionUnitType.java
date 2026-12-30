package oblivion.unit;

import arc.struct.ObjectSet;
import mindustry.content.StatusEffects;
import mindustry.type.unit.ErekirUnitType;
import mindustry.world.meta.Env;
import oblivion.graphics.OblivionPal;

public class LegionUnitType extends ErekirUnitType {

    public LegionUnitType(String name) {
        super(name);
        outlineColor = OblivionPal.OdysseyUnitOutline;
        envDisabled = Env.space;
        outlineRadius = 4;
        immunities = ObjectSet.with(StatusEffects.shocked, StatusEffects.electrified);
        researchCostMultiplier = 7.5f;
    }
}