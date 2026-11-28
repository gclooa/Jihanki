package looa.jihanki.block;

import looa.jihanki.Jihanki;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.entity.BlockEntityType;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import static looa.jihanki.item.ModItems.JIHANKI_ITEM_GROUP_KEY;

public class ModBlocks {
    public static Block register(Block block, String id, boolean shouldRegisterItem){
        Identifier blockID = new Identifier(Jihanki.MOD_ID, id);
        if (shouldRegisterItem) {
            BlockItem blockItem = new BlockItem(block, new Item.Settings());
            Registry.register(Registries.ITEM, blockID, blockItem);
        }
        return Registry.register(Registries.BLOCK, blockID, block);
    }

    public static final Block PORT_CONCRETE = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "port_concrete", true
    );
    public static final Block EXPOSED_PORT_CONCRETE = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "exposed_port_concrete", true
    );
    public static final Block PORT_CONCRETE_STAIRS = register(
            new StairsBlock(PORT_CONCRETE.getDefaultState(), AbstractBlock.Settings.copy(PORT_CONCRETE)), "port_concrete_stairs", true
    );
    public static final Block DIRTY_CONCRETE = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "dirty_concrete", true
    );
    public static final Block EXPOSED_DIRTY_CONCRETE = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "exposed_dirty_concrete", true
    );
    public static final Block DIRTY_CONCRETE_STAIRS = register(
            new StairsBlock(DIRTY_CONCRETE.getDefaultState(), AbstractBlock.Settings.copy(DIRTY_CONCRETE)), "dirty_concrete_stairs", true
    );
    public static final Block OLD_CONCRETE = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "old_concrete", true
    );
    public static final Block OLD_CONCRETE_STAIRS = register(
            new StairsBlock(OLD_CONCRETE.getDefaultState(), AbstractBlock.Settings.copy(OLD_CONCRETE)), "old_concrete_stairs", true
    );
    public static final Block RETAINING_WALL = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "retaining_wall", true
    );

    public static final Block VENDING_MACHINE_PART_RED = register(
            new VendingMachine(AbstractBlock.Settings.create()
                    .nonOpaque().sounds(BlockSoundGroup.METAL).luminance(state -> 4)), "vending_machine_part_red", true
    );
    public static final Block VENDING_MACHINE_PART_WHITE = register(
            new VendingMachine(AbstractBlock.Settings.create()
                    .nonOpaque().sounds(BlockSoundGroup.METAL).luminance(state -> 4)), "vending_machine_part_white", true
    );

    public static final Block YUUSHYA_ANDESITE = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "yuushya_andesite", true
    );
    public static final Block YUUSHYA_GRANITE = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "yuushya_granite", true
    );
    public static final Block YUUSHYA_POLISHED_ANDESITE = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "yuushya_polished_andesite", true
    );
    public static final Block YUUSHYA_POLISHED_GRANITE = register(
            new Block(AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE)), "yuushya_polished_granite", true
    );

    public static final Block SMOKE_PARTICLE_EMITTER = register(
            new SmokeParticleEmitterBlock(AbstractBlock.Settings.create().noCollision().nonOpaque()),
            "smoke_particle_emitter", true
    );
    public static final BlockEntityType<SmokeParticleEmitterBlockEntity> SMOKE_PARTICLE_EMITTER_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(Jihanki.MOD_ID, "smoke_particle_emitter"),
                    FabricBlockEntityTypeBuilder.create(SmokeParticleEmitterBlockEntity::new, SMOKE_PARTICLE_EMITTER).build());

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(JIHANKI_ITEM_GROUP_KEY).register(itemGroup -> {
            // Add to item group.
            itemGroup.add(ModBlocks.PORT_CONCRETE.asItem());
            itemGroup.add(ModBlocks.EXPOSED_PORT_CONCRETE.asItem());
            itemGroup.add(ModBlocks.PORT_CONCRETE_STAIRS.asItem());

            itemGroup.add(ModBlocks.DIRTY_CONCRETE.asItem());
            itemGroup.add(ModBlocks.EXPOSED_DIRTY_CONCRETE.asItem());
            itemGroup.add(ModBlocks.DIRTY_CONCRETE_STAIRS.asItem());

            itemGroup.add(ModBlocks.OLD_CONCRETE.asItem());
            itemGroup.add(ModBlocks.OLD_CONCRETE_STAIRS.asItem());

            itemGroup.add(ModBlocks.RETAINING_WALL.asItem());
            itemGroup.add(ModBlocks.SMOKE_PARTICLE_EMITTER.asItem());

            itemGroup.add(ModBlocks.YUUSHYA_ANDESITE.asItem());
            itemGroup.add(ModBlocks.YUUSHYA_GRANITE.asItem());
            itemGroup.add(ModBlocks.YUUSHYA_POLISHED_ANDESITE.asItem());
            itemGroup.add(ModBlocks.YUUSHYA_POLISHED_GRANITE.asItem());
        });
    }
}
