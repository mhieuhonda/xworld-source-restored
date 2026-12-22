package androidx.camera.video;

/* JADX INFO: loaded from: classes.dex */
public abstract class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f3543a;

    public static final class a extends a2 {
        public static final int ERROR_DURATION_LIMIT_REACHED = 9;
        public static final int ERROR_ENCODING_FAILED = 6;
        public static final int ERROR_FILE_SIZE_LIMIT_REACHED = 2;
        public static final int ERROR_INSUFFICIENT_STORAGE = 3;
        public static final int ERROR_INVALID_OUTPUT_OPTIONS = 5;
        public static final int ERROR_NONE = 0;
        public static final int ERROR_NO_VALID_DATA = 8;
        public static final int ERROR_RECORDER_ERROR = 7;
        public static final int ERROR_RECORDING_GARBAGE_COLLECTED = 10;
        public static final int ERROR_SOURCE_INACTIVE = 4;
        public static final int ERROR_UNKNOWN = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u f3544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Throwable f3546d;

        public a(t tVar, f1 f1Var, u uVar, int i10, Throwable th2) {
            super(tVar, f1Var);
            this.f3544b = uVar;
            this.f3545c = i10;
            this.f3546d = th2;
        }

        public static String f(int i10) {
            switch (i10) {
                case 0:
                    return "ERROR_NONE";
                case 1:
                    return "ERROR_UNKNOWN";
                case 2:
                    return "ERROR_FILE_SIZE_LIMIT_REACHED";
                case 3:
                    return "ERROR_INSUFFICIENT_STORAGE";
                case 4:
                    return "ERROR_SOURCE_INACTIVE";
                case 5:
                    return "ERROR_INVALID_OUTPUT_OPTIONS";
                case 6:
                    return "ERROR_ENCODING_FAILED";
                case 7:
                    return "ERROR_RECORDER_ERROR";
                case 8:
                    return "ERROR_NO_VALID_DATA";
                case 9:
                    return "ERROR_DURATION_LIMIT_REACHED";
                case 10:
                    return "ERROR_RECORDING_GARBAGE_COLLECTED";
                default:
                    return "Unknown(" + i10 + ")";
            }
        }

        public Throwable getCause() {
            return this.f3546d;
        }

        public int getError() {
            return this.f3545c;
        }

        public u getOutputResults() {
            return this.f3544b;
        }

        public boolean hasError() {
            return this.f3545c != 0;
        }
    }

    public static final class b extends a2 {
        public b(t tVar, f1 f1Var) {
            super(tVar, f1Var);
        }
    }

    public static final class c extends a2 {
        public c(t tVar, f1 f1Var) {
            super(tVar, f1Var);
        }
    }

    public static final class d extends a2 {
    }

    public static final class e extends a2 {
        public e(t tVar, f1 f1Var) {
            super(tVar, f1Var);
        }
    }

    public a2(t tVar, f1 f1Var) {
        androidx.appcompat.app.d0.a(androidx.core.util.i.checkNotNull(tVar));
        this.f3543a = (f1) androidx.core.util.i.checkNotNull(f1Var);
    }

    public static a a(t tVar, f1 f1Var, u uVar) {
        return new a(tVar, f1Var, uVar, 0, null);
    }

    public static a b(t tVar, f1 f1Var, u uVar, int i10, Throwable th2) {
        androidx.core.util.i.checkArgument(i10 != 0, "An error type is required.");
        return new a(tVar, f1Var, uVar, i10, th2);
    }

    public static b c(t tVar, f1 f1Var) {
        return new b(tVar, f1Var);
    }

    public static c d(t tVar, f1 f1Var) {
        return new c(tVar, f1Var);
    }

    public static e e(t tVar, f1 f1Var) {
        return new e(tVar, f1Var);
    }

    public t getOutputOptions() {
        return null;
    }

    public f1 getRecordingStats() {
        return this.f3543a;
    }
}
