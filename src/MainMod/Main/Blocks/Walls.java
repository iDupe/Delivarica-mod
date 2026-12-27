package MainMod.Main.Blocks;

    import mindustry.type.*;
    import mindustry.world.blocks.defense.*;

    import MainMod.Main.DelivaricaItems;

public class Walls {

    public static Wall
        chromiumWall, chromiumWallBig;

    public static void load() {

        chromiumWall = new Wall("chromium-wall") {{
            requirements(Category.defense, ItemStack.with(DelivaricaItems.chromium, 6));
            health = 600;
            size = 1;
        }};

        chromiumWallBig = new Wall("chromium-wall-big") {{
            requirements(Category.defense, ItemStack.with(DelivaricaItems.chromium, 24));
            health = 2400;
            size = 2;
        }};
    }
}
