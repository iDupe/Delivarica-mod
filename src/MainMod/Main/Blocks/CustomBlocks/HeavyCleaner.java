package MainMod.Main.Blocks.CustomBlocks;

    import MainMod.Blocks.*;
    import mindustry.content.*;
    import mindustry.type.*;
    import mindustry.world.draw.*;
    import mindustry.world.meta.*;
    import MainMod.Main.*;

public class HeavyCleaner {

    // Производство | Production
    public static RecipeCrafter heavyCleaner;

    public static void load() {

        heavyCleaner = new RecipeCrafter("heavy-cleaner") {{
            requirements(Category.crafting, ItemStack.with(
                DelivaricaItems.chromium, 100,
                DelivaricaItems.nickel, 80,
                DelivaricaItems.ramtanium, 30
            ));
            size = 3;
            health = 900;
            hasPower = true;
            hasLiquids = true;
            liquidCapacity = 40f;
            consumePower(1f);

            // Список рецептов | Recipe list
            recipes.add(
                new CraftRecipe(
                    ItemStack.with(DelivaricaItems.avritite, 3),
                    new LiquidStack(DelivaricaLiquids.bromiumAcid, 10f / 60f),
                    new ItemStack(DelivaricaItems.sulfur, 1),
                    180f
                )
            );

            craftEffect = Fx.pulverizeMedium;
            updateEffect = Fx.none;

            drawer = new DrawMulti(
                new DrawRegion("-bottom"),
                new DrawLiquidRegion(DelivaricaLiquids.bromiumAcid) {{
                    suffix = "-liquid";
                }},
                new DrawDefault()
            );
        }};
    }
}
