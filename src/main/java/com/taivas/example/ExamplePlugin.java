package com.taivas.example;

import com.taivas.mb2_plugin_lib.schema.*;
import com.taivas.plugin.Plugin;
import com.taivas.rcon.RconClient;
import com.taivas.settings.Settings;

import java.io.IOException;

public class ExamplePlugin implements Plugin {

    private RconClient rcon;
    private String helloWorldMessage;

    @Override
    public String getPluginName() {
        return "Example Plugin";
    }

    @Override
    public void onPluginActivate(RconClient rcon, Settings settings) {
        try {
            this.rcon = rcon;
            settings.rebuild()
                    .withDefault("example-plugin.message", "Hello World!")
                    .build();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        helloWorldMessage = settings.get("example-plugin.message");
    }

    @Override
    public void onPluginDeactivate() {

    }

    @Override
    public void onAdminSay(AdminSayEvent adminSayEvent) {

    }

    @Override
    public void onClientBegin(ClientBeginEvent clientBeginEvent) {

    }

    @Override
    public void onClientConnect(ClientConnectEvent clientConnectEvent) {

    }

    @Override
    public void onClientDisconnect(ClientDisconnectEvent clientDisconnectEvent) {

    }

    @Override
    public void onClientSpawned(ClientSpawnedEvent clientSpawnedEvent) {

    }

    @Override
    public void onClientUserinfoChanged(ClientUserinfoChangedEvent clientUserinfoChangedEvent) {

    }

    @Override
    public void onFragLimitHit(FragLimitHitEvent fragLimitHitEvent) {

    }

    @Override
    public void onInitGame(InitGameEvent initGameEvent) {

    }

    @Override
    public void onKill(KillEvent killEvent) {

    }

    @Override
    public void onSay(SayEvent sayEvent) {
        if (sayEvent.getChatChannel() != ChatChannel.SAY) {
            return;
        }

        String message = sayEvent.getMessage();
        if (message.startsWith("!hello")) {
            rcon.tell(sayEvent.getSlot(), helloWorldMessage);
        }
    }

    @Override
    public void onSendingGameReport(SendingGameReportEvent sendingGameReportEvent) {

    }

    @Override
    public void onServerInitialization(ServerInitializationEvent serverInitializationEvent) {

    }

    @Override
    public void onShutdownGame(ShutdownGameEvent shutdownGameEvent) {

    }

    @Override
    public void onSmod(SmodEvent smodEvent) {

    }
}
