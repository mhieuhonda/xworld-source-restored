package io.adjoe.core.net;

import io.adjoe.sdk.TelemetryConfig;
import io.adjoe.storage.Storage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class hf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Storage f26189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TelemetryConfig f26190b;

    public hf(Storage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.f26189a = storage;
        this.f26190b = (TelemetryConfig) storage.getObject("telemetry_config", TelemetryConfig.class, false);
    }
}
