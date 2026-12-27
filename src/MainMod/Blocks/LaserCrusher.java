package MainMod.Blocks;

<<<<<<< HEAD
    import arc.*;
    import arc.graphics.g2d.*;
    import arc.math.*;
    import arc.math.geom.*;
    import arc.util.*;

    import mindustry.*;
    import mindustry.graphics.*;
    import mindustry.world.*;
    import mindustry.world.blocks.production.*;
=======
import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.math.geom.Geometry;
import arc.util.Time;
import mindustry.Vars;
import mindustry.content.Blocks;
import mindustry.graphics.Layer;
import mindustry.type.Item;
import mindustry.world.Tile;
import mindustry.world.blocks.production.GenericCrafter;

public class LaserCrusher extends GenericCrafter {

    public int range = 5;
    public int tier = 4;
    public float drillTime = 240f;

    public float rotateSpeed = 3f;
    public float beamThickness = 8f;

    /** Насколько разводить два канала в стороны от центра (в мировых единицах, 1 тайл = 8f). */
    public float beamSpread = 6f;

    /** Небольшой нахлёст концов штанги (в мировых единицах), чтобы не было зазоров у блока и пилы. */
    public float endOverlap = 2f;
>>>>>>> 77fe84a17f91016823bf355acaca26a19622f42b

    public TextureRegion lengthRegion;
    public TextureRegion topRegionCustom;
    public TextureRegion rotatorTopRegion;
    public TextureRegion rotatorRegion;

    public LaserCrusher(String name) {
        super(name);
        rotate = true;
        hasItems = true;
        hasPower = true;
        update = true;
        solid = true;
    }

    @Override
    public void load() {
        super.load();
        lengthRegion = Core.atlas.find(name + "-leigth");
        topRegionCustom = Core.atlas.find(name + "-top");
        rotatorTopRegion = Core.atlas.find(name + "-rotator-top");
        rotatorRegion = Core.atlas.find(name + "-rotator");
    }

    public class LaserCrusherBuild extends GenericCrafterBuild {
        public Tile[] laneTargets;
        public Item[] laneItems;
        public float drillProgress;
        public float warmup;

        protected void ensureLanes() {
            int count = block != null ? Math.max(1, block.size) : 1;
            if (laneTargets == null || laneTargets.length != count) {
                laneTargets = new Tile[count];
                laneItems = new Item[count];
            }
        }

        /** Перпендикулярное смещение канала: разводим в стороны относительно центра блока. */
        protected float lanePerpOffset(int index) {
            int count = laneTargets.length;
            if (count <= 1) return 0f;
            float t = index / (float) (count - 1); // 0f .. 1f
            float centered = (t - 0.5f) * 2f;        // -1f .. +1f
            return centered * beamSpread;
        }

        /** Координата тайла вдоль оси, перпендикулярной направлению поворота. */
        protected int laneCoord(int index) {
            int dx = Geometry.d4x(rotation);
            int dy = Geometry.d4y(rotation);
            int perpX = -dy;
            int perpY = dx;
            int count = laneTargets.length;

            int baseCoord = (perpX != 0) ? tileX() : tileY();
            if (count == 2) {
                return baseCoord + (index == 0 ? 0 : 1);
            }
            int startOffset = -(count / 2);
            return baseCoord + startOffset + index;
        }

        protected Tile findLaneTarget(int index, Item[] outItem) {
            int dx = Geometry.d4x(rotation);
            int dy = Geometry.d4y(rotation);
            int perpX = -dy;
            int perpY = dx;
            int lane = laneCoord(index);
            int firstStep = block.size / 2 + 1;

            for (int step = 0; step < range; step++) {
                int dist = firstStep + step;
                int tx = (perpX != 0) ? (lane + dx * dist) : (tileX() + dx * dist);
                int ty = (perpY != 0) ? (lane + dy * dist) : (tileY() + dy * dist);

                Tile t = Vars.world.tile(tx, ty);
                if (t == null) break;

                if (t.block() != null && t.block() != Blocks.air) {
                    Item drop = t.block().itemDrop;
                    if (drop != null && drop.hardness <= tier) {
                        outItem[index] = drop;
                        return t;
                    }
                    if (t.solid()) {
                        outItem[index] = null;
                        return t;
                    }
                }
            }

            outItem[index] = null;
            return null;
        }

