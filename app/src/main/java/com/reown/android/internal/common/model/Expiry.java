package com.reown.android.internal.common.model;

import a2.k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/reown/android/internal/common/model/Expiry;", "", "seconds", "", "<init>", "(J)V", "getSeconds", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Expiry {
    private final long seconds;

    public Expiry(long j10) {
        this.seconds = j10;
    }

    public static /* synthetic */ Expiry copy$default(Expiry expiry, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = expiry.seconds;
        }
        return expiry.copy(j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSeconds() {
        return this.seconds;
    }

    @NotNull
    public final Expiry copy(long seconds) {
        return new Expiry(seconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Expiry) && this.seconds == ((Expiry) other).seconds;
    }

    public final long getSeconds() {
        return this.seconds;
    }

    public int hashCode() {
        return k.a(this.seconds);
    }

    @NotNull
    public String toString() {
        return "Expiry(seconds=" + this.seconds + ")";
    }
}
