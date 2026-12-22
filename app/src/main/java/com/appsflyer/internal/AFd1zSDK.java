package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.appsflyer.internal.AFc1cSDK;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFd1zSDK implements AFc1cSDK {
    private AFc1dSDK AFInAppEventParameterName;

    @NotNull
    private final AFh1uSDK AFInAppEventType;

    @NotNull
    private final Executor AFKeystoreWrapper;

    @NotNull
    private final ScheduledExecutorService valueOf;

    @NotNull
    private final AFc1kSDK values;

    public AFd1zSDK(@NotNull Executor executor, @NotNull ScheduledExecutorService scheduledExecutorService, @NotNull AFc1kSDK aFc1kSDK, @NotNull AFh1uSDK aFh1uSDK) {
        Intrinsics.checkNotNullParameter(executor, "");
        Intrinsics.checkNotNullParameter(scheduledExecutorService, "");
        Intrinsics.checkNotNullParameter(aFc1kSDK, "");
        Intrinsics.checkNotNullParameter(aFh1uSDK, "");
        this.AFKeystoreWrapper = executor;
        this.valueOf = scheduledExecutorService;
        this.values = aFc1kSDK;
        this.AFInAppEventType = aFh1uSDK;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final void AFInAppEventType() {
        AFc1cSDK.AFa1uSDK aFa1uSDK;
        AFc1dSDK aFc1dSDK = this.AFInAppEventParameterName;
        if (aFc1dSDK == null || (aFa1uSDK = aFc1dSDK.valueOf) == null) {
            return;
        }
        aFa1uSDK.valueOf();
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final void AFKeystoreWrapper(@NotNull Context context, @NotNull AFc1cSDK.AFa1uSDK aFa1uSDK) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(aFa1uSDK, "");
        Intrinsics.checkNotNullParameter(context, "");
        if (this.AFInAppEventParameterName != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
            }
            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this.AFInAppEventParameterName);
        }
        this.AFInAppEventParameterName = null;
        AFc1dSDK aFc1dSDK = new AFc1dSDK(this.AFKeystoreWrapper, this.valueOf, this.values, this.AFInAppEventType, aFa1uSDK);
        this.AFInAppEventParameterName = aFc1dSDK;
        if (context instanceof Activity) {
            aFc1dSDK.onActivityResumed((Activity) context);
        }
        Application applicationAFInAppEventParameterName = AFb1rSDK.AFInAppEventParameterName(context);
        if (applicationAFInAppEventParameterName != null) {
            applicationAFInAppEventParameterName.registerActivityLifecycleCallbacks(this.AFInAppEventParameterName);
        }
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final boolean values() {
        return this.AFInAppEventParameterName != null;
    }
}
