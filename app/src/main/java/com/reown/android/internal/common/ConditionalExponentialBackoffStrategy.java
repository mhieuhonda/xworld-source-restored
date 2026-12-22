package com.reown.android.internal.common;

import com.reown.android.relay.ConnectionType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.f;
import la.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/reown/android/internal/common/ConditionalExponentialBackoffStrategy;", "Lla/a;", "", "initialDurationMillis", "maxDurationMillis", "Lcom/reown/android/relay/ConnectionType;", "connectionType", "<init>", "(JJLcom/reown/android/relay/ConnectionType;)V", "", "shouldBackoff", "", "(Z)V", "", "retryCount", "backoffDurationMillisAt", "(I)J", "J", "Lcom/reown/android/relay/ConnectionType;", "Z", "getShouldBackoff", "()Z", "setShouldBackoff", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConditionalExponentialBackoffStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConditionalExponentialBackoffStrategy.kt\ncom/reown/android/internal/common/ConditionalExponentialBackoffStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
public final class ConditionalExponentialBackoffStrategy implements a {

    @NotNull
    private final ConnectionType connectionType;
    private final long initialDurationMillis;
    private final long maxDurationMillis;
    private boolean shouldBackoff;

    public ConditionalExponentialBackoffStrategy(long j10, long j11, @NotNull ConnectionType connectionType) {
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        this.initialDurationMillis = j10;
        this.maxDurationMillis = j11;
        this.connectionType = connectionType;
        if (j10 <= 0) {
            throw new IllegalArgumentException(("initialDurationMillis, " + j10 + ", must be positive").toString());
        }
        if (j11 > 0) {
            return;
        }
        throw new IllegalArgumentException(("maxDurationMillis, " + j11 + ", must be positive").toString());
    }

    @Override // la.a
    public long backoffDurationMillisAt(int retryCount) {
        return (long) f.coerceAtMost(this.maxDurationMillis, this.initialDurationMillis * Math.pow(2.0d, retryCount));
    }

    @Override // la.a
    public boolean getShouldBackoff() {
        return this.shouldBackoff;
    }

    @Override // la.a
    public void setShouldBackoff(boolean z10) {
        this.shouldBackoff = z10;
    }

    public final void shouldBackoff(boolean shouldBackoff) {
        if (this.connectionType != ConnectionType.MANUAL) {
            setShouldBackoff(shouldBackoff);
        }
    }
}
