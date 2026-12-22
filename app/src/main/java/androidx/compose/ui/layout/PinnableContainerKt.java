package androidx.compose.ui.layout;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.e2;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class PinnableContainerKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e2 f9353a = CompositionLocalKt.compositionLocalOf$default(null, new Function0<g1>() { // from class: androidx.compose.ui.layout.PinnableContainerKt$LocalPinnableContainer$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final g1 invoke() {
            return null;
        }
    }, 1, null);

    @NotNull
    public static final e2 getLocalPinnableContainer() {
        return f9353a;
    }
}
