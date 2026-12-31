package com.oceanorealista.client;

import com.oceanorealista.OceanoRealista;
import com.oceanorealista.agua.Simulacion;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;

@EventBusSubscriber(modid = OceanoRealista.ID, value = Dist.CLIENT)
public class Comandos {
    @SubscribeEvent
    public static void registrar(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("water")
                .then(Commands.literal("clear").executes(contexto -> {
                    Simulacion.limpiar();
                    contexto.getSource().sendSuccess(() -> Component.literal("Agua eliminada"), false);
                    return 1;
                })));
    }
}
