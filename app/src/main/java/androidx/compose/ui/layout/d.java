package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final float a(long j10, long j11) {
        return z3.l.m6913getHeightimpl(j11) / z3.l.m6913getHeightimpl(j10);
    }

    public static final float b(long j10, long j11) {
        return Math.max(d(j10, j11), a(j10, j11));
    }

    public static final float c(long j10, long j11) {
        return Math.min(d(j10, j11), a(j10, j11));
    }

    public static final float d(long j10, long j11) {
        return z3.l.m6916getWidthimpl(j11) / z3.l.m6916getWidthimpl(j10);
    }
}
