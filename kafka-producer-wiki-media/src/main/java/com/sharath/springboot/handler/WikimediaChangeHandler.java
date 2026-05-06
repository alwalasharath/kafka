package com.sharath.springboot.handler;

import com.sharath.springboot.producer.WikiMediaProducer;
import okhttp3.Response;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.stereotype.Component;

@Component
public class WikimediaChangeHandler extends EventSourceListener {

    private final WikiMediaProducer producer;

    public WikimediaChangeHandler(WikiMediaProducer producer) {
        this.producer = producer;
    }

    @Override
    public void onOpen(@NotNull EventSource eventSource, @NotNull Response response) {
        System.out.println("Connection opened");
    }

    @Override
    public void onEvent(@NotNull EventSource eventSource,
                        @Nullable String id,
                        @Nullable String type,
                        @NotNull String data) {
        System.out.println("Event received: " + data);
        producer.sendMessage(data);
    }

    @Override
    public void onClosed(@NotNull EventSource eventSource) {
        System.out.println("Connection closed");
    }

    @Override
    public void onFailure(@NotNull EventSource eventSource,  // 👈 added @NotNull
                          @Nullable Throwable t,
                          @Nullable Response response) {
        System.out.println("⚠️ Wikimedia stream error");

        if (t != null) {
            System.out.println("Exception: " + t.getMessage());
        }

        if (response != null) {
            System.out.println("HTTP Status: " + response.code());
        }

        System.out.println("🔁 Attempting reconnect...");
    }
}