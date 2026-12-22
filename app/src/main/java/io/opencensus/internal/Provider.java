package io.opencensus.internal;

import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes6.dex */
public final class Provider {
    private Provider() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T createInstance(Class<?> cls, Class<T> cls2) {
        try {
            return (T) cls.asSubclass(cls2).getConstructor(null).newInstance(null);
        } catch (Exception e10) {
            throw new ServiceConfigurationError("Provider " + cls.getName() + " could not be instantiated.", e10);
        }
    }
}
