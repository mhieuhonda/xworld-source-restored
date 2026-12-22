package io.adjoe.core.net;

import io.adjoe.storage.Storage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Storage f26606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26607b;

    public u5(Storage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f26606a = storage;
        this.f26607b = storage.get("full-app-list-sent_state", false);
    }
}
