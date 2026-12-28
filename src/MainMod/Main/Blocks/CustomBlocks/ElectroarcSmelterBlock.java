package MainMod.Main.Blocks.CustomBlocks;

    import MainMod.Blocks.*;
    import mindustry.type.*;
    import mindustry.world.draw.*;
    import mindustry.world.meta.*;
    import MainMod.Main.*;

public class ElectroarcSmelterBlock {

    // Производство | Production
    public static ElectroarcSmelter electroarcSmelter;

    public static void load() {

        electroarcSmelter = new ElectroarcSmelter("electroarc-smelter") {{
            requirements(Category.crafting, ItemStack.with(
                DelivaricaItems.chromium, 90,
                DelivaricaItems.nickel, 70,
                DelivaricaItems.lustrite, 40,
                DelivaricaItems.triptonite, 40
            ));
            size = 4;
            health = 1600;
            craftTime = 60f;
            hasPower = true;
            hasItems = true;
            hasLiquids = true;
            itemCapacity = 20;
            liquidCapacity = 40f;

            consumePower(3f);
            consumeLiquid(DelivaricaLiquids.bromiumAcid, 5f / 60f);
            consumeItems(ItemStack.with(
                DelivaricaItems.chromium, 5,
                DelivaricaItems.lustrite, 1,
                DelivaricaItems.triptonite, 2
            ));

            outputItem = new ItemStack(DelivaricaItems.steel, 2);

            smokeOffsetX = 10.5f;
            smokeOffsetY = 0f;
            smokeInterval = 8f;

            drawer = new DrawMulti(
                new DrawRegion("-bottom"),
                new DrawCrucibleFlame(),
                new ElectroarcSmelter.DrawVerticalMover("-mover", 2.2f, 0.22f),
                new DrawDefault()
            );
        }};
    }
}
