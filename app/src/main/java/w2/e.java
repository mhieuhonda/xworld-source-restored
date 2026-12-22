package w2;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: loaded from: classes.dex */
public interface e {

    public static final class a {
        public static final int RESULT_SUPPORTED = 1;
        public static final int RESULT_UNDEFINED = 0;
        public static final int RESULT_UNSUPPORTED = 2;
        public static final int SOURCE_ANDROID_FRAMEWORK = 2;
        public static final int SOURCE_PLAY_SERVICES = 1;
        public static final int SOURCE_UNDEFINED = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f47320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f47321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f47322c;

        public a(int i10, int i11, long j10) {
            this.f47320a = i10;
            this.f47321b = i11;
            this.f47322c = j10;
        }

        public int getSource() {
            return this.f47321b;
        }

        public int getSupported() {
            return this.f47320a;
        }

        public long getTimestampMillis() {
            return this.f47322c;
        }
    }

    a isSessionConfigurationSupported(SessionConfiguration sessionConfiguration) throws CameraAccessException;

    a isSessionConfigurationSupportedLegacy(h hVar);
}
