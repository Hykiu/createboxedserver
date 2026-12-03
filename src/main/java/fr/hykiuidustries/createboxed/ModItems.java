package fr.hykiuidustries.createboxed;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateBoxed.MOD_ID);

    public static final DeferredItem<Item> GEODE = ITEMS.registerSimpleItem("geode", new Item.Properties());

    public static final DeferredItem<Item> RAW_BRASS_NUGGET_ORE = ITEMS.registerSimpleItem("raw_brass_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_DIAMOND_NUGGET_ORE = ITEMS.registerSimpleItem("raw_diamond_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_EMERALD_NUGGET_ORE = ITEMS.registerSimpleItem("raw_emerald_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_IRON_NUGGET_ORE = ITEMS.registerSimpleItem("raw_iron_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_GOLD_NUGGET_ORE = ITEMS.registerSimpleItem("raw_gold_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_COPPER_NUGGET_ORE = ITEMS.registerSimpleItem("raw_copper_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_ZINC_NUGGET_ORE = ITEMS.registerSimpleItem("raw_zinc_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_LAPIS_NUGGET_ORE = ITEMS.registerSimpleItem("raw_lapis_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_QUARTZ_NUGGET_ORE = ITEMS.registerSimpleItem("raw_quartz_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_ROSE_GOLD_NUGGET_ORE = ITEMS.registerSimpleItem("raw_rose_gold_nugget_ore", new Item.Properties());

    public static final DeferredItem<Item> RAW_BRASS_CHUNK_ORE = ITEMS.registerSimpleItem("raw_brass_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_DIAMOND_CHUNK_ORE = ITEMS.registerSimpleItem("raw_diamond_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_EMERALD_CHUNK_ORE = ITEMS.registerSimpleItem("raw_emerald_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_IRON_CHUNK_ORE = ITEMS.registerSimpleItem("raw_iron_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_GOLD_CHUNK_ORE = ITEMS.registerSimpleItem("raw_gold_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_COPPER_CHUNK_ORE = ITEMS.registerSimpleItem("raw_copper_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_ZINC_CHUNK_ORE = ITEMS.registerSimpleItem("raw_zinc_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_LAPIS_CHUNK_ORE = ITEMS.registerSimpleItem("raw_lapis_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_QUARTZ_CHUNK_ORE = ITEMS.registerSimpleItem("raw_quartz_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> RAW_ROSE_GOLD_CHUNK_ORE = ITEMS.registerSimpleItem("raw_rose_gold_chunk_ore", new Item.Properties());

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}