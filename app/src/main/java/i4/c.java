package i4;

import androidx.compose.runtime.k;
import androidx.compose.runtime.m;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    @NotNull
    public static final String pluralStringResource(int i10, int i11, k kVar, int i12) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(1784741530, i12, -1, "androidx.compose.ui.res.pluralStringResource (StringResources.android.kt:73)");
        }
        String quantityString = b.resources(kVar, 0).getQuantityString(i10, i11);
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        return quantityString;
    }

    @NotNull
    public static final String[] stringArrayResource(int i10, k kVar, int i11) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(1562162650, i11, -1, "androidx.compose.ui.res.stringArrayResource (StringResources.android.kt:59)");
        }
        String[] stringArray = b.resources(kVar, 0).getStringArray(i10);
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        return stringArray;
    }

    @NotNull
    public static final String stringResource(int i10, k kVar, int i11) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(1223887937, i11, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:32)");
        }
        String string = b.resources(kVar, 0).getString(i10);
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        return string;
    }

    @NotNull
    public static final String pluralStringResource(int i10, int i11, @NotNull Object[] objArr, k kVar, int i12) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(523207213, i12, -1, "androidx.compose.ui.res.pluralStringResource (StringResources.android.kt:88)");
        }
        String quantityString = b.resources(kVar, 0).getQuantityString(i10, i11, Arrays.copyOf(objArr, objArr.length));
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        return quantityString;
    }

    @NotNull
    public static final String stringResource(int i10, @NotNull Object[] objArr, k kVar, int i11) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(2071230100, i11, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:46)");
        }
        String string = b.resources(kVar, 0).getString(i10, Arrays.copyOf(objArr, objArr.length));
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        return string;
    }
}
