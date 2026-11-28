package net.extralanterns;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(ExtraLanterns.MODID)
public class ExtraLanterns {
    public static final String MODID = "extralanterns";

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    private static BlockBehaviour.Properties lanternProps() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(3.5F)
                .sound(SoundType.LANTERN)
                .lightLevel(s -> 15)
                .noOcclusion();
    }

    private static RegistryObject<Block> register(String name) {
        RegistryObject<Block> block = BLOCKS.register(name,
                () -> new LanternBlock(lanternProps()));
        ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    public static final RegistryObject<Block> COPPER_LANTERN = register("copper_lantern");
    public static final RegistryObject<Block> GOLD_LANTERN = register("gold_lantern");
    public static final RegistryObject<Block> DIAMOND_LANTERN = register("diamond_lantern");
    public static final RegistryObject<Block> BRASS_LANTERN = register("brass_lantern");
    public static final RegistryObject<Block> ZINC_LANTERN = register("zinc_lantern");
    public static final RegistryObject<Block> ANDESITE_LANTERN = register("andesite_lantern");
    public static final RegistryObject<Block> STEEL_LANTERN = register("steel_lantern");
    public static final RegistryObject<Block> LEAD_LANTERN = register("lead_lantern");
    public static final RegistryObject<Block> NEPTUNIUM_LANTERN = register("neptunium_lantern");
    public static final RegistryObject<Block> SILVER_LANTERN = register("silver_lantern");
    public static final RegistryObject<Block> SAPPHIRE_LANTERN = register("sapphire_lantern");
    public static final RegistryObject<Block> DRAGONSTEEL_FIRE_LANTERN = register("dragonsteel_fire_lantern");
    public static final RegistryObject<Block> DRAGONSTEEL_ICE_LANTERN = register("dragonsteel_ice_lantern");
    public static final RegistryObject<Block> DRAGONSTEEL_LIGHTNING_LANTERN = register("dragonsteel_lightning_lantern");

    public ExtraLanterns() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(bus);
        ITEMS.register(bus);
        bus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.DECORATIONS) {
            ITEMS.getEntries().forEach(e -> event.accept(e.get()));
        }
    }
}
