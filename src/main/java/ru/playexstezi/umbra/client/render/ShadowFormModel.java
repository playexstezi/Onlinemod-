package ru.playexstezi.umbra.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.player.AbstractClientPlayer;
import ru.playexstezi.umbra.Umbra;

public final class ShadowFormModel {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            new ResourceLocation(Umbra.MOD_ID, "shadow_form"), "main");
    private static final ResourceLocation TEXTURE = new ResourceLocation(Umbra.MOD_ID, "textures/entity/shadow_form.png");
    private static final ResourceLocation EYES = new ResourceLocation(Umbra.MOD_ID, "textures/entity/shadow_eyes.png");

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart eyes;

    public ShadowFormModel(ModelPart root) {
        head = root.getChild("head");
        body = root.getChild("body");
        rightArm = root.getChild("right_arm");
        leftArm = root.getChild("left_arm");
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
        eyes = root.getChild("eyes");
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
        return LayerDefinition.create(mesh, 16, 16);
    }

    public void render(PlayerModel<AbstractClientPlayer> playerModel, PoseStack poseStack,
                       MultiBufferSource buffers, int packedLight, float red, float green, float blue) {
        head.copyFrom(playerModel.head);
        body.copyFrom(playerModel.body);
        rightArm.copyFrom(playerModel.rightArm);
        leftArm.copyFrom(playerModel.leftArm);
        rightLeg.copyFrom(playerModel.rightLeg);
        leftLeg.copyFrom(playerModel.leftLeg);
        eyes.copyFrom(playerModel.head);

        VertexConsumer shell = buffers.getBuffer(RenderType.entityTranslucent(TEXTURE));
        VertexConsumer glow = buffers.getBuffer(RenderType.eyes(EYES));
        int overlay = OverlayTexture.NO_OVERLAY;
        float shade = 0.075F;
        head.render(poseStack, shell, packedLight, overlay, shade, shade, shade, 1.0F);
        body.render(poseStack, shell, packedLight, overlay, shade, shade, shade, 1.0F);
        rightArm.render(poseStack, shell, packedLight, overlay, shade, shade, shade, 1.0F);
        leftArm.render(poseStack, shell, packedLight, overlay, shade, shade, shade, 1.0F);
        rightLeg.render(poseStack, shell, packedLight, overlay, shade, shade, shade, 1.0F);
        leftLeg.render(poseStack, shell, packedLight, overlay, shade, shade, shade, 1.0F);
        eyes.render(poseStack, glow, 0xF000F0, overlay, red, green, blue, 1.0F);
    }
}
