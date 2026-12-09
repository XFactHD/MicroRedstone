package io.github.xfacthd.microredstone.common.data.library;

import io.github.xfacthd.microredstone.common.net.payload.clientbound.ClientboundCircuitLibraryPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public final class CircuitLibrarySync {
    public static void onPlayerConnect(PlayerEvent.PlayerLoggedInEvent event) {
        ServerPlayer player = (ServerPlayer) event.getEntity();
        ServerCircuitLibrary library = ServerCircuitLibrary.get(player.level().getServer());
        List<CircuitLibraryEntry> entries = library.getEntriesForPlayer(event.getEntity().getUUID());
        if (!entries.isEmpty()) {
            PacketDistributor.sendToPlayer(player, new ClientboundCircuitLibraryPayload(entries));
        }
    }

    private CircuitLibrarySync() { }
}
