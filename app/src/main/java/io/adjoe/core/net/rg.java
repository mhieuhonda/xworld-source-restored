package io.adjoe.core.net;

import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class rg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Storage f26547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f26548b;

    public rg(Storage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f26547a = storage;
        this.f26548b = Storage.getObjectMap$default(storage, "viewedCampaigns", Time.class, false, 4, null);
    }
}
