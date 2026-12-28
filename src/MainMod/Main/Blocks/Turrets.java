package MainMod.Main.Blocks;

    import MainMod.Bullets.SlowFieldBulletType;
    import arc.graphics.Color;

    import mindustry.content.*;
    import mindustry.type.*;

    import mindustry.entities.bullet.*;
    import mindustry.entities.part.*;
    import mindustry.entities.pattern.*;
    import mindustry.gen.*;
    import mindustry.world.blocks.defense.turrets.*;
    import mindustry.world.draw.*;
    import MainMod.Main.*;

public class Turrets {

    // Турели | Turrets
    public static ItemTurret 
        range, hawk, concussion;
    public static PowerTurret
        discharge, anemia;

    public static void load() {

        // Турели | Turrets
        range = new ItemTurret("range") {{
            requirements(Category.turret, ItemStack.with(
                DelivaricaItems.chromium, 45
            ));
            size = 2;
            health = 420;
            range = 160f;
            reload = 30f;
            recoil = 1.5f;
            recoils = 2;
            rotateSpeed = 6f;
            shootSound = Sounds.shoot;

            shoot = new ShootAlternate() {{
                spread = 3.5f;
            }};

            drawer = new DrawTurret("delivarica-") {{
                parts.add(
                    new RegionPart("-barrel-l") {{
                        progress = PartProgress.recoil;
                        under = true;
                        moveY = -2.5f;
                        recoilIndex = 0;
                    }},
                    new RegionPart("-barrel-r") {{
                        progress = PartProgress.recoil;
                        under = true;
                        moveY = -2.5f;
                        recoilIndex = 1;
                    }}
                );
            }};

            ammo(
                DelivaricaItems.chromium, new BasicBulletType(5f, 22) {{
                    sprite = "shell";
                    width = 9f;
                    height = 12f;
                    lifetime = 32f;
                    ammoMultiplier = 3;
                    backColor = Color.valueOf("948f99");
                    frontColor = Color.white;
                }},
                DelivaricaItems.ramtanium, new BasicBulletType(5f, 45) {{
                    sprite = "shell";
                    width = 10f;
                    height = 14f;
                    lifetime = 32f;
                    ammoMultiplier = 2;
                    pierceCap = 2;
                    pierceArmor = true;
                    armorMultiplier = 1.5f;
                    backColor = Color.valueOf("b8c6ae");
                    frontColor = Color.white;
                }}
            );
        }};

        hawk = new ItemTurret("hawk") {{
            requirements(Category.turret, ItemStack.with(
                DelivaricaItems.chromium, 60
            ));
            size = 2;
            health = 720;
            range = 120f;
            reload = 60f;
            recoil = 1.5f;
            recoils = 2;
            rotateSpeed = 4f;
            shootSound = Sounds.shootSpectre;

            // Бьёт только по наземным целям | Targets ground units only
            targetAir = false;

            shoot = new ShootAlternate() {{
                spread = 3.5f;
            }};

            drawer = new DrawTurret("delivarica-") {{
                parts.add(
                    new RegionPart("-blade-l") {{
                        progress = PartProgress.recoil;
                        under = true;
                        moveY = -2.5f;
                        recoilIndex = 0;
                    }},
                    new RegionPart("-blade-r") {{
                        progress = PartProgress.recoil;
                        under = true;
                        moveY = -2.5f;
                        recoilIndex = 1;
                    }}
                );
            }};

            ammo(
                DelivaricaItems.nickel, new BasicBulletType(5f, 30) {{
                    sprite = "bullet";
                    width = 12f;
                    height = 16f;
                    lifetime = 24f;
                    ammoMultiplier = 2;
                    knockback = 1.2f;
                    collidesAir = false;
                    backColor = Color.valueOf("6d7885");
                    frontColor = Color.white;
                }}
            );
        }};

        concussion = new ItemTurret("concussion") {{
            requirements(Category.turret, ItemStack.with(
                DelivaricaItems.chromium, 70, DelivaricaItems.nickel, 40
            ));
            size = 2;
            health = 520;
            range = 80f;
            reload = 55f;
            recoil = 1.2f;
            rotateSpeed = 5f;
            shootSound = Sounds.shootArtillerySmall;
            ammoPerShot = 2;

            shoot.shots = 5;
            shoot.shotDelay = 0f;
            inaccuracy = 12f;

            ammo(
                DelivaricaItems.nickel, new BasicBulletType(5f, 10) {{
                    sprite = "bullet";
                    width = 8f;
                    height = 10f;
                    lifetime = 16f;
                    trailLength = 15;
                    trailWidth = 2f;
                    trailColor = Color.gray;
                    backColor = Color.valueOf("6d7885");
                    frontColor = Color.white;
                    hitEffect = Fx.hitBulletColor;
                    despawnEffect = Fx.none;
                    ammoMultiplier = 4f;
                }},

                DelivaricaItems.sulfur, new BasicBulletType(5f, 15) {{
                    sprite = "bullet";
                    width = 8f;
                    height = 10f;
                    lifetime = 16f;
                    trailLength = 15;
                    trailWidth = 2f;
                    trailColor = Color.valueOf("dede6c");
                    backColor = Color.valueOf("8a7a20");
                    frontColor = Color.valueOf("e8d45a");
                    hitEffect = Fx.hitBulletColor;
                    despawnEffect = Fx.none;
                    status = DelivaricaStatusEffects.inSulfur;
                    statusDuration = 60f * 8f;
                    ammoMultiplier = 3f;
                }},

                DelivaricaItems.lustrite, new BasicBulletType(5.5f, 25) {{
                    sprite = "bullet";
                    width = 8f;
                    height = 10f;
                    lifetime = 14.55f;
                    trailLength = 18;
                    trailWidth = 2.2f;
                    trailColor = Color.valueOf("8e94cc");
                    backColor = Color.valueOf("5a4a9a");
                    frontColor = Color.valueOf("c8cff2");
                    hitEffect = Fx.hitBulletColor;
                    despawnEffect = Fx.none;
                    reloadMultiplier = 0.7f;
                }}
            );
        }};

        discharge = new PowerTurret("discharge") {{
            requirements(Category.turret, ItemStack.with(
                DelivaricaItems.chromium, 85,
                DelivaricaItems.nickel, 60,
                DelivaricaItems.lustrite, 35,
                DelivaricaItems.triptonite, 25
            ));
            size = 3;
            health = 1150;
            range = 176f;
            reload = 55f;
            recoil = 1.5f;
            rotateSpeed = 4.5f;
            shootSound = Sounds.shootLancer;
            hasPower = true;
            consumePower(4.5f);

            drawer = new DrawTurret("delivarica-") {{
                parts.add(
                    new RegionPart("-tap") {{
                        progress = PartProgress.recoil;
                        under = false;
                        moveY = -2.5f;
                    }},
                    new RegionPart("-wing-l") {{
                        progress = PartProgress.recoil;
                        under = true;
                        moveY = 2.5f;
                    }},
                    new RegionPart("-wing-r") {{
                        progress = PartProgress.recoil;
                        under = true;
                        moveY = 2.5f;
                    }}
                );
            }};

            shootType = new LaserBulletType(85f) {{
                length = 180f;
                width = 14f;
                lifetime = 18f;
                colors = new Color[]{
                    Color.valueOf("5a8fa6").a(0.55f),
                    Color.valueOf("9ecbd9"),
                    Color.white
                };
                hitEffect = Fx.hitLancer;
                shootEffect = Fx.shockwave;
                smokeEffect = Fx.shootSmallSmoke;

                // Дополнительные молнии вдоль луча
                lightningSpacing = 28f;
                lightningLength = 5;
                lightningLengthRand = 4;
                lightningDamage = 18f;
                lightningColor = Color.valueOf("9ecbd9");
            }};
        }};

        anemia = new PowerTurret("anemia") {{
            requirements(Category.turret, ItemStack.with(
                DelivaricaItems.chromium, 80,
                DelivaricaItems.nickel, 55,
                DelivaricaItems.lustrite, 30,
                DelivaricaItems.triptonite, 25
            ));
            size = 3;
            health = 1050;
            range = 168f;
            reload = 50f;
            recoil = 1.5f;
            rotateSpeed = 4.5f;
            shootSound = Sounds.shootMissile;

            hasPower = true;
            hasLiquids = true;
            liquidCapacity = 30f;
            consumePower(4f);
            consumeLiquid(DelivaricaLiquids.bromiumAcid, 6f / 60f);

            drawer = new DrawTurret("delivarica-") {{
                parts.add(
                    new RegionPart("-gunpoint") {{
                        progress = PartProgress.recoil;
                        under = false;
                        moveY = -2.5f;
                    }},
                    new RegionPart("-heatsink") {{
                        progress = PartProgress.recoil;
                        under = true;
                        moveY = -2f;
                    }},
                    new RegionPart("-wings") {{
                        progress = PartProgress.recoil;
                        under = true;
                        moveY = 2.5f;
                    }}
                );
            }};

            shootType = new SlowFieldBulletType(4.5f, 38f) {{
                fieldRadius = 5f * 8f;
                slowDuration = 60f * 3f;
                slowStatus = DelivaricaStatusEffects.deepSlow;
                hitEffect = Fx.hitBulletColor;
                shootEffect = Fx.shootSmall;
                smokeEffect = Fx.shootSmallSmoke;
            }};
        }};
    }
}
