package MainMod.Main.Blocks.CustomBlocks;

    import MainMod.Blocks.*;
    import mindustry.type.*;
    import MainMod.Main.*;

public class XNodeBlock {

    // Энергетика | Power
    public static xNode xNode;

    public static void load() {

        xNode = new xNode("x-node") {{
            requirements(Category.power, ItemStack.with(DelivaricaItems.chromium, 12));
            consumesPower = outputsPower = true;
            health = 40;
            range = 6;
            fogRadius = 1;
            researchCost = ItemStack.with(DelivaricaItems.chromium, 12);
            crushFragile = true;
            consumePowerBuffered(500f);
        }};
    }
}