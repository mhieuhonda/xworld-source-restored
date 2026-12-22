package androidx.compose.ui.input.pointer;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9187c;

    public /* synthetic */ g(long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12);
    }

    /* JADX INFO: renamed from: getOriginalEventPosition-F1C5BW0$ui_release, reason: not valid java name */
    public final long m2854getOriginalEventPositionF1C5BW0$ui_release() {
        return this.f9187c;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m2855getPositionF1C5BW0() {
        return this.f9186b;
    }

    public final long getUptimeMillis() {
        return this.f9185a;
    }

    @NotNull
    public String toString() {
        return "HistoricalChange(uptimeMillis=" + this.f9185a + ", position=" + ((Object) z3.f.m6855toStringimpl(this.f9186b)) + ')';
    }

    public /* synthetic */ g(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public g(long j10, long j11) {
        this.f9185a = j10;
        this.f9186b = j11;
        this.f9187c = z3.f.Companion.m6863getZeroF1C5BW0();
    }

    public g(long j10, long j11, long j12) {
        this(j10, j11, (DefaultConstructorMarker) null);
        this.f9187c = j12;
    }
}
