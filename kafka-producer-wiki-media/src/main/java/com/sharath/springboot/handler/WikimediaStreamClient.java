package com.sharath.springboot.handler;


import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import org.jetbrains.annotations.NotNull;

public class WikimediaStreamClient {

    private final OkHttpClient client = new OkHttpClient();

    public void connect(EventSourceListener listener) {

        Request request = new Request.Builder()
                .url("https://stream.wikimedia.org/v2/stream/recentchange")
                .header("User-Agent", "sharath-kafka-tutorial/1.0 (your-email@example.com)")
                .build();
        okhttp3.sse.EventSources.createFactory(client)
                .newEventSource(request, listener);
    }
}