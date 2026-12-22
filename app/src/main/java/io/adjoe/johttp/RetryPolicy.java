package io.adjoe.johttp;

import io.adjoe.utils.Time;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JL\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR)\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\u0012¨\u0006#"}, d2 = {"Lio/adjoe/johttp/RetryPolicy;", "", "", "maxAttempts", "Lkotlin/Function2;", "Lio/adjoe/johttp/HttpError;", "", "shouldRetry", "Lkotlin/Function1;", "Lio/adjoe/utils/Time;", "backoff", "<init>", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "component1", "()I", "component2", "()Lkotlin/jvm/functions/Function2;", "component3", "()Lkotlin/jvm/functions/Function1;", "copy", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/RetryPolicy;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getMaxAttempts", "Lkotlin/jvm/functions/Function2;", "getShouldRetry", "Lkotlin/jvm/functions/Function1;", "getBackoff", "Companion", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RetryPolicy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RetryPolicy None = new RetryPolicy(1, null, null, 6, null);
    private final Function1<Integer, Time> backoff;
    private final int maxAttempts;
    private final Function2<Integer, HttpError, Boolean> shouldRetry;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lio/adjoe/johttp/RetryPolicy$Companion;", "", "()V", "None", "Lio/adjoe/johttp/RetryPolicy;", "getNone", "()Lio/adjoe/johttp/RetryPolicy;", "exponential", "maxAttempts", "", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RetryPolicy exponential(int maxAttempts) {
            return new RetryPolicy(maxAttempts, null, null, 6, null);
        }

        public final RetryPolicy getNone() {
            return RetryPolicy.None;
        }

        private Companion() {
        }
    }

    public RetryPolicy() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RetryPolicy copy$default(RetryPolicy retryPolicy, int i10, Function2 function2, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = retryPolicy.maxAttempts;
        }
        if ((i11 & 2) != 0) {
            function2 = retryPolicy.shouldRetry;
        }
        if ((i11 & 4) != 0) {
            function1 = retryPolicy.backoff;
        }
        return retryPolicy.copy(i10, function2, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final Function2<Integer, HttpError, Boolean> component2() {
        return this.shouldRetry;
    }

    public final Function1<Integer, Time> component3() {
        return this.backoff;
    }

    public final RetryPolicy copy(int maxAttempts, Function2<? super Integer, ? super HttpError, Boolean> shouldRetry, Function1<? super Integer, Time> backoff) {
        Intrinsics.checkNotNullParameter(shouldRetry, "shouldRetry");
        Intrinsics.checkNotNullParameter(backoff, "backoff");
        return new RetryPolicy(maxAttempts, shouldRetry, backoff);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetryPolicy)) {
            return false;
        }
        RetryPolicy retryPolicy = (RetryPolicy) other;
        return this.maxAttempts == retryPolicy.maxAttempts && Intrinsics.areEqual(this.shouldRetry, retryPolicy.shouldRetry) && Intrinsics.areEqual(this.backoff, retryPolicy.backoff);
    }

    public final Function1<Integer, Time> getBackoff() {
        return this.backoff;
    }

    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final Function2<Integer, HttpError, Boolean> getShouldRetry() {
        return this.shouldRetry;
    }

    public int hashCode() {
        return this.backoff.hashCode() + ((this.shouldRetry.hashCode() + (this.maxAttempts * 31)) * 31);
    }

    public String toString() {
        return "RetryPolicy(maxAttempts=" + this.maxAttempts + ", shouldRetry=" + this.shouldRetry + ", backoff=" + this.backoff + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RetryPolicy(int i10, Function2<? super Integer, ? super HttpError, Boolean> shouldRetry, Function1<? super Integer, Time> backoff) {
        Intrinsics.checkNotNullParameter(shouldRetry, "shouldRetry");
        Intrinsics.checkNotNullParameter(backoff, "backoff");
        this.maxAttempts = i10;
        this.shouldRetry = shouldRetry;
        this.backoff = backoff;
    }

    public /* synthetic */ RetryPolicy(int i10, Function2 function2, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 1 : i10, (i11 & 2) != 0 ? v.f27217a : function2, (i11 & 4) != 0 ? w.f27218a : function1);
    }
}
