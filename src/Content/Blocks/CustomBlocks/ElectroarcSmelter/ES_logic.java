package Content.Blocks.CustomBlocks.ElectroarcSmelter;

    import Content.DelivaricaItems;
    import Content.DelivaricaLiquids;

    import mindustry.type.*;
    import mindustry.world.draw.*;

public class ES_logic {

    // Производство | Production
    public static ES_class electroarcSmelter;

    public static void load() {

        electroarcSmelter = new ES_class("electroarc-smelter") {{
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
                new ES_class.DrawVerticalMover("-mover", 2.2f, 0.22f),
                new DrawDefault()
            );
        }};
    }
}
