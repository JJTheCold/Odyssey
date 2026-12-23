package oblivion.content;

import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.math.*;
import arc.math.geom.*;
import mindustry.entities.*;
import mindustry.graphics.Drawf;
import oblivion.graphics.OblivionPal;

public class OblivionFx {
    public static final Rand rand = new Rand();
    public static final Vec2 v = new Vec2();

    public static final Effect
            FillerEffect = new Effect(1f, 1f, e -> {}),
     LegionFlair = (new Effect(18.0F, 80.0F, (e) -> {
        Draw.color(Color.valueOf("a5c9ff"), e.color, e.fin());
        float w = 1.3F + 3.0F * e.fout();
        Drawf.tri(e.x, e.y, w, 26.0F * e.fout(), e.rotation - 90.0F);
        Drawf.tri(e.x, e.y, w, 26.0F * e.fout(), e.rotation + 90.0F);
    })).followParent(true),
     LegionFlairSmall = (new Effect(18.0F, 80.0F, (e) -> {
        Draw.color(Color.valueOf("a5c9ff"), e.color, e.fin());
        float w = 1.3F + 1.5F * e.fout();
        Drawf.tri(e.x, e.y, w, 10.0F * e.fout(), e.rotation - 90.0F);
        Drawf.tri(e.x, e.y, w, 10.0F * e.fout(), e.rotation + 90.0F);
    })).followParent(true),

     shootPrevailFlame = (new Effect(35.0F, 80.0F, (e) -> {
        Draw.color(OblivionPal.HadeanLightFlame, OblivionPal.HadeanDarkFlame, e.fin());
        Draw.scl(e.fout(Interp.pow3Out) * 1.05F);
        Angles.randLenVectors((long)e.id, 12, e.finpow() * 180.0F, e.rotation, 8.0F, (x, y) -> Fill.circle(e.x + x, e.y + y, e.fout(Interp.fastSlow) * 8.0F + 0.2F));
    })).followParent(true),
     shootPrevailSmoke = (new Effect(45.0F, 78.0F, (e) -> {
        Draw.color(OblivionPal.HadeanDarkFlame, OblivionPal.SmokeEnd, e.fin());
        Draw.scl(e.fout(Interp.pow3Out) * 1.05F);
        Angles.randLenVectors((long)e.id, 12, e.finpow() * 200.0F, e.rotation, 8.0F, (x, y) -> Fill.circle(e.x + x, e.y + y, e.fout(Interp.fastSlow) * 8.0F + 0.2F));
    })).followParent(true),
     shootPrevailGunner = new Effect(18.0F, (e) -> {
        Draw.color(Color.white, e.color, e.fin());
        float w = 1.3F + 1.5F * e.fout();
        Drawf.tri(e.x, e.y, w, 25.0F * e.fout(), e.rotation - 90.0F);
        Drawf.tri(e.x, e.y, w, 25.0F * e.fout(), e.rotation + 90.0F);
    });
}