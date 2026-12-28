package Content.Blocks.CustomBlocks.LaserCrusher;

    import Content.DelivaricaItems;

    import mindustry.type.*;

public class LC_logic {

    // дробилка | Crusher
    public static LC_class laserCrusher;

    public static void load() {

        // Дробилка | Crusher
        laserCrusher = new LC_class("distance-crusher") {{
            requirements(Category.production, ItemStack.with(DelivaricaItems.chromium, 50, DelivaricaItems.nickel, 30));
            health = 600;
            size = 2; 
        }};
    }
}
