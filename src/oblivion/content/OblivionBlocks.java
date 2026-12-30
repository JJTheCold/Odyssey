package oblivion.content;

import arc.graphics.Color;
import arc.math.Interp;
import mindustry.content.*;
import mindustry.gen.Sounds;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.production.Drill;
import mindustry.world.blocks.production.GenericCrafter;
import mindustry.world.blocks.storage.CoreBlock;
import mindustry.world.draw.*;
import mindustry.world.meta.Env;
import oblivion.content.types.OmniDirectionBridge;
import oblivion.graphics.OblivionPal;

import static arc.math.Angles.randLenVectors;
import static mindustry.type.ItemStack.with;

public class OblivionBlocks {
    public static Block
    //Distribution
    resourceDriver,
    //Production
    harvester, colossusForge, fuserKiln,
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
            fogRadius = 3;
            unitType = OblivionUnitTypes.zeliot;
            health = 4500;
            armor = 5;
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

        harvester = new Drill("harvester"){{
            requirements(Category.distribution, with(Items.silicon, 80));
            alwaysUnlocked = true;
            health = 120;
            itemCapacity = 10;
            drillTime = 400;
            tier = 2;
            size = 2;
        }};

        colossusForge = new GenericCrafter("colossus-forge"){{
            requirements(Category.power, with(Items.graphite, 40, Items.tungsten, 20, OblivionItems.titanite, 70));
            craftEffect = Fx.none;
            outputItem = new ItemStack(OblivionItems.colossusAlloy, 4);
            craftTime = 50f;
            size = 6;
            hasPower = true;
            hasLiquids = false;
            envEnabled |= Env.space | Env.underwater;
            envDisabled = Env.none;
            itemCapacity = 30;
            drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawDefault(), new DrawFlame(),
            new DrawParticles(){{
                color = OblivionPal.Titan;
                alpha = 0.6f;
                particleSize = 5f;
                particles = 20;
                particleRad = 26f;
                particleLife = 140f;
                particleInterp = Interp.reverse;
            }});
            fogRadius = 6;
            researchCost = with(Items.beryllium, 150, Items.graphite, 50);
            ambientSound = Sounds.loopSmelter;
            ambientSoundVolume = 0.5f;

            consumeItems(with(Items.coal, 2, Items.sand, 3));
            consumePower(5f);
        }};

        fuserKiln = new GenericCrafter("silicon-oven"){{
            requirements(Category.crafting, with(OblivionItems.titanite, 70, Items.graphite, 80));
            researchCost = with(Items.graphite, 120, OblivionItems.titanite, 180, Items.silicon, 1500);

            size = 3;
            fogRadius = 3;

            ambientSound = Sounds.loopSmelter;
            ambientSoundVolume = 0.06f;
            consumeItems(with(Items.coal, 2, Items.sand, 3));
            consumePower(5f);
            outputItem = new ItemStack(Items.silicon, 2);
            craftEffect = Fx.colorSparkBig;
            drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawPistons(){{
                sinMag = 2f;
                sinScl = 3f;
            }},new DrawDefault(), new DrawFlame(OblivionPal.LegionStandard));
        }};
    }
}
