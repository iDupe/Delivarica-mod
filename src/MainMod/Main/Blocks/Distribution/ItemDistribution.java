package MainMod.Main.Blocks.Distribution;

    import mindustry.type.*;
    import mindustry.world.blocks.distribution.*;
    import MainMod.Main.*;

public class ItemDistribution {

    // Предметная логистика | Item distribution
    public static Duct inertialDuct;
    public static Junction inertialJunction;
    public static Router inertialRouter;
    public static BufferedItemBridge inertialBridge;
    public static OverflowGate inertialOverflowGate;
    public static OverflowGate inertialUnderflowGate;
    public static Sorter inertialSorter, inertialInvertedSorter;

    public static void load() {

        // Предметная логистика | Item distribution
        inertialJunction = new Junction("inertial-junction") {{
            requirements(Category.distribution, ItemStack.with(DelivaricaItems.chromium, 4));
            health = 90;
            speed = 26f;
            capacity = 6;
        }};

        inertialBridge = new BufferedItemBridge("inertial-bridge") {{
            requirements(Category.distribution, ItemStack.with(DelivaricaItems.chromium, 12));
            fadeIn = moveArrows = false;
            health = 90;
            range = 4;
            speed = 74f;
            arrowSpacing = 6f;
            bufferCapacity = 14;
            crushFragile = true;
        }};

        inertialDuct = new Duct("inertial-duct") {{
            requirements(Category.distribution, ItemStack.with(DelivaricaItems.chromium, 1));
            health = 90;
            speed = 4f;
            junctionReplacement = inertialJunction;
            bridgeReplacement = inertialBridge;
        }};

        inertialRouter = new Router("inertial-router") {{
            requirements(Category.distribution, ItemStack.with(DelivaricaItems.chromium, 4));
            health = 90;
            speed = 8f;
        }};

        inertialOverflowGate = new OverflowGate("inertial-in") {{
            requirements(Category.distribution, ItemStack.with(DelivaricaItems.chromium, 6));
            health = 90;
            speed = 1f;
        }};

        inertialUnderflowGate = new OverflowGate("inertial-out") {{
            requirements(Category.distribution, ItemStack.with(DelivaricaItems.chromium, 6));
            health = 90;
            speed = 1f;
            invert = true;
        }};

                inertialSorter = new Sorter("inertial-sorter") {{
            requirements(Category.distribution, ItemStack.with(DelivaricaItems.chromium, 4));
            health = 90;
        }};

        inertialInvertedSorter = new Sorter("inertial-asorter") {{
            requirements(Category.distribution, ItemStack.with(DelivaricaItems.chromium, 4));
            health = 90;
            invert = true;
        }};
    }
}
