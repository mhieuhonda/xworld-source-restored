package androidx.compose.foundation;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.e2;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class OverscrollConfiguration_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e2 f4756a = CompositionLocalKt.compositionLocalOf$default(null, new Function0<k0>() { // from class: androidx.compose.foundation.OverscrollConfiguration_androidKt$LocalOverscrollConfiguration$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final k0 invoke() {
            return new k0(0L, null, 3, null);
        }
    }, 1, null);

    @NotNull
    public static final e2 getLocalOverscrollConfiguration() {
        return f4756a;
    }

    public static /* synthetic */ void getLocalOverscrollConfiguration$annotations() {
    }
}
