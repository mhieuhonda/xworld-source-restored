package io.adjoe.core.net;

import io.adjoe.passkey.PasskeyData;
import io.adjoe.storage.Storage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Storage f26205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PasskeyData f26206b;

    public i7(Storage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f26205a = storage;
        this.f26206b = (PasskeyData) storage.getObject("rcp", PasskeyData.class, false);
    }
}
