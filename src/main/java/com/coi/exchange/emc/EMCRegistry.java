package com.coi.exchange.emc;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

import java.util.HashMap;
import java.util.Map;

public class EMCRegistry {
    private static final Map<Item, Integer> emcValues = new HashMap<>();


    public static void registerEMC(Item item, int emcValue) {
        emcValues.put(item, emcValue);
    }


    public static int getEMC(Item item) {
        return emcValues.getOrDefault(item, 0);
    }


    public static void initializeEMC() {
        registerEMC(Items.DIAMOND, 8192);
        registerEMC(Items.IRON_INGOT, 256);

    }
}

