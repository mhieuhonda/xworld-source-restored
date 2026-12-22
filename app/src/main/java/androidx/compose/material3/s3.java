package androidx.compose.material3;

import androidx.compose.foundation.layout.d1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class s3 {
    @NotNull
    public static final androidx.compose.foundation.layout.d1 getSystemBarsForVisualComponents(@NotNull d1.a aVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(1816710665);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(1816710665, i10, -1, "androidx.compose.material3.<get-systemBarsForVisualComponents> (SystemBarsDefaultInsets.android.kt:24)");
        }
        androidx.compose.foundation.layout.d1 systemBars = androidx.compose.foundation.layout.q1.getSystemBars(aVar, kVar, i10 & 14);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return systemBars;
    }
}
