// Common Networking by mysticdrew, MIT License (see licenses/common-networking.txt)
package io.github.maplemods.sapling.commonnetwork;


import io.github.maplemods.sapling.commonnetwork.networking.ForgeNetworkHandler;
import io.github.maplemods.sapling.commonnetwork.networking.data.Side;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLLoader;

public class CommonNetworkForge
{
    public CommonNetworkForge(FMLJavaModLoadingContext context)
    {
        FMLCommonSetupEvent.getBus(context.getModBusGroup()).addListener(this::commonSetupEvent);
    }

    public void commonSetupEvent(FMLCommonSetupEvent event)
    {
        new CommonNetworkMod(new ForgeNetworkHandler(FMLLoader.getDist().isClient() ? Side.CLIENT : Side.SERVER));
    }
}
