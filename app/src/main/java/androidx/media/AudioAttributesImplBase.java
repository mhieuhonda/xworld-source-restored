package androidx.media;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14294d;

    public AudioAttributesImplBase() {
        this.f14291a = 0;
        this.f14292b = 0;
        this.f14293c = 0;
        this.f14294d = -1;
    }

    public static AudioAttributesImpl fromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return new AudioAttributesImplBase(bundle.getInt("androidx.media.audio_attrs.CONTENT_TYPE", 0), bundle.getInt("androidx.media.audio_attrs.FLAGS", 0), bundle.getInt("androidx.media.audio_attrs.USAGE", 0), bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f14292b == audioAttributesImplBase.getContentType() && this.f14293c == audioAttributesImplBase.getFlags() && this.f14291a == audioAttributesImplBase.getUsage() && this.f14294d == audioAttributesImplBase.f14294d;
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object getAudioAttributes() {
        return null;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getContentType() {
        return this.f14292b;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getFlags() {
        int i10 = this.f14293c;
        int legacyStreamType = getLegacyStreamType();
        if (legacyStreamType == 6) {
            i10 |= 4;
        } else if (legacyStreamType == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getLegacyStreamType() {
        int i10 = this.f14294d;
        return i10 != -1 ? i10 : AudioAttributesCompat.a(false, this.f14293c, this.f14291a);
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getRawLegacyStreamType() {
        return this.f14294d;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getUsage() {
        return this.f14291a;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getVolumeControlStream() {
        return AudioAttributesCompat.a(true, this.f14293c, this.f14291a);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f14292b), Integer.valueOf(this.f14293c), Integer.valueOf(this.f14291a), Integer.valueOf(this.f14294d)});
    }

    @Override // androidx.media.AudioAttributesImpl
    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.media.audio_attrs.USAGE", this.f14291a);
        bundle.putInt("androidx.media.audio_attrs.CONTENT_TYPE", this.f14292b);
        bundle.putInt("androidx.media.audio_attrs.FLAGS", this.f14293c);
        int i10 = this.f14294d;
        if (i10 != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i10);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f14294d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f14294d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.b(this.f14291a));
        sb2.append(" content=");
        sb2.append(this.f14292b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f14293c).toUpperCase());
        return sb2.toString();
    }

    public AudioAttributesImplBase(int i10, int i11, int i12, int i13) {
        this.f14292b = i10;
        this.f14293c = i11;
        this.f14291a = i12;
        this.f14294d = i13;
    }
}
