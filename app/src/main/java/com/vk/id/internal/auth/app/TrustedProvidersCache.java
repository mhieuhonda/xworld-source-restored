package com.vk.id.internal.auth.app;

import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.g0;
import kotlin.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TrustedProvidersCache {
    public static final int $stable;

    @NotNull
    public static final a Companion;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f23670f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f23671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sa.a f23674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f23675e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List a(String str, int i10) {
            return f0.listOf((Object[]) new d[]{new d(str, "48761eef50ee53afc4cc9c5f10e6bde7f8f5b82f", i10), new d(str, "86259288a43f6c409a922bc3ce40ba08085bbadb", i10)});
        }

        public a() {
        }
    }

    static {
        a aVar = new a(null);
        Companion = aVar;
        $stable = 8;
        f23670f = g0.flatten(f0.listOf((Object[]) new List[]{aVar.a("com.vkontakte.android", 3), aVar.a("com.vk.im", 2), aVar.a("com.vk.calls", 1)}));
    }

    public TrustedProvidersCache(@NotNull i api, @NotNull String clientId, @NotNull String clientSecret, @NotNull sa.a dispatchers) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.f23671a = api;
        this.f23672b = clientId;
        this.f23673c = clientSecret;
        this.f23674d = dispatchers;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.e r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1
            if (r0 == 0) goto L13
            r0 = r6
            com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1 r0 = (com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1 r0 = new com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r0 = r0.L$0
            com.vk.id.internal.auth.app.TrustedProvidersCache r0 = (com.vk.id.internal.auth.app.TrustedProvidersCache) r0
            kotlin.l.throwOnFailure(r6)
            goto L50
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            kotlin.l.throwOnFailure(r6)
            sa.a r6 = r5.f23674d
            kotlinx.coroutines.CoroutineDispatcher r6 = r6.getIo()
            com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$2 r2 = new com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$2
            r2.<init>(r5, r3)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r0 = r5
        L50:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.getValue()
            boolean r1 = kotlin.Result.m4925isFailureimpl(r6)
            if (r1 == 0) goto L5d
            goto L5e
        L5d:
            r3 = r6
        L5e:
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L66
            java.util.List r3 = kotlin.collections.f0.emptyList()
        L66:
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.List r6 = com.vk.id.internal.auth.app.TrustedProvidersCache.f23670f
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.List r6 = kotlin.collections.p0.plus(r3, r6)
            r0.f23675e = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.internal.auth.app.TrustedProvidersCache.a(kotlin.coroutines.e):java.lang.Object");
    }

    public final Object getSilentAuthProviders(@NotNull kotlin.coroutines.e<? super List<d>> eVar) {
        List list = this.f23675e;
        return list == null ? a(eVar) : list;
    }
}
