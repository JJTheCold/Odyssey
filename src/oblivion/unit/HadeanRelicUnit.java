package oblivion.unit;

import arc.struct.ObjectSet;
import arc.struct.Seq;
import mindustry.content.StatusEffects;
import mindustry.type.UnitType;
import mindustry.type.unit.ErekirUnitType;
import mindustry.world.meta.Env;
import oblivion.content.OblivionUnitTypes;
import oblivion.graphics.OblivionPal;

public class HadeanRelicUnit extends ErekirUnitType {
    protected static Seq<UnitType> toImmunise = new Seq<>();
    public boolean immuniseAll = true;

    public HadeanRelicUnit(String name) {
        super(name);
        outlineColor = OblivionPal.OdysseyUnitOutline;
        envDisabled = Env.space;
        outlineRadius = 4;
        immunities = ObjectSet.with(StatusEffects.burning, StatusEffects.melting);
        researchCostMultiplier = 7.5f;
    }
}