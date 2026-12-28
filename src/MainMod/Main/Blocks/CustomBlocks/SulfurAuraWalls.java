package MainMod.Main.Blocks.CustomBlocks;

    import MainMod.Blocks.*;
    import mindustry.type.*;
    import mindustry.world.meta.*;
    import MainMod.Main.*;

public class SulfurAuraWalls {

    // Аура серы | Sulfur aura
    public static SulfurAuraWall
        sulfurWall, sulfurWallBig;

    public static void load() {

        // Аура серы | Sulfur aura
        sulfurWall = new SulfurAuraWall("sulfur-wall") {{
            requirements(Category.defense, ItemStack.with(
                DelivaricaItems.chromium, 8,
                DelivaricaItems.avritite, 6
            ));
            health = 1100;
            armor = 6f;
            size = 1;
            auraRadius = 5f * 8f;
            statusDuration = 90f;
            auraInterval = 20f;
        }};

        sulfurWallBig = new SulfurAuraWall("sulfur-wall-big") {{
            requirements(Category.defense, ItemStack.with(
                DelivaricaItems.chromium, 32,
                DelivaricaItems.avritite, 24
            ));
            health = 4400;
            armor = 10f;
            size = 2;
            auraRadius = 7f * 8f;
            statusDuration = 120f;
            auraInterval = 20f;
        }};
    }
}
