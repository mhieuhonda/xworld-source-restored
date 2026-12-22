package com.vk.id.internal.auth;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f23686a;

    @NotNull
    public static final c INSTANCE = new c();
    public static final int $stable = 8;

    public interface a {
        void onAuthResult(@NotNull g gVar);
    }

    public final a getListener$vkid_release() {
        return f23686a;
    }

    public final void onAuthResult$vkid_release(@NotNull g authResult) {
        Intrinsics.checkNotNullParameter(authResult, "authResult");
        a aVar = f23686a;
        if (aVar != null) {
            aVar.onAuthResult(authResult);
        }
    }

    public final void setListener$vkid_release(a aVar) {
        f23686a = aVar;
    }
}
