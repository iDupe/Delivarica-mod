// package MainMod.Blocks;

// import MainMod.AI.WarningAI;
// import arc.util.Nullable;
// import mindustry.entities.Units;
// import mindustry.gen.Building;
// import mindustry.gen.Unit;
// import mindustry.world.Block;
// import mindustry.world.draw.DrawBlock;
// import mindustry.world.draw.DrawDefault;

// import static mindustry.Vars.tilesize;

// public class WarningBlock extends Block {
//     public DrawBlock drawer = new DrawDefault();
    
//     /** Радиус в клетках. */
//     public float range = 30f;
//     /** Интервал сканирования в тиках (60 = 1 сек). */
//     public float scanInterval = 10f;

//     protected final int timerScan = timers++;

//     public WarningBlock(String name) {
//         super(name);
//         update = true;
//         solid = true;
//         size = 1;
//         health = 400;
// }

//     public class WarningBuild extends Building {
//         public @Nullable Unit intruder;

//         public @Nullable Unit validIntruder() {
//             Unit u = intruder;
//             return u != null && u.isValid() && u.within(x, y, range * tilesize) ? u : null;
//         }

//         public boolean alerted() {
//             return validIntruder() != null;
//         }

//         @Override
//         public void draw() {
//             drawer.draw(this);
//         }

//         @Override
//         public void updateTile() {
//             if (!timer(timerScan, scanInterval)) return;

//             // Ищем игрока (игнорируем юнитов ядра, если нужно)
//             Unit target = Units.closestEnemy(team, x, y, range * tilesize, u -> u.isPlayer() || !u.spawnedByCore);

//             if (target != null) {
//                 // Сохраняем в intruder для отрисовки/логики
//                 intruder = target; 
                
//                 // Сзываем всех ВРАГОВ вокруг
//                 Units.nearbyEnemies(team, x, y, range * tilesize, u -> {
//                     if (u.controller() instanceof WarningAI ai) {
//                         // Если у юнита УЖЕ есть наш ИИ, просто обновляем ему цель
//                         ai.setWarning(this);
//                         ai.setChaseTarget(target); // ПЕРЕДАЕМ КОНКРЕТНУЮ ЦЕЛЬ
//                     } else if (!u.isPlayer() && u.team != team) {
//                         // ВАЖНО: не даем этот ИИ игроку и союзникам!
//                         WarningAI ai = new WarningAI();
//                         u.controller(ai);
//                         ai.setWarning(this);
//                         ai.setChaseTarget(target); // ПЕРЕДАЕМ ЦЕЛЬ
//                     }
//                 });
//             } else {
//                 intruder = null;
//             }
//         }
//     }
// }