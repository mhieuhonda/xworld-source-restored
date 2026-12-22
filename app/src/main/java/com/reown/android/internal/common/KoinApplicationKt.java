package com.reown.android.internal.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mj.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\"\u0010\u0001\u001a\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lmj/b;", "wcKoinApp", "Lmj/b;", "getWcKoinApp", "()Lmj/b;", "setWcKoinApp", "(Lmj/b;)V", "android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKoinApplication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KoinApplication.kt\ncom/reown/android/internal/common/KoinApplicationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5:1\n1#2:6\n*E\n"})
public final class KoinApplicationKt {

    @NotNull
    private static b wcKoinApp;

    static {
        b bVarInit = b.Companion.init();
        bVarInit.createEagerInstances();
        wcKoinApp = bVarInit;
    }

    @NotNull
    public static final b getWcKoinApp() {
        return wcKoinApp;
    }

    public static final void setWcKoinApp(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        wcKoinApp = bVar;
    }
}
