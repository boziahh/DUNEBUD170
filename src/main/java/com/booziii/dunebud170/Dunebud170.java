package com.booziii.dunebud170;

import org.slf4j.Logger;

import com.booziii.dunebud170.block.DunebudBlock;
import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.booziii.dunebud170.block.SandGolemBlock;

@Mod(Dunebud170.MODID)
public class Dunebud170 {

    public static final String MODID = "dunebud170";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister
            .create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredBlock<Block> DUNEBUD = BLOCKS.register("dunebud",
            () -> new DunebudBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.SAND)
                            .sound(SoundType.SAND)
                            .strength(2.0f)));

    public static final DeferredBlock<Block> SAND_GOLEM = BLOCKS.register("sand_golem",
            () -> new SandGolemBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.SAND)
                            .sound(SoundType.SAND)
                            .strength(2.0f)));

    public static final DeferredBlock<Block> COMPRESSED_SAND = BLOCKS.registerSimpleBlock("compressed_sand",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .sound(SoundType.SAND)
                    .strength(6.0f));

    public static final DeferredItem<BlockItem> DUNEBUD_ITEM = ITEMS.registerSimpleBlockItem("dunebud", DUNEBUD);
    public static final DeferredItem<BlockItem> COMPRESSED_SAND_ITEM = ITEMS.registerSimpleBlockItem("compressed_sand",
            COMPRESSED_SAND);
    public static final DeferredItem<BlockItem> SAND_GOLEM_ITEM = ITEMS.registerSimpleBlockItem("sand_golem",
            SAND_GOLEM);

    public static final DeferredItem<Item> SAND_HEART = ITEMS.register("sand_heart",
            () -> new Item(new Item.Properties()));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DUNEBUD_TAB = CREATIVE_MODE_TABS.register(
            "mamao170",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.dunebud170"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> DUNEBUD_ITEM.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(DUNEBUD_ITEM.get());
                        output.accept(COMPRESSED_SAND_ITEM.get());
                        output.accept(SAND_HEART.get());
                        output.accept(SAND_GOLEM_ITEM.get());
                    })
                    .build());

    public Dunebud170(IEventBus modEventBus, ModContainer modContainer) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
