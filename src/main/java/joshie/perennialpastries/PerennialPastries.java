package joshie.perennialpastries;

import joshie.perennialpastries.blocks.TallCakeBlock;
import joshie.perennialpastries.blocks.ShortCakeBlock;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


#if FABRIC
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
    import net.fabricmc.api.ClientModInitializer;
    import net.fabricmc.api.ModInitializer;
    #if mc >= 215
    #elif after_21_1
    #endif
    #if current_20_1
    #endif
#endif

#if FORGE
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
#endif


#if NEO
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.*;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.registries.DeferredRegister;
#endif


#if FORGELIKE
@Mod("perennial_pastries")
#endif
public class PerennialPastries #if FABRIC implements ModInitializer, ClientModInitializer #endif
{
    public static final String MODNAME = "Perennial Pastries";
    public static final String ID = "perennial_pastries";
    public static final Logger LOGGER = LogManager.getLogger(MODNAME);

    private static final FoodProperties PIE_FOOD_PROPERTIES = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.3F)
            .build();

    private static BlockBehaviour.Properties cakeProps() {
        return BlockBehaviour.Properties.of()
                .strength(0.5F)
                .sound(SoundType.WOOL);
    }

    #if FABRIC
    public static final Block CHILLED_CAKE_BLOCK =
            new TallCakeBlock(cakeProps().setId(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(ID, "chilled_cake"))));

    public static final Item CHILLED_CAKE_ITEM =
            new BlockItem(CHILLED_CAKE_BLOCK, new Item.Properties().setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ID, "chilled_cake"))));

    public static final Block SPICED_CAKE_BLOCK =
            new ShortCakeBlock(cakeProps().setId(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(ID, "spiced_cake"))));

    public static final Item SPICED_CAKE_ITEM =
            new BlockItem(SPICED_CAKE_BLOCK, new Item.Properties().setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ID, "spiced_cake"))));

    public static final Item SPICED_PUMPKIN_PIE =
            new Item(new Item.Properties().food(PIE_FOOD_PROPERTIES).setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ID, "spiced_pumpkin_pie"))));

    public static final Item CHILLED_PUMPKIN_PIE =
            new Item(new Item.Properties().food(PIE_FOOD_PROPERTIES).setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ID, "chilled_pumpkin_pie"))));
    #endif

    #if NEO
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ID);
    public static final DeferredRegister.Items  ITEMS  = DeferredRegister.createItems(ID);
    public static final DeferredBlock<Block> CHILLED_CAKE_BLOCK =
        BLOCKS.register("chilled_cake", () -> new TallCakeBlock(cakeProps().setId(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(ID, "chilled_cake")))));

    public static final DeferredItem<BlockItem> CHILLED_CAKE_ITEM =
        ITEMS.registerSimpleBlockItem("chilled_cake", CHILLED_CAKE_BLOCK);

    public static final DeferredBlock<Block> SPICED_CAKE_BLOCK =
        BLOCKS.register("spiced_cake", () -> new ShortCakeBlock(cakeProps().setId(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(ID, "spiced_cake")))));

    public static final DeferredItem<BlockItem> SPICED_CAKE_ITEM =
        ITEMS.registerSimpleBlockItem("spiced_cake", SPICED_CAKE_BLOCK);

    public static final DeferredItem<Item> SPICED_PUMPKIN_PIE =
        ITEMS.register("spiced_pumpkin_pie", () -> new Item(new Item.Properties().food(PIE_FOOD_PROPERTIES).setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ID, "spiced_pumpkin_pie")))));

    public static final DeferredItem<Item> CHILLED_PUMPKIN_PIE =
        ITEMS.register("chilled_pumpkin_pie", () -> new Item(new Item.Properties().food(PIE_FOOD_PROPERTIES).setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ID, "chilled_pumpkin_pie")))));
    #endif

    public PerennialPastries(#if NEO IEventBus modEventBus, ModContainer modContainer #endif) {
        #if NEO
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addToCreativeTabs);
        #endif
    }


    #if FABRIC @Override #endif
    public void onInitialize() {
        #if FABRIC
        Registry.register(
                BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(ID, "chilled_cake"),
                CHILLED_CAKE_BLOCK
        );
        Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(ID, "chilled_cake"),
                CHILLED_CAKE_ITEM
        );
        Registry.register(
                BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(ID, "spiced_cake"),
                SPICED_CAKE_BLOCK
        );
        Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(ID, "spiced_cake"),
                SPICED_CAKE_ITEM
        );
        Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(ID, "spiced_pumpkin_pie"),
                SPICED_PUMPKIN_PIE
        );
        Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(ID, "chilled_pumpkin_pie"),
                CHILLED_PUMPKIN_PIE
        );
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(entries -> {
                    entries.accept(CHILLED_CAKE_ITEM);
                    entries.accept(SPICED_CAKE_ITEM);
                    entries.accept(SPICED_PUMPKIN_PIE);
                    entries.accept(CHILLED_PUMPKIN_PIE);
                });
        #endif
    }

    #if FABRIC @Override #endif
    public void onInitializeClient() {
    }

    #if NEO
    private void addToCreativeTabs(BuildCreativeModeTabContentsEvent e) {
        if (e.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            e.accept(CHILLED_CAKE_ITEM.get());
            e.accept(SPICED_CAKE_ITEM.get());
            e.accept(SPICED_PUMPKIN_PIE.get());
            e.accept(CHILLED_PUMPKIN_PIE.get());
        }
    }
    #endif

    // Forg event stubs to call the Fabric initialize methods, and set up cloth config screen
    #if FORGELIKE
    public void commonSetup(FMLCommonSetupEvent event) { onInitialize(); }
    public void clientSetup(FMLClientSetupEvent event) { onInitializeClient(); }
    #endif
}
