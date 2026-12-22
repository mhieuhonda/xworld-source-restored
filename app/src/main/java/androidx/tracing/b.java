package androidx.tracing;

import android.os.Trace;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static void beginSection(@NonNull String str) {
        Trace.beginSection(str);
    }

    public static void endSection() {
        Trace.endSection();
    }
}
