
package com.example.shopeasy.di;

import android.content.Context;

import com.example.shopeasy.core.database.AppDatabase;
import com.example.shopeasy.core.network.RetrofitClient;

import retrofit2.Retrofit;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AppContainer {

    private final AppDatabase database;

    private final Retrofit retrofit;

    private final ExecutorService executorService;

    public AppContainer(Context context) {

        Context appContext = context.getApplicationContext();

        // Local database
        database = AppDatabase.getInstance(appContext);

        // Remote API client
        retrofit = RetrofitClient.getInstance();

        // Background execution
        executorService = Executors.newFixedThreadPool(4);
    }

    public AppDatabase getDatabase() {
        return database;
    }

    public Retrofit getRetrofit() {
        return retrofit;
    }

    public ExecutorService getExecutorService() {
        return executorService;
    }
}
