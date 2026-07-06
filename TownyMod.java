
package com.towny.mod;

import com.towny.mod.claim.ClaimManager;
import com.towny.mod.data.TownManager;
import com.towny.mod.protection.*;

import net.fabricmc.api.ModInitializer;

public class TownyMod implements ModInitializer {

    private static TownManager townManager;
    private static ClaimManager claimManager;

    @Override
    public void onInitialize() {

        townManager = new TownManager();
        claimManager = new ClaimManager(townManager);

        BreakProtection.register();
        PlaceProtection.register();
        InteractionProtection.register();

        System.out.println("[TownyMod] Loaded");
    }

    public static TownManager getTownManager() {
        return townManager;
    }

    public static ClaimManager getClaimManager() {
        return claimManager;
    }
}
