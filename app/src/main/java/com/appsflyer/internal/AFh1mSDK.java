package com.appsflyer.internal;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AFh1mSDK extends Observable {
    public final String AFLogger;
    long afRDLog;
    final Runnable valueOf;
    public final String values;
    public final Map<String, Object> AFKeystoreWrapper = new HashMap();
    public AFa1ySDK afDebugLog = AFa1ySDK.NOT_STARTED;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFh1mSDK$5, reason: invalid class name */
    public class AnonymousClass5 implements Observer {
        public AnonymousClass5() {
        }

        @Override // java.util.Observer
        public final void update(Observable observable, Object obj) {
            AFh1mSDK.this.valueOf.run();
        }
    }

    public enum AFa1ySDK {
        NOT_STARTED,
        STARTED,
        FINISHED
    }

    public AFh1mSDK(String str, String str2, Runnable runnable) {
        this.valueOf = runnable;
        this.values = str2;
        this.AFLogger = str;
    }

    public final void AFInAppEventParameterName() {
        this.AFKeystoreWrapper.put("source", this.values);
        this.AFKeystoreWrapper.put("type", this.AFLogger);
        this.AFKeystoreWrapper.put("latency", Long.valueOf(System.currentTimeMillis() - this.afRDLog));
        this.afDebugLog = AFa1ySDK.FINISHED;
        setChanged();
        notifyObservers();
    }

    public abstract void valueOf(Context context);
}
