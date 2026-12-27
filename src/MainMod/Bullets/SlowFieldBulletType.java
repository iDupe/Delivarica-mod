package MainMod.Bullets;

import MainMod.DelivaricaStatusEffects;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.graphics.g2d.Lines;
import arc.math.Mathf;
import mindustry.content.Fx;
import mindustry.entities.Effect;
import mindustry.entities.Units;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.gen.Bullet;
import mindustry.gen.Unit;
import mindustry.type.StatusEffect;

public class SlowFieldBulletType extends BasicBulletType {
    /** Радиус поля замедления в пикселях (1 тайл = 8f). */
    public float fieldRadius = 5f * 8f;

    /** Длительность замедления в тиках (3 секунды = 180f). */
    public float slowDuration = 60f * 3f;

    /** Применяемый статус замедления. */
    public StatusEffect slowStatus;

    public SlowFieldBulletType(float speed, float damage) {
        super(speed, damage);
        homingPower = 0.14f;
        homingRange = 140f;
        lifetime = 55f;
        width = 8f;
        height = 12f;
        trailLength = 12;
        trailWidth = 2.2f;
        trailColor = Color.valueOf("7db4c7");
        backColor = Color.valueOf("4f7d8f");
        frontColor = Color.valueOf("bce7f5");
    }

    @Override
    public void init() {
        super.init();
        if (slowStatus == null) {
            slowStatus = DelivaricaStatusEffects.deepSlow;
        }
    }

    @Override
    public void hit(Bullet b, float x, float y) {
        super.hit(b, x, y);
        triggerSlowField(b, x, y);
    }

    @Override
    public void despawned(Bullet b) {
        super.despawned(b);
        if (!b.hit) {
            triggerSlowField(b, b.x, b.y);
        }
    }

    protected void triggerSlowField(Bullet b, float x, float y) {
        StatusEffect targetStatus = slowStatus != null ? slowStatus : DelivaricaStatusEffects.deepSlow;
        if (targetStatus != null) {
            Units.nearbyEnemies(b.team, x, y, fieldRadius, (Unit unit) -> {
                if (unit != null && !unit.dead()) {
                    unit.apply(targetStatus, slowDuration);
                }
            });
        }

        float rad = fieldRadius;
        new Effect(36f, e -> {
            Draw.color(Color.valueOf("7db4c7"), Color.valueOf("3d6878"), e.fin());
            Lines.stroke(2.5f * e.fout());
            Lines.circle(e.x, e.y, rad * Mathf.sin(Math.min(1f, e.fin() * 1.4f) * Mathf.PI * 0.5f));

            Draw.color(Color.valueOf("9ad7eb").a(0.18f * e.fout()));
            Fill.circle(e.x, e.y, rad * e.finpow());
        }).at(x, y);
    }
}