package io.adjoe.core.net;

import io.adjoe.sdk.connect.bridge.ApplicationClickInfo;
import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class jd implements kd {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Time f26249d = TimeKt.days(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Storage f26250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f26251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Map f26252c;

    public jd(Storage storage, j0 authenticationStateHolder) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(authenticationStateHolder, "authenticationStateHolder");
        this.f26250a = storage;
        this.f26251b = authenticationStateHolder;
        this.f26252c = storage.getObjectMap("rcc", ApplicationClickInfo.class, kotlin.collections.c1.emptyMap());
    }
}
