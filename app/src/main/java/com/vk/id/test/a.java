package com.vk.id.test;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements com.vk.id.internal.api.b {
    public static final int $stable = 8;

    public a(@NotNull f mockApi) {
        Intrinsics.checkNotNullParameter(mockApi, "mockApi");
    }

    @Override // com.vk.id.internal.api.b
    @NotNull
    public e getSilentAuthProviders(@NotNull String clientId, @NotNull String clientSecret) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Result.Companion companion = Result.INSTANCE;
        return new e(Result.m4919constructorimpl(new VKIDSilentAuthProvidersResponse(kotlinx.serialization.json.internal.b.NULL)));
    }

    @Override // com.vk.id.internal.api.b
    @NotNull
    public e getToken(@NotNull String code, @NotNull String codeVerifier, @NotNull String clientId, @NotNull String clientSecret, @NotNull String deviceId, @NotNull String redirectUri) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        throw null;
    }
}
