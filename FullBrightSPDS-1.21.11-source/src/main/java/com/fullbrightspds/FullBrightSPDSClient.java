package com.fullbrightspds;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public final class FullBrightSPDSClient implements ClientModInitializer {
    private static final int SPEAR_HOTBAR_INDEX = 8; // Hotbar slot 9 (Java indexes from 0)

    private boolean swapping = false;
    private int previousSlot = -1;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.START_CLIENT_TICK.register(this::onClientTick);
    }

    private void onClientTick(Minecraft client) {
        if (client.player == null || client.level == null) {
            swapping = false;
            previousSlot = -1;
            return;
        }

        var inventory = client.player.getInventory();
        ItemStack spearStack = inventory.getItem(SPEAR_HOTBAR_INDEX);
        boolean spearReady = isSpear(spearStack);

        // While left mouse is held, switch only from a safe/non-weapon item.
        boolean leftHeld = client.options.keyAttack.isDown();

        if (swapping) {
            // Do not fight the player's manual slot changes.
            if (inventory.selected != SPEAR_HOTBAR_INDEX || !spearReady) {
                swapping = false;
                previousSlot = -1;
                return;
            }

            if (!leftHeld) {
                inventory.selected = previousSlot;
                swapping = false;
                previousSlot = -1;
            }
            return;
        }

        if (!leftHeld || !spearReady) {
            return;
        }

        int currentSlot = inventory.selected;
        if (currentSlot == SPEAR_HOTBAR_INDEX) {
            return;
        }

        ItemStack heldStack = inventory.getSelected();
        if (!isSafeTriggerItem(heldStack)) {
            return;
        }

        previousSlot = currentSlot;
        inventory.selected = SPEAR_HOTBAR_INDEX;
        swapping = true;
    }

    private static boolean isSpear(ItemStack stack) {
        if (stack.isEmpty()) return false;
        String path = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        return path.equals("spear") || path.endsWith("_spear");
    }

    /**
     * Allows empty hand, Wind Charge, Golden Apples, and other non-weapon items.
     * Weapons are deliberately blocked to prevent sword/mace/axe attribute swapping.
     */
    private static boolean isSafeTriggerItem(ItemStack stack) {
        if (stack.isEmpty()) return true;

        Item item = stack.getItem();
        if (item == Items.WIND_CHARGE
                || item == Items.GOLDEN_APPLE
                || item == Items.ENCHANTED_GOLDEN_APPLE) {
            return true;
        }

        ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
        String path = id.getPath();

        // Protect all common weapon families, including every spear tier.
        if (path.endsWith("_sword")
                || path.endsWith("_axe")
                || path.endsWith("_spear")
                || path.equals("mace")
                || path.equals("trident")
                || path.equals("bow")
                || path.equals("crossbow")) {
            return false;
        }

        // Other non-weapon items are treated as eligible trigger items.
        return true;
    }
}
