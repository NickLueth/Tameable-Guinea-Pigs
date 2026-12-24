package net.nitwit.guinea_pigs.entity.client;

import com.google.common.collect.Maps;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.AnimationState;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.nitwit.guinea_pigs.GuineaPigs;
import net.nitwit.guinea_pigs.entity.custom.GuineaPigEntity;
import net.nitwit.guinea_pigs.entity.custom.GuineaPigVariant;

import java.util.Map;

public class GuineaPigRenderer extends MobEntityRenderer<
        GuineaPigEntity,
        GuineaPigRenderer.GuineaPigRenderState,
        GuineaPigModel> {

    private static final Map<GuineaPigVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(GuineaPigVariant.class), map -> {
                map.put(GuineaPigVariant.WHITE, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/white.png"));
                map.put(GuineaPigVariant.TRICOLOR, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/tricolor.png"));
                map.put(GuineaPigVariant.RED, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/red.png"));
                map.put(GuineaPigVariant.HIMALAYAN, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/himalayan.png"));
                map.put(GuineaPigVariant.GRAY, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/gray.png"));
                map.put(GuineaPigVariant.DUTCH, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/dutch.png"));
                map.put(GuineaPigVariant.BROWN_DUTCH, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/brown_dutch.png"));
                map.put(GuineaPigVariant.BLACK_TAN, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/black_tan.png"));
                map.put(GuineaPigVariant.BLACK, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/black.png"));
                map.put(GuineaPigVariant.ACORN_SQUASH, Identifier.of(GuineaPigs.MOD_ID, "textures/entity/guinea_pig/acorn_squash.png"));
            });

    public GuineaPigRenderer(EntityRendererFactory.Context context) {
        super(
                context,
                new GuineaPigModel(context.getPart(GuineaPigModel.GUINEA_PIG)),
                0.2F
        );
    }

    @Override
    public GuineaPigRenderState createRenderState() {
        return new GuineaPigRenderState();
    }

    @Override
    public void updateRenderState(
            GuineaPigEntity entity,
            GuineaPigRenderState state,
            float tickProgress
    ) {
        super.updateRenderState(entity, state, tickProgress);

        state.variant = entity.getVariant();
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.sittingAnimationState.copyFrom(entity.sittingAnimationState);
    }

    @Override
    public Identifier getTexture(GuineaPigRenderState state) {
        return LOCATION_BY_VARIANT.getOrDefault(state.variant, LOCATION_BY_VARIANT.get(GuineaPigVariant.WHITE)
        );
    }

    @Override
    protected void scale(GuineaPigRenderState state, MatrixStack matrices) {
        super.scale(state, matrices);

        if (state.baby) {
            matrices.scale(0.5F, 0.5F, 0.5F);
        }
    }

    public static class GuineaPigRenderState extends LivingEntityRenderState {
        public GuineaPigVariant variant = GuineaPigVariant.WHITE;
        public final AnimationState idleAnimationState = new AnimationState();
        public final AnimationState sittingAnimationState = new AnimationState();
    }
}
