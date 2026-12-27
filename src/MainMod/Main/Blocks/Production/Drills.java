package MainMod.Main.Blocks.Production;

import mindustry.content.*;
import mindustry.type.*;
import mindustry.world.blocks.production.*;

import MainMod.Main.DelivaricaItems;

public class Drills {

    // Буры | Drills
    public static Drill mechanicalDrill;

    public static void load() {

        mechanicalDrill = new Drill("mechanical-drill") {{
            requirements(Category.production, ItemStack.with(DelivaricaItems.chromium, 12));
            tier = 2;
            drillTime = 30;
            size = 2;
            drawMineItem = true;
            consumeLiquid(Liquids.water, 0.05f).boost();
        }};
    }
}