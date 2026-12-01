package com.zdawson.chipsoplenty;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@Mod(ChippedBopMod.MODID)
public class ChippedBopMod {
    public static final String MODID = "chips_o_plenty";
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    private static final List<Supplier<? extends Item>> TAB_ITEMS = new ArrayList<>();
    private static final BlockBehaviour.Properties WOOD = BlockBehaviour.Properties.of()
            .strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava();
    private static final RegistryObject<CreativeModeTab> TAB;

    static {
        for (String[] entry : BlockList.ENTRIES) register(entry[0], entry[1], entry[2]);
        TAB = TABS.register(MODID, () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.chips_o_plenty"))
                .icon(() -> new ItemStack(TAB_ITEMS.get(0).get()))
                .displayItems((parameters, output) -> TAB_ITEMS.forEach(item -> output.accept(item.get())))
                .build());
    }

    public ChippedBopMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(bus);
        ITEMS.register(bus);
        TABS.register(bus);
    }

    private static void register(String name, String type, String properties) {
        Supplier<Block> blockFactory;
        if ("cube_all".equals(type)) blockFactory = () -> new Block(WOOD);
        else if ("pillar".equals(type)) blockFactory = () -> new RotatedPillarBlock(WOOD);
        else throw new IllegalArgumentException("Unknown block type: " + type);
        RegistryObject<Block> block = BLOCKS.register(name, blockFactory);
        RegistryObject<Item> item = ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        TAB_ITEMS.add(item);
    }
}
