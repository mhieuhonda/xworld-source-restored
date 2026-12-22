package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.e2;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class SelectionRegistrarKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e2 f6303a = CompositionLocalKt.compositionLocalOf$default(null, new Function0<x>() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarKt$LocalSelectionRegistrar$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            return null;
        }
    }, 1, null);

    @NotNull
    public static final e2 getLocalSelectionRegistrar() {
        return f6303a;
    }

    public static final boolean hasSelection(x xVar, long j10) {
        Map<Long, l> subselections;
        if (xVar == null || (subselections = xVar.getSubselections()) == null) {
            return false;
        }
        return subselections.containsKey(Long.valueOf(j10));
    }
}
