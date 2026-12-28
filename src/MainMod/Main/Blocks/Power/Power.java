package MainMod.Main.Blocks.Power;

    import MainMod.Blocks.*;
    import mindustry.content.*;
    import mindustry.gen.*;
    import mindustry.type.*;
    import mindustry.world.blocks.power.*;
    import mindustry.world.draw.*;
    import mindustry.world.meta.*;
    import MainMod.Main.*;
    import MainMod.Main.Blocks.CustomBlocks.*;

public class Power {

    // Энергетика | Power
    public static ThermalGenerator mawTurbine;
    public static xNode xNode;

    public static void load() {

        // Энергетика | Power
        mawTurbine = new ThermalGenerator("vent-turbine") {{
            requirements(Category.power, ItemStack.with(DelivaricaItems.chromium, 40, DelivaricaItems.tantalum, 20));

            attribute = Attribute.steam;
            displayEfficiency = false;
            ambientSound = Sounds.loopHum;
            ambientSoundVolume = 0.06f;
            minEfficiency = 9f - 0.0001f;
            displayEfficiencyScale = 1f / 9f;

            size = 3;
            health = 500;
            powerProduction = 4f / 9f;
            generateEffect = Fx.turbinegenerate;
            effectChance = 0.05f;

            drawer = new DrawMulti(
                new DrawDefault(),
                new DrawRegion("-rotator") {{
                    spinSprite = true;
                    rotateSpeed = 4f;
                }},
                new DrawRegion("-top")
            );
        }};

        XNodeBlock.load();
        xNode = XNodeBlock.xNode;
    }
}
