package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f14291a = versionedParcel.readInt(audioAttributesImplBase.f14291a, 1);
        audioAttributesImplBase.f14292b = versionedParcel.readInt(audioAttributesImplBase.f14292b, 2);
        audioAttributesImplBase.f14293c = versionedParcel.readInt(audioAttributesImplBase.f14293c, 3);
        audioAttributesImplBase.f14294d = versionedParcel.readInt(audioAttributesImplBase.f14294d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.setSerializationFlags(false, false);
        versionedParcel.writeInt(audioAttributesImplBase.f14291a, 1);
        versionedParcel.writeInt(audioAttributesImplBase.f14292b, 2);
        versionedParcel.writeInt(audioAttributesImplBase.f14293c, 3);
        versionedParcel.writeInt(audioAttributesImplBase.f14294d, 4);
    }
}
