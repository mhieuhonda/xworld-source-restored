package androidx.compose.material3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u2 {
    public static final int $stable = 0;

    @NotNull
    public static final u2 INSTANCE = new u2();

    @NotNull
    public final androidx.compose.foundation.layout.d1 getContentWindowInsets(androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(757124140);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(757124140, i10, -1, "androidx.compose.material3.ScaffoldDefaults.<get-contentWindowInsets> (Scaffold.kt:513)");
        }
        androidx.compose.foundation.layout.d1 systemBarsForVisualComponents = s3.getSystemBarsForVisualComponents(androidx.compose.foundation.layout.d1.Companion, kVar, 6);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return systemBarsForVisualComponents;
    }
}
