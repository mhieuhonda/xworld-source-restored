package androidx.credentials;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f12900a;

    public h1(@NotNull j credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        this.f12900a = credential;
    }

    @NotNull
    public final j getCredential() {
        return this.f12900a;
    }
}
