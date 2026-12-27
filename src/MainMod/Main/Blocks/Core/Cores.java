package MainMod.Main.Blocks.Core;

import mindustry.content.*;
import mindustry.type.*;
import mindustry.world.blocks.storage.*;

import MainMod.Main.DelivaricaUnits;


public class Cores {

    // Ядра | Cores
    public static CoreBlock
        coreReset, coreOff;

    // Сирена | Warning (опционально)
    // public static WarningBlock warning;

    public static void load() {

        // Ядра | Cores
        coreReset = new CoreBlock("coreReset") {{
            requirements(Category.effect, ItemStack.with(Items.copper, 1000, Items.lead, 800));
            alwaysUnlocked = true;
            isFirstTier = true;
            unitType = DelivaricaUnits.side;
            health = 4200;
            itemCapacity = 2000;
            size = 4;
            unitCapModifier = 8;
            drawTeamOverlay = true;
        }};

        coreOff = new CoreBlock("coreOff") {{
            requirements(Category.effect, ItemStack.with(Items.copper, 1000, Items.lead, 800));
            alwaysUnlocked = true;
            isFirstTier = true;
            unitType = DelivaricaUnits.side;
            health = 2400;
            itemCapacity = 1000;
            size = 3;
            unitCapModifier = 4;
            drawTeamOverlay = true;
        }};

        // Сирена | Warning
        // warning = new WarningBlock("warning") {{
        //     requirements(Category.defense, ItemStack.with(DelivaricaItems.chromium, 30, DelivaricaItems.nickel, 15));
        //     health = 400;
        //     size = 1;
        //     alwaysUnlocked = true;
        //     buildVisibility = BuildVisibility.shown;
        // }};
    }
}