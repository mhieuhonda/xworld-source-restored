package dn;

import com.google.mlkit.vision.face.Face;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b {

    @NotNull
    public static final a Companion = a.f24265a;
    public static final int DETECTION_TASK_COMPLETED = 0;
    public static final int DETECTION_TASK_FAILED = -1;
    public static final int DETECTION_TASK_TIMEOUT = -2;
    public static final long FACING_DETECTION_KEEP_TIME = 30000;

    public static final class a {
        public static final int DETECTION_TASK_COMPLETED = 0;
        public static final int DETECTION_TASK_FAILED = -1;
        public static final int DETECTION_TASK_TIMEOUT = -2;
        public static final long FACING_DETECTION_KEEP_TIME = 30000;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f24265a = new a();
    }

    @NotNull
    String getTaskName();

    int process(@NotNull Face face);

    void start();
}
