package Content.Blocks.CustomBlocks.xNode;

    import Content.DelivaricaItems;

    import mindustry.type.*;

public class XN_logic {

    // Энергетика | Power
    public static XN_class xNode;

    public static void load() {

        xNode = new XN_class("x-node") {{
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