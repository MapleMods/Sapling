// Common Networking by mysticdrew, MIT License (see licenses/common-networking.txt)
package io.github.maplemods.sapling.commonnetwork;


import io.github.maplemods.sapling.commonnetwork.networking.NeoForgeNetworkHandler;
import io.github.maplemods.sapling.commonnetwork.networking.PacketRegistrationHandler;
import io.github.maplemods.sapling.commonnetwork.networking.data.Side;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLLoader;


public class CommonNetworkNeoForge
{
    private final PacketRegistrationHandler handler;

    public CommonNetworkNeoForge(IEventBus eventBus)
    {

        eventBus.addListener(this::commonSetupEvent);
        handler = new NeoForgeNetworkHandler(FMLLoader.getCurrent().getDist().isClient() ? Side.CLIENT : Side.SERVER);
        eventBus.register(handler);
    }

    public void commonSetupEvent(FMLCommonSetupEvent event)
    {
        new CommonNetworkMod(handler);
    }
}
