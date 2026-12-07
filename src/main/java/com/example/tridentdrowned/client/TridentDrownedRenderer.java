package com.example.tridentdrowned.client;

import com.example.tridentdrowned.TridentDrownedEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.DrownedRenderer;
import net.minecraft.resources.Identifier;

public class TridentDrownedRenderer extends DrownedRenderer {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath("tridentdrowned", "textures/entity/trident_drowned.png");

    public TridentDrownedRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public Identifier getTextureLocation(net.minecraft.client.renderer.entity.state.ZombieRenderState state) {
        return TEXTURE;
    }
}
