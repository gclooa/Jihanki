package looa.jihanki;

import looa.jihanki.block.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class JihankiClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockEntityRendererFactories.register(ModBlocks.SMOKE_PARTICLE_EMITTER_ENTITY, context -> {
			ItemStack icon = new ItemStack(ModBlocks.SMOKE_PARTICLE_EMITTER);
			return (emitter, tickDelta, matrices, vertices, light, overlay) -> {
				MinecraftClient client = MinecraftClient.getInstance();
				if (client.player == null || !client.player.isHolding(Items.BARRIER)) {
					return;
				}
				matrices.push();
				matrices.translate(0.5, 0.5, 0.5);
				matrices.multiply(client.gameRenderer.getCamera().getRotation());
				client.getItemRenderer().renderItem(icon, ModelTransformationMode.NONE, light, overlay,
						matrices, vertices, emitter.getWorld(), 0);
				matrices.pop();
			};
		});
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.VENDING_MACHINE_PART_WHITE, RenderLayer.getCutout());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.VENDING_MACHINE_PART_RED, RenderLayer.getCutout());
	}
}