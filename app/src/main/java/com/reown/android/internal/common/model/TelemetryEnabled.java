package com.reown.android.internal.common.model;

import androidx.compose.animation.f;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/reown/android/internal/common/model/TelemetryEnabled;", "", "value", "", "constructor-impl", "(Z)Z", "getValue", "()Z", "equals", "other", "equals-impl", "(ZLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Z)I", "toString", "", "toString-impl", "(Z)Ljava/lang/String;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TelemetryEnabled {
    private final boolean value;

    private /* synthetic */ TelemetryEnabled(boolean z10) {
        this.value = z10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TelemetryEnabled m4288boximpl(boolean z10) {
        return new TelemetryEnabled(z10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static boolean m4289constructorimpl(boolean z10) {
        return z10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4290equalsimpl(boolean z10, Object obj) {
        return (obj instanceof TelemetryEnabled) && z10 == ((TelemetryEnabled) obj).m4294unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4291equalsimpl0(boolean z10, boolean z11) {
        return z10 == z11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4292hashCodeimpl(boolean z10) {
        return f.a(z10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4293toStringimpl(boolean z10) {
        return "TelemetryEnabled(value=" + z10 + ")";
    }

    public boolean equals(Object obj) {
        return m4290equalsimpl(this.value, obj);
    }

    public final boolean getValue() {
        return this.value;
    }

    public int hashCode() {
        return m4292hashCodeimpl(this.value);
    }

    public String toString() {
        return m4293toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ boolean m4294unboximpl() {
        return this.value;
    }
}
