package MainMod.Main.Blocks.CustomBlocks;

    import MainMod.Blocks.*;
    import mindustry.type.*;
    import mindustry.world.meta.*;
    import MainMod.Main.*;

public class LaserCrusherBlock {

    // дробилка | Crusher
    public static LaserCrusher laserCrusher;

    public static void load() {

        // Дробилка | Crusher
        laserCrusher = new LaserCrusher("distance-crusher") {{
            requirements(Category.production, ItemStack.with(DelivaricaItems.chromium, 50, DelivaricaItems.nickel, 30));
            health = 600;
            size = 2; 
        }};
    }
}
