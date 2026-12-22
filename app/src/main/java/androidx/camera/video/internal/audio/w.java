package androidx.camera.video.internal.audio;

import androidx.camera.video.internal.audio.AudioStream;

/* JADX INFO: loaded from: classes.dex */
public final class w extends AudioStream.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3715b;

    public w(int i10, long j10) {
        this.f3714a = i10;
        this.f3715b = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AudioStream.b) {
            AudioStream.b bVar = (AudioStream.b) obj;
            if (this.f3714a == bVar.getSizeInBytes() && this.f3715b == bVar.getTimestampNs()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.internal.audio.AudioStream.b
    public int getSizeInBytes() {
        return this.f3714a;
    }

    @Override // androidx.camera.video.internal.audio.AudioStream.b
    public long getTimestampNs() {
        return this.f3715b;
    }

    public int hashCode() {
        int i10 = (this.f3714a ^ 1000003) * 1000003;
        long j10 = this.f3715b;
        return i10 ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "PacketInfo{sizeInBytes=" + this.f3714a + ", timestampNs=" + this.f3715b + "}";
    }
}
