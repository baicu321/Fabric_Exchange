package com.coi.exchange;

import com.coi.exchange.emc.EMCRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.text.Text;

public class ExchangeFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        ItemTooltipCallback.EVENT.register((stack, context, lines) -> {
            int emc = EMCRegistry.getEMC(stack.getItem());
            if (emc > 0) {
                lines.add(Text.literal("EMC: " + emc));
            }
        });
    }
}