package MainMod.Main.Blocks;

    import arc.graphics.Color;

    import mindustry.world.blocks.environment.*;
    import mindustry.world.meta.*;
    import MainMod.Main.*;

public class Environment {

    // Покрытия пола | Floor tiles
    public static Floor
        redSand, sandrock, obsidian, rindit, smoothRindit,
        drangite, whiteIce, letrite, letriteCrush, whiteSnow,
        avrite, avriteCrush, avriteBrom, bromFloor, bromDeep;

    // Природные стены | Natural walls
    public static StaticWall
        sandrockWall, sandrockWallLarge,
        obsidianWall, obsidianWallLarge,
        rinditWall, rinditWallLarge,
        drangiteWall, drangiteWallLarge,
        whiteIceWall, whiteIceWallLarge,
        letriteWall, letriteWallLarge,
        whiteSnowWall, whiteSnowWallLarge,
        avriteWall, avriteWallLarge,
        redSandWall, redSandWallLarge;

    // Высокие объекты и гейзеры | Tall blocks and vents
    public static TallBlock
        phosphoriteCubes, neotiteCluster, rinditColumn;
    public static SteamVent
        obsidianVent;

    // Декоративные валуны | Decorative boulders
    public static Prop
        obsidianBoulder, rinditBoulder,
        sandrockBoulder, drangiteBoulder,
        letriteBoulder, avriteBoulder;

    // Руды | Ores
    public static OreBlock
        oreChromium, oreNickel,
        oreAvritite, oreBromium;

