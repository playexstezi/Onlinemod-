package ru.playexstezi.umbra.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.capability.ShadowDataProvider;
import ru.playexstezi.umbra.heritage.Heritage;

public final class ShadowVisualLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation MARKS = new ResourceLocation(Umbra.MOD_ID, "textures/entity/shadow_marks.png");
    private static final ResourceLocation COVERAGE = new ResourceLocation(Umbra.MOD_ID, "textures/entity/shadow_coverage.png");

    public ShadowVisualLayer(PlayerRenderer renderer) { super(renderer); }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffers, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        player.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data -> {
            int stage = data.getAwakeningStage();
            if (!data.hasAwakened() || stage < 1) return;
            float[] tint = tintFor(data.getHeritage());
            PlayerModel<AbstractClientPlayer> model = getParentModel();
            var marks = buffers.getBuffer(RenderType.entityTranslucent(MARKS));
            var coverage = buffers.getBuffer(RenderType.entityTranslucent(COVERAGE));

            if (data.isShadowFormActive()) {
                // The controlled form covers every visible part of the player model, including its outer layers.
                renderPart(model.head, poseStack, coverage, packedLight, tint);
                renderPart(model.hat, poseStack, coverage, packedLight, tint);
                renderPart(model.body, poseStack, coverage, packedLight, tint);
                renderPart(model.jacket, poseStack, coverage, packedLight, tint);
                renderPart(model.leftArm, poseStack, coverage, packedLight, tint);
                renderPart(model.rightArm, poseStack, coverage, packedLight, tint);
                renderPart(model.leftSleeve, poseStack, coverage, packedLight, tint);
                renderPart(model.rightSleeve, poseStack, coverage, packedLight, tint);
                renderPart(model.leftLeg, poseStack, coverage, packedLight, tint);
                renderPart(model.rightLeg, poseStack, coverage, packedLight, tint);
                renderPart(model.leftPants, poseStack, coverage, packedLight, tint);
                renderPart(model.rightPants, poseStack, coverage, packedLight, tint);
                renderPart(model.head, poseStack, marks, packedLight, tint);
                return;
            }

            // Stage 1: glowing eyes and the first cracks around the hands.
            renderPart(model.head, poseStack, marks, packedLight, tint);
            renderPart(model.leftArm, poseStack, marks, packedLight, tint);
            renderPart(model.rightArm, poseStack, marks, packedLight, tint);
            if (stage >= 2) {
                renderPart(model.leftArm, poseStack, coverage, packedLight, tint);
                renderPart(model.rightArm, poseStack, coverage, packedLight, tint);
            }
            if (stage >= 3) renderPart(model.body, poseStack, coverage, packedLight, tint);
            if (stage >= 4) {
                renderPart(model.head, poseStack, coverage, packedLight, tint);
                renderPart(model.leftLeg, poseStack, coverage, packedLight, tint);
                renderPart(model.rightLeg, poseStack, coverage, packedLight, tint);
                renderPart(model.head, poseStack, marks, packedLight, tint);
            }
        });
    }

    private static void renderPart(net.minecraft.client.model.geom.ModelPart part, PoseStack poseStack,
                                   com.mojang.blaze3d.vertex.VertexConsumer consumer, int packedLight, float[] tint) {
        part.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, tint[0], tint[1], tint[2], 1.0F);
    }

    private static float[] tintFor(Heritage heritage) {
        return switch (heritage) {
            case ABSORPTION -> new float[]{0.78F, 0.34F, 1.0F};
            case MOVEMENT -> new float[]{0.28F, 0.68F, 1.0F};
            case CREATION -> new float[]{0.30F, 1.0F, 0.82F};
            case DISTORTION -> new float[]{1.0F, 0.28F, 0.52F};
            case NULL -> new float[]{0.88F, 0.92F, 1.0F};
            default -> new float[]{1.0F, 1.0F, 1.0F};
        };
    }
}
