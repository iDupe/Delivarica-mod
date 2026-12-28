package MainMod.Main.Blocks.Production;

    import MainMod.Blocks.*;
    import arc.graphics.Color;
    import arc.math.Interp;

    import mindustry.content.*;
    import mindustry.type.*;

    import mindustry.world.blocks.production.*;
    import mindustry.world.draw.*;
    import mindustry.world.meta.*;
    import MainMod.Main.*;
    import MainMod.Main.Blocks.CustomBlocks.ElectroarcSmelterBlock;
    import MainMod.Main.Blocks.CustomBlocks.HeavyCleaner;

public class Crafting {

    // Производство | Production
    public static GenericCrafter 
        ramtaniumSmelter, lustriteMixer;

    public static ElectroarcSmelter electroarcSmelter;

    public static RecipeCrafter heavyCleaner;

    public static void load() {

        // Производство | Production
        ramtaniumSmelter = new GenericCrafter("ramtanium-smelter") {{
            requirements(Category.crafting, ItemStack.with(DelivaricaItems.chromium, 90, DelivaricaItems.nickel, 75));
            size = 3;
            health = 800;
            craftTime = 60f;
            hasPower = true;
            consumePower(1f);

            consumeItems(ItemStack.with(DelivaricaItems.nickel, 2, DelivaricaItems.chromium, 1));
            outputItem = new ItemStack(DelivaricaItems.ramtanium, 1);

            drawer = new DrawMulti(
                new DrawRegion("-bottom"),
                new DrawArcSmelt(),
                new DrawDefault()
            );
        }};

        lustriteMixer = new GenericCrafter("lustrite-mixer") {{
            requirements(Category.crafting, ItemStack.with(DelivaricaItems.chromium, 60, DelivaricaItems.nickel, 40));
            size = 3;
            health = 1000;
            craftTime = 120f;
            hasPower = true;
            consumePower(1.2f);

            drawer = new DrawMulti(
                new DrawRegion("-bottom"),
                new DrawParticles() {{
                    color = Color.valueOf("a0abe3");
                    alpha = 0.5f;
                    particleSize = 3f;
                    particles = 10;
                    particleRad = 9f;
                    particleLife = 200f;
                    reverse = true;
                    particleSizeInterp = Interp.one;
                }},
                new DrawRegion("-rotator") {{
                    spinSprite = true;
                    rotateSpeed = 4f;
                }},
                new DrawDefault()
            );

            consumeItems(ItemStack.with(DelivaricaItems.ramtanium, 1, DelivaricaItems.nickel, 2));
            outputItem = new ItemStack(DelivaricaItems.lustrite, 1);
        }};

        ElectroarcSmelterBlock.load();
        electroarcSmelter = ElectroarcSmelterBlock.electroarcSmelter;

        HeavyCleaner.load();
        heavyCleaner = HeavyCleaner.heavyCleaner;
    }
}
