// package MainMod.AI;

// import MainMod.Blocks.WarningBlock;
// import arc.math.geom.Vec2;
// import arc.util.Interval;
// import arc.util.Nullable;
// import arc.util.Tmp;
// import mindustry.ai.types.GroundAI;
// import mindustry.gen.Teamc;
// import mindustry.gen.Unit;

// import static mindustry.Vars.controlPath;

// public class WarningAI extends GroundAI {
//     protected @Nullable WarningBlock.WarningBuild warning;
//     protected @Nullable Unit savedTarget; // Запоминаем цель
    
//     protected final Interval pathTimer = new Interval(1);
//     protected final Vec2 pathDest = new Vec2();
//     protected boolean pathMove;

//     public void setWarning(WarningBlock.WarningBuild next) {
//         this.warning = next;
//     }

//     // Метод для получения цели от сирены
//     public void setChaseTarget(Unit target) {
//         this.savedTarget = target;
//     }

//     @Override
//     public void updateMovement() {
//         // Если цели нет, но она была сохранена - берем сохраненную
//         Unit chase = savedTarget;
        
//         // Если сирена активна и видит кого-то, обновляем цель
//         if (warning != null && warning.validIntruder() != null) {
//             chase = warning.validIntruder();
//             savedTarget = chase;
//         }

//         // Если цель мертва или исчезла - забываем её
//         if (chase != null && (!chase.isValid() || !chase.isAdded())) {
//             chase = null;
//             savedTarget = null;
//         }

//         // Если цели вообще нет - идем стандартным путем (к ядру игрока)
//         if (chase == null) {
//             warning = null; 
//             super.updateMovement();
//             return;
//         }

//         target = chase;

//         // Атакуем или преследуем
//         if (unit.within(chase, unit.range() * 0.9f)) {
//             faceTarget();
//             return;
//         }

//         if (pathTimer.get(5f)) {
//             var res = controlPath.getPathPosition(unit, Tmp.v1.set(chase.x, chase.y));
//             pathMove = res.move;
//             pathDest.set(res.dest);
//         }

//         if (pathMove) {
//             unit.movePref(Tmp.v2.trns(unit.angleTo(pathDest), prefSpeed()));
//         } else {
//             unit.movePref(Tmp.v2.trns(unit.angleTo(chase), prefSpeed()));
//         }
//         faceTarget();
//     }

//     @Override
//     public Teamc findMainTarget(float x, float y, float range, boolean air, boolean ground) {
//         Unit chase = savedTarget != null && savedTarget.isValid() ? savedTarget : null;
//         if (chase != null && chase.checkTarget(air, ground)) return chase;
//         return super.findMainTarget(x, y, range, air, ground);
//     }
// }