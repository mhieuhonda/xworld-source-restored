package b3;

import android.media.AudioFormat;
import android.media.AudioRecord;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static AudioRecord build(AudioRecord.Builder builder) throws UnsupportedOperationException {
        return builder.build();
    }

    public static AudioRecord.Builder createAudioRecordBuilder() {
        return new AudioRecord.Builder();
    }

    public static void setAudioFormat(AudioRecord.Builder builder, AudioFormat audioFormat) {
        builder.setAudioFormat(audioFormat);
    }

    public static void setAudioSource(AudioRecord.Builder builder, int i10) {
        builder.setAudioSource(i10);
    }

    public static void setBufferSizeInBytes(AudioRecord.Builder builder, int i10) {
        builder.setBufferSizeInBytes(i10);
    }
}
