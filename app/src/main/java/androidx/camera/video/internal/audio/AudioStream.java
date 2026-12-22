package androidx.camera.video.internal.audio;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface AudioStream {

    public static class AudioStreamException extends Exception {
        public AudioStreamException() {
        }

        public AudioStreamException(String str) {
            super(str);
        }

        public AudioStreamException(String str, Throwable th2) {
            super(str, th2);
        }

        public AudioStreamException(Throwable th2) {
            super(th2);
        }
    }

    public interface a {
        void onSilenceStateChanged(boolean z10);
    }

    public static abstract class b {
        public static b of(int i10, long j10) {
            return new w(i10, j10);
        }

        public abstract int getSizeInBytes();

        public abstract long getTimestampNs();
    }

    b read(ByteBuffer byteBuffer);

    void release();

    void setCallback(a aVar, Executor executor);

    void start() throws IllegalStateException, AudioStreamException;

    void stop() throws IllegalStateException;
}
