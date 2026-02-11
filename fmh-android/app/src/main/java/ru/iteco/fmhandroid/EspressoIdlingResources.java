package ru.iteco.fmhandroid;

import androidx.annotation.NonNull;
import androidx.test.espresso.idling.CountingIdlingResource;


public final class EspressoIdlingResources {
    private static final String RESOURCE_NAME = "GLOBAL";
    private static final CountingIdlingResource idlingResource = new CountingIdlingResource(RESOURCE_NAME);

    private EspressoIdlingResources() {
    }


    public static void increment() {
        idlingResource.increment();
    }


    public static void decrement() {
        if (!idlingResource.isIdleNow()) {
            idlingResource.decrement();
        }
    }


    @NonNull
    public static CountingIdlingResource getIdlingResource() {
        return idlingResource;
    }
}
