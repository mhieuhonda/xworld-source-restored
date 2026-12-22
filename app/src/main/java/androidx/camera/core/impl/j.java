package androidx.camera.core.impl;

import androidx.camera.core.impl.w1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends w1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2752f;

    public j(int i10, String str, int i11, int i12, int i13, int i14) {
        this.f2747a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f2748b = str;
        this.f2749c = i11;
        this.f2750d = i12;
        this.f2751e = i13;
        this.f2752f = i14;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w1.a) {
            w1.a aVar = (w1.a) obj;
            if (this.f2747a == aVar.getCodec() && this.f2748b.equals(aVar.getMediaType()) && this.f2749c == aVar.getBitrate() && this.f2750d == aVar.getSampleRate() && this.f2751e == aVar.getChannels() && this.f2752f == aVar.getProfile()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.w1.a
    public int getBitrate() {
        return this.f2749c;
    }

    @Override // androidx.camera.core.impl.w1.a
    public int getChannels() {
        return this.f2751e;
    }

    @Override // androidx.camera.core.impl.w1.a
    public int getCodec() {
        return this.f2747a;
    }

    @Override // androidx.camera.core.impl.w1.a
    public String getMediaType() {
        return this.f2748b;
    }

    @Override // androidx.camera.core.impl.w1.a
    public int getProfile() {
        return this.f2752f;
    }

    @Override // androidx.camera.core.impl.w1.a
    public int getSampleRate() {
        return this.f2750d;
    }

    public int hashCode() {
        return ((((((((((this.f2747a ^ 1000003) * 1000003) ^ this.f2748b.hashCode()) * 1000003) ^ this.f2749c) * 1000003) ^ this.f2750d) * 1000003) ^ this.f2751e) * 1000003) ^ this.f2752f;
    }

    public String toString() {
        return "AudioProfileProxy{codec=" + this.f2747a + ", mediaType=" + this.f2748b + ", bitrate=" + this.f2749c + ", sampleRate=" + this.f2750d + ", channels=" + this.f2751e + ", profile=" + this.f2752f + "}";
    }
}
