package com.vk.id;

import android.content.Context;
import com.vk.id.VKID;
import com.vk.id.c;
import com.vk.id.internal.api.VKIDApiService;
import com.vk.id.internal.auth.g;
import com.vk.id.internal.auth.h;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthResultHandler {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final sa.a f23610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.vk.id.internal.auth.b f23611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final pa.b f23612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ua.a f23613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f23614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final VKIDApiService f23615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ta.a f23616h;

    public AuthResultHandler(@NotNull Context appContext, @NotNull sa.a dispatchers, @NotNull com.vk.id.internal.auth.b callbacksHolder, @NotNull pa.b deviceIdProvider, @NotNull ua.a prefsStore, @NotNull h serviceCredentials, @NotNull VKIDApiService api) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(callbacksHolder, "callbacksHolder");
        Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        Intrinsics.checkNotNullParameter(prefsStore, "prefsStore");
        Intrinsics.checkNotNullParameter(serviceCredentials, "serviceCredentials");
        Intrinsics.checkNotNullParameter(api, "api");
        this.f23609a = appContext;
        this.f23610b = dispatchers;
        this.f23611c = callbacksHolder;
        this.f23612d = deviceIdProvider;
        this.f23613e = prefsStore;
        this.f23614f = serviceCredentials;
        this.f23615g = api;
        com.vk.id.internal.log.d dVar = com.vk.id.internal.log.d.INSTANCE;
        String simpleName = AuthResultHandler.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.f23616h = dVar.createLoggerForTag$vkid_release(simpleName);
    }

    public final void a(c cVar) {
        Iterator<T> it = this.f23611c.getAll().iterator();
        while (it.hasNext()) {
            ((VKID.a) it.next()).onFail(cVar);
        }
        this.f23611c.clear();
    }

    public final void b(AccessToken accessToken) {
        Iterator<T> it = this.f23611c.getAll().iterator();
        while (it.hasNext()) {
            ((VKID.a) it.next()).onSuccess(accessToken);
        }
        this.f23611c.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(com.vk.id.internal.auth.g.e r21, kotlin.coroutines.e r22) {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.AuthResultHandler.c(com.vk.id.internal.auth.g$e, kotlin.coroutines.e):java.lang.Object");
    }

    public final c d(g gVar) {
        if (gVar instanceof g.b) {
            return new c.a(((g.b) gVar).getMessage());
        }
        if (gVar instanceof g.c) {
            g.c cVar = (g.c) gVar;
            return new c.f(cVar.getMessage(), cVar.getError());
        }
        if (gVar instanceof g.a) {
            g.a aVar = (g.a) gVar;
            return new c.e(aVar.getMessage(), aVar.getError());
        }
        if (gVar instanceof g.e) {
            throw new IllegalStateException("AuthResult is Success and cannot be converted to fail!");
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Object handle$vkid_release(@NotNull g gVar, @NotNull e<? super Unit> eVar) {
        if (!(gVar instanceof g.e)) {
            a(d(gVar));
            return Unit.INSTANCE;
        }
        g.e eVar2 = (g.e) gVar;
        if (eVar2.getExpireTime() < com.vk.id.internal.util.e.currentTime()) {
            this.f23616h.error("OAuth code is old, there is a big chance auth will fail", null);
        }
        if (eVar2.getOauth() != null) {
            Object objC = c(eVar2, eVar);
            return objC == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
        }
        a(new c.C0341c("OAuth provider response does not have necessary OAuth data."));
        return Unit.INSTANCE;
    }
}
