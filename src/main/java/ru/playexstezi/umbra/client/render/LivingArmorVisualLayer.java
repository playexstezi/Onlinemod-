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
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import ru.playexstezi.umbra.Umbra;
import ru.playexstezi.umbra.item.UmbraItems;
import ru.playexstezi.umbra.heritage.Heritage;

public final class LivingArmorVisualLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation(Umbra.MOD_ID, "living_armor"), "main");
    private static final ResourceLocation CRACKS = new ResourceLocation(Umbra.MOD_ID, "textures/entity/armor_cracks.png");
    private static final ResourceLocation SHELL = new ResourceLocation(Umbra.MOD_ID, "textures/entity/armor_shell.png");
    private final ModelPart helmet, body, rightArm, leftArm, rightLeg, leftLeg, rightBoot, leftBoot;

    public LivingArmorVisualLayer(PlayerRenderer renderer) {
        super(renderer);
        ModelPart root = net.minecraft.client.Minecraft.getInstance().getEntityModels().bakeLayer(LAYER);
        helmet=root.getChild("helmet"); body=root.getChild("body");
        rightArm=root.getChild("right_arm"); leftArm=root.getChild("left_arm");
        rightLeg=root.getChild("right_leg"); leftLeg=root.getChild("left_leg");
        rightBoot=root.getChild("right_boot"); leftBoot=root.getChild("left_boot");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("helmet",CubeListBuilder.create().texOffs(0,0).addBox(-4.25F,-8.25F,-4.25F,8.5F,8.5F,8.5F),PartPose.ZERO);
        root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(0,0).addBox(-4.25F,0F,-2.25F,8.5F,12F,4.5F),PartPose.ZERO);
        root.addOrReplaceChild("right_arm",CubeListBuilder.create().texOffs(0,0).addBox(-3.25F,-2.25F,-2.25F,4.5F,12F,4.5F),PartPose.offset(-5F,2F,0F));
        root.addOrReplaceChild("left_arm",CubeListBuilder.create().texOffs(0,0).addBox(-1.25F,-2.25F,-2.25F,4.5F,12F,4.5F),PartPose.offset(5F,2F,0F));
        root.addOrReplaceChild("right_leg",CubeListBuilder.create().texOffs(0,0).addBox(-2.25F,0F,-2.25F,4.5F,12F,4.5F),PartPose.offset(-1.9F,12F,0F));
        root.addOrReplaceChild("left_leg",CubeListBuilder.create().texOffs(0,0).addBox(-2.25F,0F,-2.25F,4.5F,12F,4.5F),PartPose.offset(1.9F,12F,0F));
        root.addOrReplaceChild("right_boot",CubeListBuilder.create().texOffs(0,0).addBox(-2.3F,6.0F,-2.3F,4.6F,6.2F,4.6F),PartPose.offset(-1.9F,12F,0F));
        root.addOrReplaceChild("left_boot",CubeListBuilder.create().texOffs(0,0).addBox(-2.3F,6.0F,-2.3F,4.6F,6.2F,4.6F),PartPose.offset(1.9F,12F,0F));
        return LayerDefinition.create(mesh,64,64);
    }

    @Override public void render(PoseStack pose, MultiBufferSource buffers, int light, AbstractClientPlayer player,
        float limbSwing,float limbSwingAmount,float partialTicks,float ageInTicks,float netHeadYaw,float headPitch) {
        PlayerModel<AbstractClientPlayer> base=getParentModel();
        ItemStack h=player.getItemBySlot(EquipmentSlot.HEAD), c=player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack l=player.getItemBySlot(EquipmentSlot.LEGS), b=player.getItemBySlot(EquipmentSlot.FEET);
        boolean hasH=h.is(UmbraItems.SHADOW_HELMET.get()), hasC=c.is(UmbraItems.SHADOW_CHESTPLATE.get());
        boolean hasL=l.is(UmbraItems.SHADOW_LEGGINGS.get()), hasB=b.is(UmbraItems.SHADOW_BOOTS.get());
        if(!hasH&&!hasC&&!hasL&&!hasB)return;
        Heritage heritage=readHeritage(hasH?h:hasC?c:hasL?l:b);
        ResourceLocation pattern=new ResourceLocation(Umbra.MOD_ID,"textures/entity/armor_"+heritage.serializedName()+".png");
        VertexConsumer shell=buffers.getBuffer(RenderType.entityCutoutNoCull(SHELL));\n        VertexConsumer glow=buffers.getBuffer(RenderType.eyes(pattern));
        helmet.copyFrom(base.head); body.copyFrom(base.body);
        rightArm.copyFrom(base.rightArm); leftArm.copyFrom(base.leftArm);
        rightLeg.copyFrom(base.rightLeg); leftLeg.copyFrom(base.leftLeg);
        rightBoot.copyFrom(base.rightLeg); leftBoot.copyFrom(base.leftLeg);
        if(hasH)helmet.render(pose,shell,light,OverlayTexture.NO_OVERLAY,1,1,1,1);\n        if(hasH)helmet.render(pose,glow,0xF000F0,OverlayTexture.NO_OVERLAY,1,1,1,1);
        if(hasC){body.render(pose,shell,light,OverlayTexture.NO_OVERLAY,1,1,1,1);rightArm.render(pose,shell,light,OverlayTexture.NO_OVERLAY,1,1,1,1);leftArm.render(pose,shell,light,OverlayTexture.NO_OVERLAY,1,1,1,1);body.render(pose,glow,0xF000F0,OverlayTexture.NO_OVERLAY,1,1,1,1);rightArm.render(pose,glow,0xF000F0,OverlayTexture.NO_OVERLAY,1,1,1,1);leftArm.render(pose,glow,0xF000F0,OverlayTexture.NO_OVERLAY,1,1,1,1);}
        if(hasL){rightLeg.render(pose,shell,light,OverlayTexture.NO_OVERLAY,1,1,1,1);leftLeg.render(pose,shell,light,OverlayTexture.NO_OVERLAY,1,1,1,1);rightLeg.render(pose,glow,0xF000F0,OverlayTexture.NO_OVERLAY,1,1,1,1);leftLeg.render(pose,glow,0xF000F0,OverlayTexture.NO_OVERLAY,1,1,1,1);}
        if(hasB){rightBoot.render(pose,shell,light,OverlayTexture.NO_OVERLAY,1,1,1,1);leftBoot.render(pose,shell,light,OverlayTexture.NO_OVERLAY,1,1,1,1);rightBoot.render(pose,glow,0xF000F0,OverlayTexture.NO_OVERLAY,1,1,1,1);leftBoot.render(pose,glow,0xF000F0,OverlayTexture.NO_OVERLAY,1,1,1,1);}
        int hits=Math.max(Math.max(readHits(h),readHits(c)),Math.max(readHits(l),readHits(b)));
        if(hits>0){
            VertexConsumer damage=buffers.getBuffer(RenderType.eyes(CRACKS));
            float alpha=Math.min(1F,0.28F+hits*0.1F);
            if(hasH)helmet.render(pose,damage,0xF000F0,OverlayTexture.NO_OVERLAY,1,0.12F,0.16F,alpha);
            if(hasC){body.render(pose,damage,0xF000F0,OverlayTexture.NO_OVERLAY,1,0.12F,0.16F,alpha);rightArm.render(pose,damage,0xF000F0,OverlayTexture.NO_OVERLAY,1,0.12F,0.16F,alpha);leftArm.render(pose,damage,0xF000F0,OverlayTexture.NO_OVERLAY,1,0.12F,0.16F,alpha);}
            if(hasL){rightLeg.render(pose,damage,0xF000F0,OverlayTexture.NO_OVERLAY,1,0.12F,0.16F,alpha);leftLeg.render(pose,damage,0xF000F0,OverlayTexture.NO_OVERLAY,1,0.12F,0.16F,alpha);}
            if(hasB){rightBoot.render(pose,damage,0xF000F0,OverlayTexture.NO_OVERLAY,1,0.12F,0.16F,alpha);leftBoot.render(pose,damage,0xF000F0,OverlayTexture.NO_OVERLAY,1,0.12F,0.16F,alpha);}
        }
    }
    private static Heritage readHeritage(ItemStack stack){return stack.hasTag()?Heritage.fromId(stack.getTag().getString("UmbraHeritage")):Heritage.NONE;}
    private static int readHits(ItemStack stack){return stack.hasTag()?stack.getTag().getInt("UmbraArmorHits"):0;}
}
