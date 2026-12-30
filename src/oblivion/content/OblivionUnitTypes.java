package oblivion.content;

//General Imports
import arc.graphics.*;
import arc.math.*;

//Oblivion Imports

//Mindustry Imports
import arc.struct.ObjectSet;
import arc.struct.Seq;
import mindustry.entities.abilities.EnergyFieldAbility;
import mindustry.entities.abilities.StatusFieldAbility;
import mindustry.entities.bullet.*;
import mindustry.entities.part.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.content.*;

import oblivion.graphics.OblivionPal;
import oblivion.unit.HadeanUnitType;
import oblivion.unit.LegionUnitType;


public class OblivionUnitTypes{
    public static UnitType
    //region standard
    //Core Units
    zeliot,
    //mech
    cascade,

    //Relic
    prevail;

    //endregion

    public static void load(){
        //region ground attack

        //Core Units

        zeliot = new HadeanUnitType("zeliot"){{
            constructor = LegsUnit::create;

            mineWalls = true;
            mineFloor = true;
            mineHardnessScaling = false;
            mineSpeed = 9f;
            mineTier = 2;
            buildSpeed = 1.5f;
            itemCapacity = 60;

            faceTarget = true;
            drag = 0.3f;
            speed = 1f;
            hitSize = 10f;
            health = 1200f;
            armor = 5f;
            lightOpacity = 0.5f;
            lightRadius = 75f;
            lightColor = OblivionPal.LegionStandard;

            legMoveSpace = 0.8f;
            legContinuousMove = lockLegBase = hovering = true;
            legSpeed = 0.25f;
            legCount = 6;
            legLength = 12f;
            legExtension = -2f;
            legBaseOffset = 3f;
            legMaxLength = 1.2f;
            legMinLength = 0.8f;
            legLengthScl = 0.96f;
            legForwardScl = 1.1f;
            legGroupSize = 3;
            rippleScale = 0.2f;

            envDisabled = 0;
            rotateSpeed = 4f;
            shadowElevation  = 0.2f;
            groundLayer = Layer.legUnit - 1f;
            immunities = ObjectSet.with(StatusEffects.overclock, StatusEffects.disarmed);
            abilities.add(
                new StatusFieldAbility(StatusEffects.overclock, 540f, 360f, 40F),
                new EnergyFieldAbility(10f / 3, 10f, 50f){{
                    y = 5f;
                    statusDuration = 80f;
                    maxTargets = 3;
                    color = OblivionPal.LegionStandard;
                    healPercent = 0.5f;
                    sameTypeHealMult = 0.75f;
                    status = StatusEffects.shocked;
                    rotateSpeed = 2f;
                    sectors = 8;
                    sectorRad = 0.1f;
                    effectRadius = 1.5f;
                    hitBuildings = true;
                }}
            );
            weapons.add(
                new Weapon("oblivion-energy-weapon"){{
                    top = false;
                    shootY = 4f;
                    reload = 20f;
                    x = 3f;
                    y = 2;
                    alternate = true;
                    ejectEffect = Fx.none;
                    recoil = 2f;
                    shootSound = Sounds.shootScepterSecondary;
                    layerOffset = -0.001f;
                    bullet = new BasicBulletType(2.5f, 45){{
                        lifetime = 40f;
                        width = 6f;
                        height = 8f;
                        backColor = trailColor = OblivionPal.LegionStandard;
                        shootEffect = OblivionFx.LegionFlairSmall;
                        smokeEffect = Fx.none;
                        frontColor = Color.white;
                        trailLength = 8;
                        trailWidth = 1f;
                        healPercent = 0.5f;
                        homingPower = 0.05f;
                        homingDelay = 10f;
                        despawnEffect = hitEffect = Fx.hitBulletColor;
                        trailEffect = Fx.missileTrail;
                        trailParam = 1.6f;
                        trailInterval = 2f;
                        collidesTeam = true;
                    }};
                }}
            );
        }};
        //Mech
        cascade = new LegionUnitType("cascade"){{
            constructor = LegsUnit::create;
            faceTarget = true;
            drag = 0.5f;
            speed = 0.5f;
            hitSize = 30f;
            health = 35000f;
            armor = 12f;
            lightRadius = 250f;
            lightColor = OblivionPal.LegionStandard;
            legCount = 6;
            legMoveSpace = 0.8f;
            legLength = 75f;
            stepShake = 1f;
            rippleScale = 3f;
            legSpeed = 0.19f;
            legContinuousMove = lockLegBase = hovering = true;
            legExtension = -18f;
            legForwardScl = 1f;
            envDisabled = 0;
            legBaseOffset = 10f;
            legPairOffset = 5f;
            rotateSpeed = 1.5f;
            legSplashDamage = 120f;
            legSplashRange = 60f;
            shadowElevation  = 1.2f;
            groundLayer = Layer.legUnit + 1f;
            weapons.add(
                new Weapon("oblivion-cascade-cannon"){{
                    reload = 20 * 8f;
                    x = 0f;
                    y = 0f;
                    shootSound = Sounds.shootArtillery;
                    inaccuracy = 0f;
                    shootY = 40f;
                    shootCone = 10f;
                    rotateSpeed = 0.5f;
                    top = true;
                    rotate = true;
                    rotationLimit = 120f;
                    mirror = false;
                    bullet = new BasicBulletType(12f, 750){{
                        width = 12f;
                        height = 30f;
                        despawnEffect = Fx.hitBulletBig;
                        status = StatusEffects.shocked;
                        shootEffect = OblivionFx.LegionFlair;
                        smokeEffect = Fx.shootSmokeSmite;
                        trailEffect = Fx.disperseTrail;
                        lightOpacity = 0f;
                        reflectable = hittable = false;
                        statusDuration = 500f;
                        lifetime = 50f;
                        pierce = pierceBuilding = true;
                        incendAmount = 15;
                        lightningColor = OblivionPal.LegionStandard;
                        lightningCone = 360;
                        lightningDamage = 20;
                        lightningLengthRand = 1;
                        lightningLength = 5;
                    }};
                }},
                    new Weapon("oblivion-energy-weapon"){{
                        top = false;
                        shootY = 4f;
                        reload = 20f;
                        x = 20f;
                        y = 12f;
                        alternate = true;
                        ejectEffect = Fx.none;
                        recoil = 2f;
                        shootSound = Sounds.shootScepterSecondary;
                        layerOffset = -0.001f;
                        bullet = new BasicBulletType(7.5f, 50){{
                            lifetime = 40f;
                            width = 6f;
                            height = 8f;
                            backColor = trailColor = OblivionPal.LegionStandard;
                            shootEffect = OblivionFx.LegionFlairSmall;
                            smokeEffect = Fx.none;
                            frontColor = Color.white;
                            trailLength = 12;
                            trailWidth = 1f;
                            homingPower = 0.05f;
                            homingDelay = 10f;
                            despawnEffect = hitEffect = Fx.hitBulletColor;
                            trailEffect = Fx.artilleryTrail;
                            trailParam = 1.6f;
                            trailInterval = 2f;
                        }};
                    }}
            );
        }};

        //Ancient Artifacts
        prevail = new HadeanUnitType("prevail"){{
            constructor = LegsUnit::create;
            faceTarget = true;
            drag = 0.5f;
            speed = 1.5f;
            hitSize = 26f;
            health = 1750000f;
            armor = 120f;
            lightRadius = 750f;
            lightColor = Color.valueOf("ff4f00");
            legCount = 6;
            legMoveSpace = 0.8f;
            legLength = 75f;
            stepShake = 1f;
            rippleScale = 3f;
            legSpeed = 0.19f;
            legContinuousMove = lockLegBase = hovering = true;
            legExtension = -18f;
            legForwardScl = 1f;
            envDisabled = 0;
            legBaseOffset = 10f;
            legPairOffset = 5f;
            rotateSpeed = 1.5f;
            legSplashDamage = 620f;
            legSplashRange = 60f;
            shadowElevation  = 1.2f;
            groundLayer = Layer.legUnit + 1f;

            abilities.add(
                    new EnergyFieldAbility(450f, 65f, 220f){{
                        y = 5f;
                        statusDuration = 900f;
                        maxTargets = 15;
                        color = Color.valueOf("feb380");
                        healPercent = 1.25f;
                        sameTypeHealMult = 0.75f;
                        status = StatusEffects.melting;
                        rotateSpeed = 2f;
                        sectors = 1;
                        sectorRad = 2f;
                        effectRadius = 5f;
                        hitBuildings = false;
                    }});

            for(int i = 0; i < 4; i++){
                int fi = i;
                parts.add(new RegionPart("-wing"){{
                    under = true;
                    mirror = true;
                    layerOffset = -0.001f;
                    heatColor = OblivionPal.HadeanLightFlame;
                    heatProgress = PartProgress.heat.add(0.2F).min(PartProgress.warmup);
                    progress = PartProgress.warmup.blend(PartProgress.warmup, 0.1F);
                    x = 12F / fi;
                    y = -5F / fi;
                    moveX = 10F / fi;
                    moveRot = 90F / fi;
                }});
            }
            weapons.add(
                    new Weapon("oblivion-prevail-cannon"){{
                        reload = 3f;
                        x = 30f;
                        y = 0f;
                        shootSound = Sounds.shootFlame;
                        inaccuracy = 4f;
                        shoot.shots = 6;
                        shootY = 25f;
                        shootCone = 50f;
                        rotateSpeed = 1.5f;
                        top = true;
                        rotate = true;
                        rotationLimit = 30f;
                        layerOffset = -0.001f;
                        bullet = new BasicBulletType(8f, 1500){{
                            width = height = 0.1f;
                            despawnEffect = Fx.none;
                            status = StatusEffects.melting;
                            shootEffect = OblivionFx.shootPrevailFlame;
                            smokeEffect = OblivionFx.shootPrevailSmoke;
                            lightOpacity = 0f;
                            reflectable = hittable = false;
                            statusDuration = 1500f;
                            lifetime = 20f;
                            pierce = pierceBuilding = true;
                            incendAmount = 15;
                        }};
                    }},
                    new Weapon("oblivion-large-hadean-underCannon"){{
                        reload = 3f;
                        x = 11f;
                        y = 12f;
                        shootSound = Sounds.shootScepter;
                        inaccuracy = 4f;
                        shoot.shots = 6;
                        shootY = 10f;
                        shootCone = 3f;
                        rotateSpeed = 1.5f;
                        reload = 20f;
                        top = false;
                        rotate = false;
                        alternate = true;
                        shoot.shots = 5;
                        shoot.shotDelay = 3f;
                        bullet = new BasicBulletType(16f, 250){{
                            width = 8f;
                            height = 35f;
                            despawnEffect = Fx.none;
                            status = StatusEffects.melting;
                            shootEffect = OblivionFx.shootPrevailGunner;
                            smokeEffect = Fx.none;
                            lightOpacity = 12f;
                            statusDuration = 1500f;
                            lifetime = 40f;
                            pierce = pierceBuilding = true;
                            trailRotation = true;
                            splashDamage = 90f;
                            splashDamageRadius = 10f;
                            pierceCap = 2;
                            trailEffect = Fx.disperseTrail;
                            trailParam = 1.6f;
                            trailInterval = 3f;
                            trailChance = 1f;
                            incendAmount = 0;
                        }};
                    }},
                    new Weapon("oblivion-large-hadean-underCannon"){{
                        reload = 3f;
                        x = -7f;
                        y = 14f;
                        shootSound = Sounds.shootScepter;
                        layerOffset = -1E-4f;
                        inaccuracy = 4f;
                        shoot.shots = 6;
                        shootY = 10f;
                        shootCone = 3f;
                        rotateSpeed = 1.5f;
                        reload = 20f;
                        top = false;
                        rotate = false;
                        alternate = true;
                        shoot.shots = 5;
                        shoot.shotDelay = 3f;
                        bullet = new BasicBulletType(16f, 42){{
                            width = 8f;
                            height = 35f;
                            despawnEffect = Fx.none;
                            status = StatusEffects.melting;
                            shootEffect = OblivionFx.shootPrevailGunner;
                            smokeEffect = Fx.none;
                            lightOpacity = 12f;
                            statusDuration = 1500f;
                            lifetime = 40f;
                            pierce = pierceBuilding = true;
                            trailRotation = true;
                            splashDamage = 90f;
                            splashDamageRadius = 10f;
                            pierceCap = 2;
                            trailEffect = Fx.disperseTrail;
                            trailParam = 1.6f;
                            trailInterval = 3f;
                            trailChance = 1f;
                            incendAmount = 0;
                        }};
                    }}
            );
        }};
        //endregion
    }
}