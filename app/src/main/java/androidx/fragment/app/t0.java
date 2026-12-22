package androidx.fragment.app;

import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public StringBuilder f14099b = new StringBuilder(128);

    public t0(String str) {
        this.f14098a = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        d();
    }

    public final void d() {
        if (this.f14099b.length() > 0) {
            this.f14099b.toString();
            StringBuilder sb2 = this.f14099b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        d();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                d();
            } else {
                this.f14099b.append(c10);
            }
        }
    }
}