        protected int activeLanesCount() {
            ensureLanes();
            int count = 0;
            for (int i = 0; i < laneTargets.length; i++) {
                if (laneTargets[i] != null && laneItems[i] != null && items.get(laneItems[i]) < itemCapacity) {
                    count++;
                }
            }
            return count;
        }

        protected Item pickOutputItem() {
            ensureLanes();
            for (int i = 0; i < laneItems.length; i++) {
                Item item = laneItems[i];
                if (item != null && laneTargets[i] != null && items.get(item) < itemCapacity) {
                    return item;
                }
            }
            return null;
        }

        @Override
        public void updateTile() {
            ensureLanes();
            for (int i = 0; i < laneTargets.length; i++) {
                laneTargets[i] = findLaneTarget(i, laneItems);
            }

            int active = activeLanesCount();
            Item outItem = pickOutputItem();

            if (active > 0 && outItem != null && efficiency > 0f) {
                warmup = Mathf.lerpDelta(warmup, 1f, 0.08f);
                float speedScale = active / (float) Math.max(1, laneTargets.length);
                drillProgress += edelta() * warmup * (0.5f + 0.5f * speedScale);

                if (drillProgress >= drillTime) {
                    drillProgress %= drillTime;
                    offload(outItem);
                }
            } else {
                warmup = Mathf.lerpDelta(warmup, 0f, 0.08f);
                drillProgress = 0f;
            }

            if (timer(timerDump, dumpTime) && items.any()) {
                dump();
            }
        }

        @Override
        public boolean shouldConsume() {
            return activeLanesCount() > 0;
        }

        @Override
        public void draw() {
            ensureLanes();
            float angle = rotdeg();
            int dx = Geometry.d4x(rotation);
            int dy = Geometry.d4y(rotation);
            int perpX = -dy;
            int perpY = dx;

            // 1. База блока и -top поверх блока
            Draw.z(Layer.block);
            Draw.rect(block.region, x, y, 0f);

            Draw.z(Layer.block + 0.1f);
            if (topRegionCustom != null && topRegionCustom.found()) {
                Draw.rect(topRegionCustom, x, y, angle);
            }

            if (isPayload()) return;

            float edgeOffset = (block.size * Vars.tilesize) / 2f;
            float halfTile = Vars.tilesize / 2f;

            for (int i = 0; i < laneTargets.length; i++) {
                Tile target = laneTargets[i];
                if (target == null) continue;

                float laneShift = lanePerpOffset(i);

                // Начало штанги: у края блока по направлению поворота + разводка в сторону
                float lsx = x + perpX * laneShift + dx * edgeOffset;
                float lsy = y + perpY * laneShift + dy * edgeOffset;

                // Конец штанги и центр пилы: у края целевой стены с той же разводкой
                float lx = target.worldx() - dx * halfTile + perpX * laneShift;
                float ly = target.worldy() - dy * halfTile + perpY * laneShift;

                float dist = Mathf.dst(lsx, lsy, lx, ly);
                if (dist <= 0.01f) continue;

                // 2. Цельная штанга (-leigth) от края блока до пилы
                Draw.z(Layer.power - 1);
                if (lengthRegion != null && lengthRegion.found()) {
                    float cx = (lsx + lx) / 2f;
                    float cy = (lsy + ly) / 2f;
                    float drawLen = dist + endOverlap;
                    Draw.rect(lengthRegion, cx, cy, drawLen, beamThickness, angle);
                }

                // 3. Крепление/кожух и пила точно на конце штанги (lx, ly)
                Draw.z(Layer.power + 1);
                if (rotatorTopRegion != null && rotatorTopRegion.found()) {
                    Draw.rect(rotatorTopRegion, lx, ly, angle);
                }
                if (rotatorRegion != null && rotatorRegion.found()) {
                    float spin = Time.time * rotateSpeed * (0.25f + 0.75f * warmup);
                    Draw.rect(rotatorRegion, lx, ly, spin);
                }
            }

            Draw.reset();
        }
    }
}