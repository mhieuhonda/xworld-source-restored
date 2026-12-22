package io.adjoe.core.net;

import io.adjoe.passkey.PasskeyClient;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PasskeyClient f26479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cf f26480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i7 f26481c;

    public q4(PasskeyClient passkey, cf sharedPreferenceRepository, i7 passkeyHolder) {
        Intrinsics.checkNotNullParameter(passkey, "passkey");
        Intrinsics.checkNotNullParameter(sharedPreferenceRepository, "sharedPreferenceRepository");
        Intrinsics.checkNotNullParameter(passkeyHolder, "passkeyHolder");
        this.f26479a = passkey;
        this.f26480b = sharedPreferenceRepository;
        this.f26481c = passkeyHolder;
    }
}
