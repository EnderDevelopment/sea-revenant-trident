package com.example.tridentdrowned;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.zombie.Drowned;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class TridentDrownedEntity extends Drowned {
    public TridentDrownedEntity(EntityType<? extends TridentDrownedEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void populateDefaultEquipmentSlots(net.minecraft.util.RandomSource random, net.minecraft.world.DifficultyInstance difficulty) {
        super.populateDefaultEquipmentSlots(random, difficulty);
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.TRIDENT));
        this.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.TRIDENT));
        this.setDropChance(EquipmentSlot.MAINHAND, 0.085F);
        this.setDropChance(EquipmentSlot.OFFHAND, 0.0F);
    }

    public ItemStack getBackTrident() {
        return new ItemStack(Items.TRIDENT);
    }
}
