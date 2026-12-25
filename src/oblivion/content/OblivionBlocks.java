package oblivion.content;

import arc.util.Tmp;
import mindustry.entities.abilities.MoveEffectAbility;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.math.geom.*;
import arc.struct.Seq;
import mindustry.entities.effect.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.bullet.*;
import mindustry.type.*;
import mindustry.type.unit.*;
import mindustry.entities.effect.MultiEffect;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.RegenProjector;
import mindustry.world.blocks.defense.Wall;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.liquid.Conduit;
import mindustry.world.blocks.liquid.LiquidBridge;
import mindustry.world.blocks.liquid.LiquidRouter;
import mindustry.world.blocks.power.Battery;
import mindustry.world.blocks.power.PowerNode;
import mindustry.world.blocks.power.ThermalGenerator;
import mindustry.world.blocks.production.*;
import mindustry.world.blocks.storage.CoreBlock;
import mindustry.world.blocks.units.UnitFactory;
import mindustry.world.blocks.distribution.*;
import mindustry.world.consumers.ConsumeLiquid;
import mindustry.world.draw.*;
import mindustry.world.meta.Env;
import oblivion.content.types.OmniDirectionBridge;
import oblivion.graphics.OblivionPal;

import static arc.graphics.g2d.Draw.*;
import static arc.graphics.g2d.Lines.*;
import static arc.math.Angles.randLenVectors;
import static mindustry.type.ItemStack.with;

public class OblivionBlocks {
    public static Block
            //Distribution
            resourceDriver,
    //Core
    coreOrigin;
    public static void load(){

        coreOrigin = new CoreBlock("origin-core"){{
            requirements(Category.effect, with(Items.tungsten, 1000, Items.silicon, 2500));
            envEnabled = Env.terrestrial;
            alwaysUnlocked = true;
            thrusterLength = -5.5f;
            fogRadius = 15;
            lightRadius = 15;
            lightColor = OblivionPal.LegionStandard;
            isFirstTier = true;
            unitType = OblivionUnitTypes.zeliot;
            health = 2500;
            itemCapacity = 4000;
            size = 4;

            unitCapModifier = 20;
        }};

        resourceDriver = new OmniDirectionBridge("resource-driver"){{
            requirements(Category.distribution, with(Items.silicon, 80));
            alwaysUnlocked = true;
            health = 240;
            itemCapacity = 20;
            size = 2;
        }};
    }
}
