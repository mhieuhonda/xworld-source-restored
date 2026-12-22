package androidx.camera.core.impl;

import androidx.camera.core.impl.w1;

/* JADX INFO: loaded from: classes.dex */
public final class l extends w1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2769j;

    public l(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f2760a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f2761b = str;
        this.f2762c = i11;
        this.f2763d = i12;
        this.f2764e = i13;
        this.f2765f = i14;
        this.f2766g = i15;
        this.f2767h = i16;
        this.f2768i = i17;
        this.f2769j = i18;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w1.c) {
            w1.c cVar = (w1.c) obj;
            if (this.f2760a == cVar.getCodec() && this.f2761b.equals(cVar.getMediaType()) && this.f2762c == cVar.getBitrate() && this.f2763d == cVar.getFrameRate() && this.f2764e == cVar.getWidth() && this.f2765f == cVar.getHeight() && this.f2766g == cVar.getProfile() && this.f2767h == cVar.getBitDepth() && this.f2768i == cVar.getChromaSubsampling() && this.f2769j == cVar.getHdrFormat()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.w1.c
    public int getBitDepth() {
        return this.f2767h;
    }

    @Override // androidx.camera.core.impl.w1.c
    public int getBitrate() {
        return this.f2762c;
    }

    @Override // androidx.camera.core.impl.w1.c
    public int getChromaSubsampling() {
        return this.f2768i;
    }

    @Override // androidx.camera.core.impl.w1.c
    public int getCodec() {
        return this.f2760a;
    }

    @Override // androidx.camera.core.impl.w1.c
    public int getFrameRate() {
        return this.f2763d;
    }

    @Override // androidx.camera.core.impl.w1.c
    public int getHdrFormat() {
        return this.f2769j;
    }

    @Override // androidx.camera.core.impl.w1.c
    public int getHeight() {
        return this.f2765f;
    }

    @Override // androidx.camera.core.impl.w1.c
    public String getMediaType() {
        return this.f2761b;
    }

    @Override // androidx.camera.core.impl.w1.c
    public int getProfile() {
        return this.f2766g;
    }

    @Override // androidx.camera.core.impl.w1.c
    public int getWidth() {
        return this.f2764e;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f2760a ^ 1000003) * 1000003) ^ this.f2761b.hashCode()) * 1000003) ^ this.f2762c) * 1000003) ^ this.f2763d) * 1000003) ^ this.f2764e) * 1000003) ^ this.f2765f) * 1000003) ^ this.f2766g) * 1000003) ^ this.f2767h) * 1000003) ^ this.f2768i) * 1000003) ^ this.f2769j;
    }

    public String toString() {
        return "VideoProfileProxy{codec=" + this.f2760a + ", mediaType=" + this.f2761b + ", bitrate=" + this.f2762c + ", frameRate=" + this.f2763d + ", width=" + this.f2764e + ", height=" + this.f2765f + ", profile=" + this.f2766g + ", bitDepth=" + this.f2767h + ", chromaSubsampling=" + this.f2768i + ", hdrFormat=" + this.f2769j + "}";
    }
}
