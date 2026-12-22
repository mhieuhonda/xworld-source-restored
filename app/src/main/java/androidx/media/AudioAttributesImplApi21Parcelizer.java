package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f14289a = (AudioAttributes) versionedParcel.readParcelable(audioAttributesImplApi21.f14289a, 1);
        audioAttributesImplApi21.f14290b = versionedParcel.readInt(audioAttributesImplApi21.f14290b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, VersionedParcel versionedParcel) {
        versionedParcel.setSerializationFlags(false, false);
        versionedParcel.writeParcelable(audioAttributesImplApi21.f14289a, 1);
        versionedParcel.writeInt(audioAttributesImplApi21.f14290b, 2);
    }
}
