
package net.nitwit.guinea_pigs;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.nitwit.guinea_pigs.entity.ModEntities;
import net.nitwit.guinea_pigs.entity.client.GuineaPigModel;
import net.nitwit.guinea_pigs.entity.client.GuineaPigRenderer;

public class GuineaPigsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // Register the guinea pig model layer
        ModelLayerRegistry.registerModelLayer(
                GuineaPigModel.GUINEA_PIG,
                GuineaPigModel::createBodyLayer
        );

        // Register the guinea pig renderer
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.GUINEA_PIG, GuineaPigRenderer::new);
    }
}