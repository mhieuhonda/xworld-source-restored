package com.appsflyer.internal;

import android.content.Intent;
import com.appsflyer.AFLogger;
import java.util.ConcurrentModificationException;
import kotlin.Result;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFh1aSDK {

    @NotNull
    final Intent AFInAppEventType;

    public AFh1aSDK(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.AFInAppEventType = intent;
    }

    public final Intent AFInAppEventType(@NotNull final String str, final long j10) {
        Intrinsics.checkNotNullParameter(str, "");
        Function0<Intent> function0 = new Function0<Intent>() { // from class: com.appsflyer.internal.AFh1aSDK.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
            public final Intent invoke() {
                return AFh1aSDK.this.AFInAppEventType.putExtra(str, j10);
            }
        };
        StringBuilder sb2 = new StringBuilder("Error while trying to write ");
        sb2.append(str);
        sb2.append(" extra to intent");
        return (Intent) valueOf(function0, sb2.toString(), null, true);
    }

    public final String AFKeystoreWrapper(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Function0<String> function0 = new Function0<String>() { // from class: com.appsflyer.internal.AFh1aSDK.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: valueOf, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return AFh1aSDK.this.AFInAppEventType.getStringExtra(str);
            }
        };
        StringBuilder sb2 = new StringBuilder("Error while trying to read ");
        sb2.append(str);
        sb2.append(" extra from intent");
        return (String) valueOf(function0, sb2.toString(), null, true);
    }

    public final <T> T valueOf(Function0<? extends T> function0, String str, T t10, boolean z10) {
        Object objM4919constructorimpl;
        Object objM4919constructorimpl2;
        synchronized (this.AFInAppEventType) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4919constructorimpl = (T) Result.m4919constructorimpl(function0.invoke());
            } finally {
            }
            kotlin.reflect.d[] dVarArr = {Reflection.getOrCreateKotlinClass(ConcurrentModificationException.class), Reflection.getOrCreateKotlinClass(ArrayIndexOutOfBoundsException.class)};
            Throwable thM4922exceptionOrNullimpl = Result.m4922exceptionOrNullimpl(objM4919constructorimpl);
            if (thM4922exceptionOrNullimpl != null) {
                try {
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4919constructorimpl2 = Result.m4919constructorimpl(kotlin.l.createFailure(th2));
                }
                if (!z.contains(dVarArr, Reflection.getOrCreateKotlinClass(thM4922exceptionOrNullimpl.getClass()))) {
                    throw thM4922exceptionOrNullimpl;
                }
                if (z10) {
                    t10 = (T) valueOf(function0, str, t10, false);
                } else {
                    AFLogger.afErrorLog(str, thM4922exceptionOrNullimpl, false, false);
                }
                objM4919constructorimpl2 = Result.m4919constructorimpl(t10);
                objM4919constructorimpl = (T) objM4919constructorimpl2;
            }
            kotlin.l.throwOnFailure(objM4919constructorimpl);
        }
        return (T) objM4919constructorimpl;
    }

    public final boolean values(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: com.appsflyer.internal.AFh1aSDK.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: AFInAppEventParameterName, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(AFh1aSDK.this.AFInAppEventType.hasExtra(str));
            }
        };
        StringBuilder sb2 = new StringBuilder("Error while trying to check presence of ");
        sb2.append(str);
        sb2.append(" extra from intent");
        Boolean bool = (Boolean) valueOf(function0, sb2.toString(), Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
