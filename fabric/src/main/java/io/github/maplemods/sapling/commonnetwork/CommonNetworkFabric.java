// Common Networking by mysticdrew, MIT License (see licenses/common-networking.txt)
package io.github.maplemods.sapling.commonnetwork;

import io.github.maplemods.sapling.commonnetwork.networking.FabricNetworkHandler;
import io.github.maplemods.sapling.commonnetwork.networking.data.Side;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class CommonNetworkFabric implements ModInitializer
{

    public CommonNetworkFabric()
    {
    }

    @Override
    public void onInitialize()
    {
        var env = FabricLoader.getInstance().getEnvironmentType().equals(EnvType.CLIENT) ? Side.CLIENT : Side.SERVER;
        new CommonNetworkMod(new FabricNetworkHandler(env));
    }

}
