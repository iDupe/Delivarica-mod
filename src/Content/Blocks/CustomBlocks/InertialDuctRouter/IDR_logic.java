package Content.Blocks.CustomBlocks.InertialDuctRouter;

    import mindustry.world.blocks.distribution.*;

// Кастомный маршрутизатор каналов | Custom duct router
public class IDR_logic extends DuctRouter {
    public IDR_logic() {
        super("inertial-router");
    }

    @Override
    public void load() {
        super.load();
        topRegion = region;
    }
}
