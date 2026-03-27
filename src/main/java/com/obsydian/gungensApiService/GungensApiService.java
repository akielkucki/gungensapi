package com.obsydian.gungensApiService;

import com.obsydian.gungensApiService.services.AuthService;
import com.stripe.Stripe;
import org.bukkit.plugin.java.JavaPlugin;

public final class GungensApiService extends JavaPlugin {

    private ApiServer apiServer;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        Stripe.apiKey = getConfig().getString("stripe.secret-key", "");
        String apiKey = getConfig().getString("api.key", "");

        if (apiKey.isEmpty()) {
            getLogger().severe("No API key configured in config.yml! API server will not start.");
            return;
        }

        AuthService authService = new AuthService(apiKey);
        apiServer = new ApiServer(authService);
        apiServer.start();
        getLogger().info("API server started on port " + apiServer.port);
    }

    @Override
    public void onDisable() {
        if (apiServer != null) {
            apiServer.stop();
            getLogger().info("API server stopped");
        }
    }
}
