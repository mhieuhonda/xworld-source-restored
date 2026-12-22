package io.adjoe.core.net;

import io.adjoe.storage.Storage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Storage f26195a;

    public i0(Storage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f26195a = storage;
        storage.get("iaf", false);
    }
}
