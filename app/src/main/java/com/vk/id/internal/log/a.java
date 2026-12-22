package com.vk.id.internal.log;

import android.util.Log;
import com.vk.id.internal.log.LogEngine;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements LogEngine {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.vk.id.internal.log.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0344a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogEngine.LogLevel.values().length];
            try {
                iArr[LogEngine.LogLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogEngine.LogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogEngine.LogLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.vk.id.internal.log.LogEngine
    public void log(@NotNull LogEngine.LogLevel logLevel, @NotNull String tag, @NotNull String message, Throwable th2) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        int i10 = C0344a.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i10 == 1) {
            Log.i(tag, message);
        } else {
            if (i10 != 3) {
                return;
            }
            Log.e(tag, message, th2);
        }
    }
}
