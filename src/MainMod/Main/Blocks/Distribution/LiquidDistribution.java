package MainMod.Main.Blocks.Distribution;

    import arc.graphics.Color;

    import mindustry.type.*;
    import mindustry.world.blocks.liquid.*;
    import mindustry.world.blocks.production.*;
    import MainMod.Main.*;

public class LiquidDistribution {

    // Жидкостная логистика | Liquid distribution
    public static LiquidRouter liquiTankOne, liquidRouter;
    public static LiquidJunction liquidJunction;
    public static Conduit liquidDuct;
    public static Pump basicPump;

    public static void load() {

        // Жидкостная логистика | Liquid distribution
        liquidJunction = new LiquidJunction("liquid-junction") {{
            requirements(Category.liquid, ItemStack.with(DelivaricaItems.chromium, 4));
            health = 90;
            solid = false;
        }};

        liquidRouter = new LiquidRouter("liquid-router") {{
            requirements(Category.liquid, ItemStack.with(DelivaricaItems.chromium, 6));
            size = 1;
            health = 90;
            liquidCapacity = 20f;
            solid = false;
        }};

        liquidDuct = new Conduit("liquid-duct") {{
            requirements(Category.liquid, ItemStack.with(DelivaricaItems.chromium, 2));
            health = 90;
            liquidCapacity = 16f;
            liquidPressure = 1.05f;
            leaks = false;
            botColor = Color.valueOf("36363c");
            junctionReplacement = liquidJunction;
        }};


        liquiTankOne = new LiquidRouter("liqui-tank-one") {{
            requirements(Category.liquid, ItemStack.with(
                DelivaricaItems.chromium, 30,
                DelivaricaItems.nickel, 20
            ));
            size = 2;
            health = 450;
            liquidCapacity = 700f;
            solid = true;
        }};

                basicPump = new Pump("basic-pump") {{
            requirements(Category.liquid, ItemStack.with(
                DelivaricaItems.chromium, 25,
                DelivaricaItems.nickel, 15
            ));
            size = 2;
            health = 240;
            pumpAmount = 20f / 4f / 60f; 
            liquidCapacity = 40f;
            hasPower = true;
            consumePower(0.5f);
        }};
    }
}
