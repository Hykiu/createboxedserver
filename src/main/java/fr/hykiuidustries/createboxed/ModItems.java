package fr.hykiuidustries.createboxed;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateBoxed.MOD_ID);

    public static final DeferredItem<Item> BRASS_NUGGET_ORE = ITEMS.registerSimpleItem("brass_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> DIAMOND_NUGGET_ORE = ITEMS.registerSimpleItem("diamond_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> EMERALD_NUGGET_ORE = ITEMS.registerSimpleItem("emerald_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> IRON_NUGGET_ORE = ITEMS.registerSimpleItem("iron_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> GOLD_NUGGET_ORE = ITEMS.registerSimpleItem("gold_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> COPPER_NUGGET_ORE = ITEMS.registerSimpleItem("copper_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> ZINC_NUGGET_ORE = ITEMS.registerSimpleItem("zinc_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> LAPIS_NUGGET_ORE = ITEMS.registerSimpleItem("lapis_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> QUARTZ_NUGGET_ORE = ITEMS.registerSimpleItem("quartz_nugget_ore", new Item.Properties());
    public static final DeferredItem<Item> ROSE_GOLD_NUGGET_ORE = ITEMS.registerSimpleItem("rose_gold_nugget_ore", new Item.Properties());

    public static final DeferredItem<Item> BRASS_CHUNK_ORE = ITEMS.registerSimpleItem("brass_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> DIAMOND_CHUNK_ORE = ITEMS.registerSimpleItem("diamond_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> EMERALD_CHUNK_ORE = ITEMS.registerSimpleItem("emerald_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> IRON_CHUNK_ORE = ITEMS.registerSimpleItem("iron_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> GOLD_CHUNK_ORE = ITEMS.registerSimpleItem("gold_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> COPPER_CHUNK_ORE = ITEMS.registerSimpleItem("copper_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> ZINC_CHUNK_ORE = ITEMS.registerSimpleItem("zinc_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> LAPIS_CHUNK_ORE = ITEMS.registerSimpleItem("lapis_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> QUARTZ_CHUNK_ORE = ITEMS.registerSimpleItem("quartz_chunk_ore", new Item.Properties());
    public static final DeferredItem<Item> ROSE_GOLD_CHUNK_ORE = ITEMS.registerSimpleItem("rose_gold_chunk_ore", new Item.Properties());

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}