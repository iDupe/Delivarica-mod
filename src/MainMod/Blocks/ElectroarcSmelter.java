package MainMod.Blocks;

import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.util.Time;
import mindustry.content.Fx;
import mindustry.gen.Building;
import mindustry.world.Block;
import mindustry.world.blocks.production.GenericCrafter;
import mindustry.world.draw.DrawBlock;

public class ElectroarcSmelter extends GenericCrafter {
    /** Смещение правого отверстия относительно центра блока (1 тайл = 8f; для 4x4 правый край около +10..+12f). */
    public float smokeOffsetX = 10.5f;
    public float smokeOffsetY = 0f;

    /** Как часто пускать дым (в тиках). */
    public float smokeInterval = 8f;

    public ElectroarcSmelter(String name) {
        super(name);
    }

    /** Отрисовка -mover вверх-вниз между bottom и основной текстурой. */
    public static class DrawVerticalMover extends DrawBlock {
        public String suffix = "-mover";
        public float amplitude = 2.2f;
        public float speed = 0.22f;
        public TextureRegion region;

        public DrawVerticalMover() {
        }

        public DrawVerticalMover(String suffix, float amplitude, float speed) {
            this.suffix = suffix;
            this.amplitude = amplitude;
            this.speed = speed;
        }

        @Override
        public void load(Block block) {
            region = Core.atlas.find(block.name + suffix);
        }

        @Override
        public void draw(Building build) {
            if (region == null || !region.found()) return;
            float warm = 0f;
            if (build instanceof GenericCrafterBuild crafter) {
                warm = crafter.warmup();
            }
            float offsetY = Mathf.sin(Time.time * speed) * amplitude * warm;
            Draw.rect(region, build.x, build.y + offsetY);
        }
    }

    public class ElectroarcSmelterBuild extends GenericCrafterBuild {
        public float smokeTimer = 0f;

        @Override
        public void updateTile() {
            super.updateTile();

            if (efficiency > 0f && warmup() > 0.05f) {
                smokeTimer += Time.delta * efficiency;
                if (smokeTimer >= smokeInterval) {
                    smokeTimer %= smokeInterval;
                    Fx.smokeCloud.at(x + smokeOffsetX, y + smokeOffsetY);
                }
            } else {
                smokeTimer = 0f;
            }
        }
    }
}