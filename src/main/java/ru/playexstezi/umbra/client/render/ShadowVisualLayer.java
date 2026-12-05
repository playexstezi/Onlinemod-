package ru.playexstezi.umbra.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.capability.ShadowData;
import ru.playexstezi.umbra.capability.ShadowDataProvider;
import ru.playexstezi.umbra.heritage.Heritage;

public final class ShadowVisualLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation MARKS = new ResourceLocation(Umbra.MOD_ID, "textures/entity/shadow_marks.png");

    public ShadowVisualLayer(PlayerRenderer renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffers, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        player.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data -> {
            if (!data.hasAwakened() || data.getAwakeningStage() < 1) return;

            float[] tint = tintFor(data.getHeritage());
            var consumer = buffers.getBuffer(RenderType.entityTranslucent(MARKS));
            PlayerModel<AbstractClientPlayer> model = getParentModel();

            // Stage one: glowing eyes and the first shadow marks appearing on the hands.
            model.head.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY,
                    tint[0], tint[1], tint[2], 1.0F);
            model.leftArm.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY,
                    tint[0], tint[1], tint[2], 1.0F);
            model.rightArm.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY,
                    tint[0], tint[1], tint[2], 1.0F);
        });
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