    public static void load() {

        // Окружение: красный песок | Environment: redsand
        redSand = new Floor("redsand-floor") {{
            variants = 3;
            mapColor = Color.valueOf("6e4535");
        }};

        redSandWall = new StaticWall("red-sand-wall") {{
            variants = 2;
            mapColor = Color.valueOf("c97b5b");
        }};
        redSandWallLarge = new StaticWall("red-sand-wall-large") {{
            variants = 1;
            mapColor = Color.valueOf("c97b5b");
        }};

        // Окружение: песчаник | Environment: sandrock
        sandrock = new Floor("sandrock-floor") {{
            variants = 3;
            mapColor = Color.valueOf("7d7065");
        }};
        sandrockWall = new StaticWall("sandrock-wall") {{
            variants = 2;
            mapColor = Color.valueOf("7d7065");
        }};
        sandrockWallLarge = new StaticWall("sandrock-wall-large") {{
            variants = 1;
            mapColor = Color.valueOf("7d7065");
        }};
        sandrockBoulder = new Prop("sandrock-boulder") {{
            variants = 3;
        }};

        // Окружение: обсидиан | Environment: obsidian
        obsidian = new Floor("obsidian-floor") {{
            variants = 3;
            mapColor = Color.valueOf("2b2b33");
        }};
        obsidianWall = new StaticWall("obsidian-wall") {{
            variants = 2;
            mapColor = Color.valueOf("2b2b33");
        }};
        obsidianWallLarge = new StaticWall("obsidian-wall-large") {{
            variants = 1;
            mapColor = Color.valueOf("2b2b33");
        }};
        obsidianVent = new SteamVent("a-obsidian-vent") {{
            parent = blendGroup = obsidian;
            variants = 2;
            attributes.set(Attribute.steam, 1f);
            attributes.set(Attribute.heat, 1f);
            mapColor = Color.valueOf("2b2b33");
        }};
        obsidianBoulder = new Prop("obsidian-boulder") {{
            variants = 2;
        }};

        // Окружение: риндит и кристаллы | Environment: rindit and crystals
        rindit = new Floor("rindit-floor") {{
            variants = 3;
            mapColor = Color.valueOf("5a5d6b");
        }};
        smoothRindit = new Floor("smooth-rindit-floor") {{
            variants = 3;
            mapColor = Color.valueOf("4e505c");
        }};
        rinditWall = new StaticWall("rindit-wall") {{
            variants = 2;
            mapColor = Color.valueOf("5a5d6b");
        }};
        rinditWallLarge = new StaticWall("rindit-wall-large") {{
            variants = 1;
            mapColor = Color.valueOf("5a5d6b");
        }};
        rinditBoulder = new Prop("rindit-boulder") {{
            variants = 3;
        }};
        rinditColumn = new TallBlock("rindit-column") {{
            variants = 2;
            clipSize = 128f;
        }};

        phosphoriteCubes = new TallBlock("phosphorite-cubes") {{
            variants = 2;
            clipSize = 128f;
            solid = true;
            shadowOffset = -2.5f;
            mapColor = Color.valueOf("d4d4af");
        }};
        neotiteCluster = new TallBlock("neotite-cluster") {{
            variants = 2;
            clipSize = 128f;
            solid = true;
            shadowOffset = -2.5f;
            mapColor = Color.valueOf("404552");
        }};

        // Окружение: дрангит | Environment: drangite
        drangite = new Floor("drangite-floor") {{
            variants = 3;
            mapColor = Color.valueOf("3c3845");
        }};
        drangiteWall = new StaticWall("drangite-wall") {{
            variants = 2;
            mapColor = Color.valueOf("3c3845");
        }};
        drangiteWallLarge = new StaticWall("drangite-wall-large") {{
            variants = 1;
            mapColor = Color.valueOf("3c3845");
        }};
        drangiteBoulder = new Prop("drangite-boulder") {{
            variants = 3;
        }};

        // Окружение: лёд и снег | Environment: ice and snow
        whiteIce = new Floor("white-ice-floor") {{
            variants = 4;
            mapColor = Color.valueOf("e2eaf0");
        }};
        whiteIceWall = new StaticWall("white-ice-wall") {{
            variants = 2;
            mapColor = Color.valueOf("e2eaf0");
        }};
        whiteIceWallLarge = new StaticWall("white-ice-wall-large") {{
            variants = 1;
            mapColor = Color.valueOf("e2eaf0");
        }};

        whiteSnow = new Floor("white-snow") {{
            variants = 3;
            mapColor = Color.valueOf("e2eaf0");
        }};
        whiteSnowWall = new StaticWall("white-snow-wall") {{
            variants = 2;
            mapColor = Color.valueOf("e2eaf0");
        }};
        whiteSnowWallLarge = new StaticWall("white-snow-wall-large") {{
            variants = 1;
            mapColor = Color.valueOf("e2eaf0");
        }};

        // Окружение: летрит | Environment: letrite
        letrite = new Floor("letrite-floor") {{
            variants = 4;
            mapColor = Color.valueOf("5c6963");
        }};
        letriteCrush = new Floor("letrite-floor-crush") {{
            variants = 3;
            mapColor = Color.valueOf("5c6963");
        }};
        letriteWall = new StaticWall("letrite-wall") {{
            variants = 2;
            mapColor = Color.valueOf("5c6963");
        }};
        letriteWallLarge = new StaticWall("letrite-wall-large") {{
            variants = 1;
            mapColor = Color.valueOf("5c6963");
        }};
        letriteBoulder = new Prop("letrite-boulder") {{
            variants = 2;
        }};

        // Окружение: аврит | Environment: avrite
        avrite = new Floor("avrite-floor") {{
            variants = 7;
            mapColor = Color.valueOf("8f947c");
        }};
        avriteCrush = new Floor("avrite-floor-crush") {{
            variants = 4;
            itemDrop = DelivaricaItems.avritite;
            mapColor = Color.valueOf("828770");
        }};
        avriteBrom = new Floor("avrite-floor-brom") {{
            variants = 3;
            liquidDrop = DelivaricaLiquids.bromiumAcid;
            liquidMultiplier = 0.5f;
            mapColor = Color.valueOf("a68d76");
        }};
        avriteWall = new StaticWall("avrite-wall") {{
            variants = 2;
            mapColor = Color.valueOf("8f947c");
            itemDrop = DelivaricaItems.avritite;
        }};
        avriteWallLarge = new StaticWall("avrite-wall-large") {{
            variants = 1;
            mapColor = Color.valueOf("8f947c");
            itemDrop = DelivaricaItems.avritite;
        }};
        avriteBoulder = new Prop("avrite-boulder") {{
            variants = 2;
        }};

        // Окружение: бром | Environment: brom
        bromFloor = new Floor("brom-floor") {{
            variants = 2;
            isLiquid = true;
            liquidDrop = DelivaricaLiquids.bromiumAcid;
            liquidMultiplier = 1f;
            speedMultiplier = 0.65f;
            drownTime = 0f;
            statusDuration = 120f;
            mapColor = Color.valueOf("c48a6c");
        }};

        bromDeep = new Floor("brom-deep") {{
            variants = 2;
            isLiquid = true;
            liquidDrop = DelivaricaLiquids.bromiumAcid;
            liquidMultiplier = 1.5f;
            speedMultiplier = 0.45f;
            drownTime = 300f;
            statusDuration = 180f;
            mapColor = Color.valueOf("a86d51");
        }};

        // Руды | Ores
        oreChromium = new OreBlock("chromium-ore", DelivaricaItems.chromium) {{
            variants = 3;
            oreDefault = true;
            oreThreshold = 0.81f;
            oreScale = 23.47f;
        }};
        oreNickel = new OreBlock("nickel-ore", DelivaricaItems.nickel) {{
            variants = 3;
            oreDefault = true;
            oreThreshold = 0.83f;
            oreScale = 24.5f;
        }};
    }
}