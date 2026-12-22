package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13762b;

    /* JADX INFO: renamed from: bb, reason: collision with root package name */
    protected ByteBuffer f13763bb;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13764c;

    public int __element(int i10) {
        return this.f13761a + (i10 * this.f13764c);
    }

    public void __reset(int i10, int i11, ByteBuffer byteBuffer) {
        this.f13763bb = byteBuffer;
        if (byteBuffer != null) {
            this.f13761a = i10;
            this.f13762b = byteBuffer.getInt(i10 - 4);
            this.f13764c = i11;
        } else {
            this.f13761a = 0;
            this.f13762b = 0;
            this.f13764c = 0;
        }
    }

    public int __vector() {
        return this.f13761a;
    }

    public int length() {
        return this.f13762b;
    }

    public void reset() {
        __reset(0, 0, null);
    }
}
