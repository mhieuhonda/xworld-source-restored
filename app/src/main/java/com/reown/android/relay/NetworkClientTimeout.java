package com.reown.android.relay;

import a2.k;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001b\u0010\u001f\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\t¨\u0006!"}, d2 = {"Lcom/reown/android/relay/NetworkClientTimeout;", "", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "<init>", "(JLjava/util/concurrent/TimeUnit;)V", "component1", "()J", "component2", "()Ljava/util/concurrent/TimeUnit;", "copy", "(JLjava/util/concurrent/TimeUnit;)Lcom/reown/android/relay/NetworkClientTimeout;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTimeout", "Ljava/util/concurrent/TimeUnit;", "getTimeUnit", "timeoutInMillis$delegate", "Lkotlin/i;", "getTimeoutInMillis", "timeoutInMillis", "Companion", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NetworkClientTimeout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long MAX_TIMEOUT_LIMIT = 60000;
    private static final long MIN_TIMEOUT_LIMIT = 15000;

    @NotNull
    private final TimeUnit timeUnit;
    private final long timeout;

    /* JADX INFO: renamed from: timeoutInMillis$delegate, reason: from kotlin metadata */
    @NotNull
    private final kotlin.i timeoutInMillis;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/reown/android/relay/NetworkClientTimeout$Companion;", "", "<init>", "()V", "MIN_TIMEOUT_LIMIT", "", "MAX_TIMEOUT_LIMIT", "getDefaultNetworkTimeout", "Lcom/reown/android/relay/NetworkClientTimeout;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NetworkClientTimeout getDefaultNetworkTimeout() {
            return new NetworkClientTimeout(15000L, TimeUnit.MILLISECONDS);
        }

        private Companion() {
        }
    }

    public NetworkClientTimeout(long j10, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.timeout = j10;
        this.timeUnit = timeUnit;
        this.timeoutInMillis = j.lazy(new Function0() { // from class: com.reown.android.relay.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(NetworkClientTimeout.timeoutInMillis_delegate$lambda$0(this.f19879a));
            }
        });
        long timeoutInMillis = getTimeoutInMillis();
        if (15000 > timeoutInMillis || timeoutInMillis >= 60001) {
            throw new IllegalArgumentException("Timeout must be in range of 15000..60000 milliseconds");
        }
    }

    public static /* synthetic */ NetworkClientTimeout copy$default(NetworkClientTimeout networkClientTimeout, long j10, TimeUnit timeUnit, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = networkClientTimeout.timeout;
        }
        if ((i10 & 2) != 0) {
            timeUnit = networkClientTimeout.timeUnit;
        }
        return networkClientTimeout.copy(j10, timeUnit);
    }

    private final long getTimeoutInMillis() {
        return ((Number) this.timeoutInMillis.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long timeoutInMillis_delegate$lambda$0(NetworkClientTimeout networkClientTimeout) {
        return TimeUnit.MILLISECONDS.convert(networkClientTimeout.timeout, networkClientTimeout.timeUnit);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimeout() {
        return this.timeout;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TimeUnit getTimeUnit() {
        return this.timeUnit;
    }

    @NotNull
    public final NetworkClientTimeout copy(long timeout, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        return new NetworkClientTimeout(timeout, timeUnit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkClientTimeout)) {
            return false;
        }
        NetworkClientTimeout networkClientTimeout = (NetworkClientTimeout) other;
        return this.timeout == networkClientTimeout.timeout && this.timeUnit == networkClientTimeout.timeUnit;
    }

    @NotNull
    public final TimeUnit getTimeUnit() {
        return this.timeUnit;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        return (k.a(this.timeout) * 31) + this.timeUnit.hashCode();
    }

    @NotNull
    public String toString() {
        return "NetworkClientTimeout(timeout=" + this.timeout + ", timeUnit=" + this.timeUnit + ")";
    }
}
