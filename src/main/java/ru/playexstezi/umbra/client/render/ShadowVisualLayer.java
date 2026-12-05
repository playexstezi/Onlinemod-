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
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.capability.ShadowDataProvider;
import ru.playexstezi.umbra.heritage.Heritage;

public final class ShadowVisualLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation MARKS = new ResourceLocation(Umbra.MOD_ID, "textures/entity/shadow_marks.png");
    private static final ResourceLocation COVERAGE = new ResourceLocation(Umbra.MOD_ID, "textures/entity/shadow_coverage.png");
    private final ShadowFormModel shadowForm;
    private static final Map<UUID, FormTransition> TRANSITIONS = new ConcurrentHashMap<>();
    private static final double TRANSITION_TICKS = 18.0D;

    private static final class FormTransition {
        private boolean lastActive;
        private double startTime;
        private float from;
        private float to;

        private FormTransition(boolean active, double now) {
            lastActive = active;
            startTime = now;
            from = to = active ? 1.0F : 0.0F;
        }

        private float valueAt(double now) {
            double progress = Math.min(1.0D, Math.max(0.0D, (now - startTime) / TRANSITION_TICKS));
            float eased = (float)(progress * progress * (3.0D - 2.0D * progress));
            return from + (to - from) * eased;
        }

        private float update(boolean active, double now) {
            if (active != lastActive) {
                from = valueAt(now);
                to = active ? 1.0F : 0.0F;
                startTime = now;
                lastActive = active;
            }
            return valueAt(now);
        }
    }

    public ShadowVisualLayer(PlayerRenderer renderer) {
        super(renderer);
        this.shadowForm = new ShadowFormModel(net.minecraft.client.Minecraft.getInstance()
                .getEntityModels().bakeLayer(ShadowFormModel.LAYER));
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffers, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        player.getCapability(ShadowDataProvider.CAPABILITY).ifPresent(data -> {
            int stage = data.getAwakeningStage();
            if (!data.hasAwakened() || stage < 1) return;
            float[] tint = tintFor(data.getHeritage());
            PlayerModel<AbstractClientPlayer> model = getParentModel();

            double now = player.level().getGameTime() + partialTicks;
            UUID playerId = player.getUUID();
            FormTransition transition = TRANSITIONS.computeIfAbsent(playerId,
                    ignored -> new FormTransition(data.isShadowFormActive(), now));
            float formAlpha = transition.update(data.isShadowFormActive(), now);

            if (formAlpha > 0.005F) {
                // A short eased fade makes the shell gather around the player and disperse on reversion.
                float scale = 0.94F + 0.06F * formAlpha;
                poseStack.pushPose();
                poseStack.translate(0.0D, 0.8D, 0.0D);
                poseStack.scale(scale, scale, scale);
                poseStack.translate(0.0D, -0.8D, 0.0D);
                shadowForm.render(model, poseStack, buffers, packedLight, tint[0], tint[1], tint[2], formAlpha, data.getHeritage());
                poseStack.popPose();
            }
            if (formAlpha > 0.005F || data.isShadowFormActive()) return;

            var marks = buffers.getBuffer(RenderType.entityTranslucent(MARKS));
            var coverage = buffers.getBuffer(RenderType.entityTranslucent(COVERAGE));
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
