package androidx.tracing;

import android.os.Trace;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static void beginAsyncSection(@NonNull String str, int i10) {
        Trace.beginAsyncSection(str, i10);
    }

    public static void endAsyncSection(@NonNull String str, int i10) {
        Trace.endAsyncSection(str, i10);
    }

    public static boolean isEnabled() {
        return Trace.isEnabled();
    }

    public static void setCounter(@NonNull String str, int i10) {
        Trace.setCounter(str, i10);
    }
}
