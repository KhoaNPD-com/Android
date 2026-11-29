
package com.example.shopeasy;

import android.app.Application;

import com.example.shopeasy.di.AppContainer;

public class ECommerceApplication extends Application {

    private AppContainer appContainer;

    @Override
    public void onCreate() {
        super.onCreate();

        appContainer = new AppContainer(this);
    }

    public AppContainer getAppContainer() {
        return appContainer;
    }
}
