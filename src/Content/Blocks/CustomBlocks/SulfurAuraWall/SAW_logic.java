package Content.Blocks.CustomBlocks.SulfurAuraWall;

    import Content.DelivaricaItems;

    import mindustry.type.*;

public class SAW_logic {

    // Аура серы | Sulfur aura
    public static SAW_class
        sulfurWall, sulfurWallBig;

    public static void load() {

        // Аура серы | Sulfur aura
        sulfurWall = new SAW_class("sulfur-wall") {{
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

        sulfurWallBig = new SAW_class("sulfur-wall-big") {{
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
