package com.obsydian.gungensApiService;

import com.google.gson.Gson;
import com.obsydian.gungensApiService.models.ApiRequest;
import com.obsydian.gungensApiService.services.AuthService;
import io.javalin.Javalin;
import io.javalin.http.Context;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;


public class ApiServer {

    private static final Logger log = LoggerFactory.getLogger(ApiServer.class);
    private Javalin app;
    public int port = 6700;
    Gson gson = new Gson();
    private final AuthService authService;

    public ApiServer(AuthService authService) {
        this.authService = authService;
    }

    public void start() {
        app = Javalin.create(javalinConfig -> {
            javalinConfig.router.mount(router -> {
                router.beforeMatched(authService::handleAccess);
            }).apiBuilder(()->{

            });
        }).start(port);
    }
    private void handleIncomingRequest(Context ctx) {
        ApiRequest request = gson.fromJson(ctx.body(), ApiRequest.class);
        if (request == null) {
            ctx.status(400).result(gson.toJson(Map.of("message", "Invalid request")));
            return;
        }
        log.info(gson.toJson(request));
    }
    public void stop() {
        if (app != null) {
            app.stop();
        }
    }
}
