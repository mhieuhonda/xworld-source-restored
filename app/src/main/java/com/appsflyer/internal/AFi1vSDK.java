package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class AFi1vSDK {
    public String AFInAppEventType;
    public final WeakReference<Context> AFKeystoreWrapper;

    public AFi1vSDK(@NonNull Context context) {
        this.AFKeystoreWrapper = new WeakReference<>(context);
    }
}
