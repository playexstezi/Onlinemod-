package ru.playexstezi.umbra.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.player.AbstractClientPlayer;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.heritage.Heritage;

public final class ShadowFormModel {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            new ResourceLocation(Umbra.MOD_ID, "shadow_form"), "main");
    private static final ResourceLocation TEXTURE = new ResourceLocation(Umbra.MOD_ID, "textures/entity/shadow_form.png");
    private static final ResourceLocation EYES = new ResourceLocation(Umbra.MOD_ID, "textures/entity/shadow_eyes.png");

    private final ModelPart head, body, rightArm, leftArm, rightLeg, leftLeg, eyes;
    private final ModelPart absorptionMarks, movementMarks, creationMarks, distortionMarks;

    public ShadowFormModel(ModelPart root) {
        head = root.getChild("head");
        body = root.getChild("body");
        rightArm = root.getChild("right_arm");
        leftArm = root.getChild("left_arm");
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
        eyes = root.getChild("eyes");
        absorptionMarks = root.getChild("absorption_marks");
        movementMarks = root.getChild("movement_marks");
        creationMarks = root.getChild("creation_marks");
        distortionMarks = root.getChild("distortion_marks");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-4.3F, -8.3F, -4.3F, 8.6F, 8.6F, 8.6F), PartPose.ZERO);
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-4.3F, 0.0F, -2.3F, 8.6F, 12.2F, 4.6F), PartPose.ZERO);
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-3.3F, -2.3F, -2.3F, 4.6F, 12.5F, 4.6F), PartPose.offset(-5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-1.3F, -2.3F, -2.3F, 4.6F, 12.5F, 4.6F), PartPose.offset(5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-2.3F, 0.0F, -2.3F, 4.6F, 12.2F, 4.6F), PartPose.offset(-1.9F, 12.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-2.3F, 0.0F, -2.3F, 4.6F, 12.2F, 4.6F), PartPose.offset(1.9F, 12.0F, 0.0F));
        root.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-2.35F, -5.15F, -4.42F, 1.45F, 0.65F, 0.12F)
                .addBox(0.90F, -5.15F, -4.42F, 1.45F, 0.65F, 0.12F), PartPose.ZERO);

        // Absorption: branching cracks across the chest.
        root.addOrReplaceChild("absorption_marks", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-0.25F, 1.8F, -2.48F, 0.5F, 3.2F, 0.12F)
                .addBox(-1.6F, 3.0F, -2.49F, 1.5F, 0.38F, 0.12F)
                .addBox(0.1F, 4.2F, -2.49F, 1.6F, 0.38F, 0.12F)
                .addBox(-1.6F, 3.0F, -2.49F, 0.38F, 1.8F, 0.12F), PartPose.ZERO);

        // Movement: clean parallel streaks running down the torso.
        root.addOrReplaceChild("movement_marks", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-2.0F, 1.0F, -2.49F, 0.22F, 8.0F, 0.12F)
                .addBox(-0.55F, 0.0F, -2.49F, 0.22F, 10.0F, 0.12F)
                .addBox(0.9F, 1.0F, -2.49F, 0.22F, 8.0F, 0.12F)
                .addBox(2.1F, 2.0F, -2.49F, 0.22F, 6.0F, 0.12F), PartPose.ZERO);

        // Creation: connected geometric nodes and lines.
        root.addOrReplaceChild("creation_marks", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-1.8F, 2.0F, -2.49F, 3.6F, 0.28F, 0.12F)
                .addBox(-1.8F, 2.0F, -2.49F, 0.28F, 3.6F, 0.12F)
                .addBox(1.52F, 2.0F, -2.49F, 0.28F, 3.6F, 0.12F)
                .addBox(-1.8F, 5.32F, -2.49F, 3.6F, 0.28F, 0.12F)
                .addBox(-0.14F, 3.5F, -2.49F, 0.28F, 3.0F, 0.12F), PartPose.ZERO);

        // Distortion: deliberately broken, offset shards.
        root.addOrReplaceChild("distortion_marks", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-2.0F, 1.2F, -2.49F, 1.0F, 0.3F, 0.12F)
                .addBox(-0.8F, 2.0F, -2.49F, 0.3F, 1.5F, 0.12F)
                .addBox(0.2F, 3.0F, -2.49F, 1.8F, 0.3F, 0.12F)
                .addBox(1.7F, 4.0F, -2.49F, 0.3F, 1.6F, 0.12F)
                .addBox(-1.2F, 6.0F, -2.49F, 2.0F, 0.3F, 0.12F), PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 64);
    }

    public void render(PlayerModel<AbstractClientPlayer> playerModel, PoseStack poseStack,
                       MultiBufferSource buffers, int packedLight, float red, float green, float blue, float alpha,
                       Heritage heritage) {
        head.copyFrom(playerModel.head);
        body.copyFrom(playerModel.body);
        rightArm.copyFrom(playerModel.rightArm);
        leftArm.copyFrom(playerModel.leftArm);
        rightLeg.copyFrom(playerModel.rightLeg);
        leftLeg.copyFrom(playerModel.leftLeg);
        eyes.copyFrom(playerModel.head);
        absorptionMarks.copyFrom(playerModel.body);
        movementMarks.copyFrom(playerModel.body);
        creationMarks.copyFrom(playerModel.body);
        distortionMarks.copyFrom(playerModel.body);

        VertexConsumer shell = buffers.getBuffer(RenderType.entityTranslucent(TEXTURE));
        VertexConsumer glow = buffers.getBuffer(RenderType.eyes(EYES));
        int overlay = OverlayTexture.NO_OVERLAY;
        float shade = 0.075F;
        // The shell gathers in a readable sequence: head, torso, arms, then legs.
        float headAlpha = coverageAlpha(alpha, 0.00F);
        float bodyAlpha = coverageAlpha(alpha, 0.22F);
        float armAlpha = coverageAlpha(alpha, 0.43F);
        float legAlpha = coverageAlpha(alpha, 0.64F);
        head.render(poseStack, shell, packedLight, overlay, shade, shade, shade, headAlpha);
        body.render(poseStack, shell, packedLight, overlay, shade, shade, shade, bodyAlpha);
        rightArm.render(poseStack, shell, packedLight, overlay, shade, shade, shade, armAlpha);
        leftArm.render(poseStack, shell, packedLight, overlay, shade, shade, shade, armAlpha);
        rightLeg.render(poseStack, shell, packedLight, overlay, shade, shade, shade, legAlpha);
        leftLeg.render(poseStack, shell, packedLight, overlay, shade, shade, shade, legAlpha);
        eyes.render(poseStack, glow, 0xF000F0, overlay, red, green, blue, headAlpha);

        ModelPart marks = switch (heritage) {
            case ABSORPTION -> absorptionMarks;
            case MOVEMENT -> movementMarks;
            case CREATION -> creationMarks;
            case DISTORTION -> distortionMarks;
            default -> null;
        };
        if (marks != null) marks.render(poseStack, glow, 0xF000F0, overlay, red, green, blue, bodyAlpha);
    }

    private static float coverageAlpha(float progress, float delay) {
        float local = Math.max(0.0F, Math.min(1.0F, (progress - delay) / (1.0F - delay)));
        return local * local * (3.0F - 2.0F * local);
    }
}
