package androidx.camera.video;

/* JADX INFO: loaded from: classes.dex */
public abstract class f1 {
    public static f1 a(long j10, long j11, b bVar) {
        androidx.core.util.i.checkArgument(j10 >= 0, "duration must be positive value.");
        androidx.core.util.i.checkArgument(j11 >= 0, "bytes must be positive value.");
        return new k(j10, j11, bVar);
    }

    public abstract b getAudioStats();

    public abstract long getNumBytesRecorded();

    public abstract long getRecordedDurationNanos();
}
