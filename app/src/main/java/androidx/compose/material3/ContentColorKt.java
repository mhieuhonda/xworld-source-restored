package androidx.compose.material3;

import androidx.compose.runtime.CompositionLocalKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class ContentColorKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.e2 f6836a = CompositionLocalKt.compositionLocalOf$default(null, new Function0<androidx.compose.ui.graphics.b2>() { // from class: androidx.compose.material3.ContentColorKt$LocalContentColor$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.b2 invoke() {
            return androidx.compose.ui.graphics.b2.m2303boximpl(m1226invoke0d7_KjU());
        }

        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long m1226invoke0d7_KjU() {
            return androidx.compose.ui.graphics.b2.Companion.m2339getBlack0d7_KjU();
        }
    }, 1, null);

    @NotNull
    public static final androidx.compose.runtime.e2 getLocalContentColor() {
        return f6836a;
    }
}
