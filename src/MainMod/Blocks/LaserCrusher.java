package MainMod.Blocks;

import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.math.geom.Geometry;
import arc.math.geom.Intersector;
import arc.math.geom.Point2;
import arc.util.Time;
import mindustry.Vars;
import mindustry.graphics.Layer;
import mindustry.world.Tile;
import mindustry.world.blocks.production.BeamDrill;

public class LaserCrusher extends BeamDrill {
    
    // Загружаем все наши текстуры
    public TextureRegion lengthRegion;
    public TextureRegion topRegionCustom;      // Твоя верхняя часть (может быть креплением у пилы)
    public TextureRegion rotatorTopRegion;     // Крепление у блока
    public TextureRegion rotatorRegion;        // Вращающиеся лезвия

    public LaserCrusher(String name) {
        super(name);
        range = 5;           
        tier = 4;            
        drillTime = 240f;    
        laserWidth = 0f; // Отключаем стандартный лазер
    }

    @Override
    public void load() {
        super.load();
        // Ищем файлы. Не забываем про опечатку в названии твоего файла (-leigth)
        lengthRegion = Core.atlas.find(name + "-leigth");
        topRegionCustom = Core.atlas.find(name + "-top");
        rotatorTopRegion = Core.atlas.find(name + "-rotator-top");
        rotatorRegion = Core.atlas.find(name + "-rotator");
    }

    public class LaserCrusherBuild extends BeamDrillBuild {
        @Override
        public void draw() {
            // 1. Рисуем базу
            Draw.rect(block.region, x, y);
            
            if (isPayload()) return;

            int ts = Vars.tilesize;

            for (int i = 0; i < block.size; i++) {
                Tile face = facing[i];
                if (face == null) continue;

                Point2 p = lasers[i];
                // Координаты стены (конца трубы)
                float lx = face.worldx() - (Geometry.d4x(rotation) / 2f) * ts;
                float ly = face.worldy() - (Geometry.d4y(rotation) / 2f) * ts;
                // Координаты блока (начала трубы)
                float lsx = (p.x - Geometry.d4x(rotation) / 2f) * ts;
                float lsy = (p.y - Geometry.d4y(rotation) / 2f) * ts;

                float myLength = Mathf.dst(lsx, lsy, lx, ly);
                boolean shouldDraw = true;

                // Логика пересечения (оставляем как была)
                for (int dx = -range; dx <= range; dx++) {
                    for (int dy = -range; dy <= range; dy++) {
                        if (dx == 0 && dy == 0) continue;
                        Tile otherTile = Vars.world.tile(tileX() + dx, tileY() + dy);
                        if (otherTile != null && otherTile.build instanceof LaserCrusherBuild other) {
                            for (int j = 0; j < other.block.size; j++) {
                                Tile otherFace = other.facing[j];
                                if (otherFace == null) continue;
                                Point2 op = other.lasers[j];
                                float olx = otherFace.worldx() - (Geometry.d4x(other.rotation) / 2f) * ts;
                                float oly = otherFace.worldy() - (Geometry.d4y(other.rotation) / 2f) * ts;
                                float olsx = (op.x - Geometry.d4x(other.rotation) / 2f) * ts;
                                float olsy = (op.y - Geometry.d4y(other.rotation) / 2f) * ts;
                                float otherLength = Mathf.dst(olsx, olsy, olx, oly);

                                if (Intersector.intersectSegments(lsx, lsy, lx, ly, olsx, olsy, olx, oly, null) && otherLength < myLength) {
                                    shouldDraw = false;
                                    break;
                                }
                            }
                        }
                        if (!shouldDraw) break;
                    }
                    if (!shouldDraw) break;
                }

                if (shouldDraw) {
                    // Угол наклона трубы
                    float angle = Mathf.angle(lx - lsx, ly - lsy);
                    float tubeThickness = 8f; 

                    // --- СЛОЙ 1: Сама труба (самая нижняя) ---
                    Draw.z(Layer.power - 1); // Задаем базовый низкий слой
                    if (lengthRegion != null && lengthRegion.found()) {
                        Draw.rect(lengthRegion, (lsx + lx) / 2f, (lsy + ly) / 2f, myLength, tubeThickness, angle);
                    }

                    // --- СЛОЙ 2: Крепление у БЛОКА (top) ---
                    Draw.z(Layer.power); // Чуть повыше трубы
                    if (topRegionCustom != null && topRegionCustom.found()) {
                        Draw.rect(topRegionCustom, lsx, lsy, angle);
                    }

                    // --- СЛОЙ 3: Крепление у СТЕНЫ (top) ---
                    // Рисуем его на том же слое, что и первое крепление
                    if (topRegionCustom != null && topRegionCustom.found()) {
                        Draw.rect(topRegionCustom, lx, ly, angle + 180f);
                    }

                    // --- СЛОЙ 4: Пила (rotator) ---
                    Draw.z(Layer.power + 1); // Еще выше, чтобы быть поверх креплений
                    if (rotatorRegion != null && rotatorRegion.found()) {
                        float spin = Time.time * 3f;
                        // Если у тебя есть "кожух" для пилы (rotator-top), его можно нарисовать ЗДЕСЬ, до пилы.
                        if (rotatorTopRegion != null && rotatorTopRegion.found()) {
                             Draw.rect(rotatorTopRegion, lx, ly, angle);
                        }
                        // А это сама крутящаяся пила
                        Draw.rect(rotatorRegion, lx, ly, angle + spin);
                    }

                    Draw.reset();
                }
            }
        }
    }
}