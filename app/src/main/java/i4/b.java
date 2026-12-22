package i4;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.k;
import androidx.compose.runtime.m;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    @NotNull
    public static final Resources resources(k kVar, int i10) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(1554054999, i10, -1, "androidx.compose.ui.res.resources (Resources.android.kt:30)");
        }
        kVar.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
        Resources resources = ((Context) kVar.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources();
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        return resources;
    }
}
