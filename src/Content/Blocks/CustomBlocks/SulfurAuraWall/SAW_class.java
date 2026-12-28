package Content.Blocks.CustomBlocks.SulfurAuraWall;


    import Content.DelivaricaStatusEffects;
import arc.util.Time;
    
    import mindustry.entities.Units;
    import mindustry.gen.Unit;
    import mindustry.world.blocks.defense.Wall;

public class SAW_class extends Wall {
    /** Радиус действия в пикселях (1 тайл = 8f). */
    public float auraRadius = 5f * 8f;

    /** Длительность статуса в тиках (60 = 1 сек). */
    public float statusDuration = 90f;

    /** Интервал проверки врагов в тиках. */
    public float auraInterval = 20f;

    public SAW_class(String name) {
        super(name);
        update = true;
    }

    public class SulfurAuraWallBuild extends WallBuild {
        public float auraTimer = 0f;

        @Override
        public void updateTile() {
            super.updateTile();

            auraTimer += Time.delta;
            if (auraTimer < auraInterval) return;
            auraTimer = 0f;

            if (DelivaricaStatusEffects.inSulfur == null) return;

            Units.nearbyEnemies(team, x, y, auraRadius, (Unit unit) -> {
                if (unit != null && !unit.dead()) {
                    unit.apply(DelivaricaStatusEffects.inSulfur, statusDuration);
                }
            });
        }
    }
}