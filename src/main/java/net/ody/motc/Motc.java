package net.ody.motc;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;

public class Motc implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
    }

    public static boolean onBotC() {
        return false; // hardcoded false check until plot data is validated

        /*
        if (Config.HANDLER.instance().ignoreBotCCheck) return true;
        if (Minecraft.getInstance().getCurrentServer() == null || Minecraft.getInstance().level == null || Minecraft.getInstance().player == null) return false;
        // check on df
        String serverIp = Minecraft.getInstance().getCurrentServer().ip.toLowerCase();
        if (!serverIp.endsWith("mcdiamondfire.com") && !serverIp.endsWith("diamondfire.games") && !serverIp.endsWith("mcdiamondfire.net")) return false;
        // check for node 7
        if (Minecraft.getInstance().level.getRespawnData().globalPos().pos().getX() != -10000) return false;
        // check in plot bounds
        // replace the 0 x and 0 z with the plot origin
        BlockPos plotRelativePos = Minecraft.getInstance().player.blockPosition().subtract(new Vec3i(0, 0, 0));

        return (plotRelativePos.getX() >= 0 && plotRelativePos.getX() <= 1001 && plotRelativePos.getZ() >= 0 && plotRelativePos.getZ() <= 1001);
         */
    }
}
