package com.vk.id.internal.auth;

import com.vk.id.VKID;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Set f23685a = Collections.newSetFromMap(new ConcurrentHashMap());

    public final void add(@NotNull VKID.a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f23685a.add(callback);
    }

    public final void clear() {
        this.f23685a.clear();
    }

    @NotNull
    public final Set<VKID.a> getAll() {
        Set<VKID.a> authCallbacks = this.f23685a;
        Intrinsics.checkNotNullExpressionValue(authCallbacks, "authCallbacks");
        return authCallbacks;
    }
}
