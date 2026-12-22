package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final int a(int i10, int i11, int i12) {
        return i10 | (i11 << 8) | (i12 << 16);
    }

    public static final int b(int i10) {
        return i10 & 255;
    }

    public static final int c(int i10) {
        return (i10 >> 8) & 255;
    }

    public static final int d(int i10) {
        return (i10 >> 16) & 255;
    }
}
