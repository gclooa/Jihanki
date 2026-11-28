package looa.jihanki.block;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class SmokeParticleEmitterBlockEntity extends BlockEntity {
    public SmokeParticleEmitterBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.SMOKE_PARTICLE_EMITTER_ENTITY, pos, state);
    }

    static void emitSmoke(World world, BlockPos pos, BlockState state, SmokeParticleEmitterBlockEntity emitter) {
        if (world.random.nextInt(5) == 0) {
            world.addImportantParticle(ParticleTypes.CAMPFIRE_SIGNAL_SMOKE, true,
                    pos.getX() + 0.5, pos.getY() - 1.0, pos.getZ() + 0.5, 0.0, 0.07, 0.0);
        }
    }
}
