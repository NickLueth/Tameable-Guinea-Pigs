package net.nitwit.guinea_pigs.entity.client;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.nitwit.guinea_pigs.GuineaPigs;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.entity.AnimationState;

public class GuineaPigModel extends EntityModel<GuineaPigRenderer.GuineaPigRenderState> {

    public static final EntityModelLayer GUINEA_PIG =
            new EntityModelLayer(
                    Identifier.of(GuineaPigs.MOD_ID, "guinea_pig"),
                    "main"
            );

    private final ModelPart guineaPig;
    private final ModelPart head;

    private final Animation idleAnimation;
    private final Animation sittingAnimation;
    private final Animation walkingAnimation;

    public GuineaPigModel(ModelPart root) {
        super(root);

        this.guineaPig = root.getChild("GuineaPig");
        this.head = this.guineaPig.getChild("Head");

        this.idleAnimation =
                GuineaPigAnimations.ANIM_IDLE.createAnimation(root);

        this.sittingAnimation =
                GuineaPigAnimations.ANIM_SITTING.createAnimation(root);

        this.walkingAnimation =
                GuineaPigAnimations.ANIM_WALK.createAnimation(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        ModelPartData GuineaPig = modelPartData.addChild(
                "GuineaPig",
                ModelPartBuilder.create(),
                ModelTransform.origin(-0.5F, 24.0F, 6.0F)
        );

        ModelPartData Body = GuineaPig.addChild(
                "Body",
                ModelPartBuilder.create(),
                ModelTransform.of(0.5F, -1.0F, 0.0F, -0.0436F, 0.0F, 0.0F)
        );

        Body.addChild(
                "body_r1",
                ModelPartBuilder.create()
                        .uv(0, 0)
                        .cuboid(-4.0F, -4.0F, -1.0F, 5.0F, 5.0F, 8.0F, new Dilation(0.0F)),
                ModelTransform.of(1.5F, -0.8F, -7.0F, -0.0436F, 0.0F, 0.0F)
        );

        ModelPartData Head = GuineaPig.addChild(
                "Head",
                ModelPartBuilder.create()
                        .uv(0, 13)
                        .cuboid(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 3.0F, new Dilation(0.0F))
                        .uv(16, 13)
                        .cuboid(-2.0F, -1.0F, -4.5F, 4.0F, 3.0F, 2.0F, new Dilation(0.0F)),
                ModelTransform.origin(0.5F, -4.0F, -8.0F)
        );

        Head.addChild(
                "r_ear_r1",
                ModelPartBuilder.create()
                        .uv(0, 3)
                        .cuboid(-2.0F, 0.0F, -0.5F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.of(2.5F, -2.0F, -2.0F, 1.3963F, 1.0036F, 0.5236F)
        );

        Head.addChild(
                "l_ear_r1",
                ModelPartBuilder.create()
                        .uv(0, 0)
                        .cuboid(0.0F, 0.0F, -0.5F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.of(-2.5F, -2.0F, -2.0F, 1.3963F, -1.0036F, -0.5236F)
        );

        ModelPartData FrontLegs = GuineaPig.addChild(
                "FrontLegs",
                ModelPartBuilder.create(),
                ModelTransform.origin(1.0F, -1.0F, -8.0F)
        );

        FrontLegs.addChild(
                "FrontLeft",
                ModelPartBuilder.create()
                        .uv(18, 6)
                        .cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.origin(2.0F, 0.0F, 0.0F)
        );

        FrontLegs.addChild(
                "FrontRight",
                ModelPartBuilder.create()
                        .uv(13, 13)
                        .cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.origin(-3.0F, 0.0F, 0.0F)
        );

        ModelPartData BackLegs = GuineaPig.addChild(
                "BackLegs",
                ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, -1.0F, 0.0F)
        );

        BackLegs.addChild(
                "BackLeft",
                ModelPartBuilder.create()
                        .uv(18, 3)
                        .cuboid(-1.0F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F)),
                ModelTransform.origin(-2.0F, 0.0F, 0.0F)
        );

        BackLegs.addChild(
                "BackRight",
                ModelPartBuilder.create()
                        .uv(18, 0)
                        .cuboid(0.0F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F)),
                ModelTransform.origin(3.0F, 0.0F, 0.0F)
        );

        return TexturedModelData.of(modelData, 32, 32);
    }

    @Override
    public void setAngles(GuineaPigRenderer.GuineaPigRenderState state) {
        super.setAngles(state);

        this.head.yaw = MathHelper.clamp(
                state.relativeHeadYaw, -30.0F, 30.0F
        ) * 0.017453292F;

        this.head.pitch = MathHelper.clamp(
                state.pitch, -25.0F, 45.0F
        ) * 0.017453292F;

        float animationProgress = state.age;

        this.idleAnimation.apply(state.idleAnimationState, animationProgress);

        this.sittingAnimation.apply(state.sittingAnimationState, animationProgress);
        // Animate the legs using Minecraft's limb-swing values.
        float swing = state.limbSwingAnimationProgress;
        float amplitude = state.limbSwingAmplitude;

        ModelPart frontLeft = this.guineaPig.getChild("FrontLegs").getChild("FrontLeft");
        ModelPart frontRight = this.guineaPig.getChild("FrontLegs").getChild("FrontRight");
        ModelPart backLeft = this.guineaPig.getChild("BackLegs").getChild("BackLeft");
        ModelPart backRight = this.guineaPig.getChild("BackLegs").getChild("BackRight");

        frontLeft.pitch = MathHelper.cos(swing * 0.6662F) * amplitude;
        frontRight.pitch = MathHelper.cos(swing * 0.6662F + MathHelper.PI) * amplitude;
        backLeft.pitch = MathHelper.cos(swing * 0.6662F + MathHelper.PI) * amplitude;
        backRight.pitch = MathHelper.cos(swing * 0.6662F) * amplitude;
    }
}