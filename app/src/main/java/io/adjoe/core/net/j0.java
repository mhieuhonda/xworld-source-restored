package io.adjoe.core.net;

import io.adjoe.storage.Storage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Storage f26219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26220b;

    public j0(Storage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f26219a = storage;
        this.f26220b = storage.get("iua", false);
    }
}
