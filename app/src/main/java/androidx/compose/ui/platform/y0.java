package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.ui.text.font.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 implements l.b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10097a;

    public y0(@NotNull Context context) {
        this.f10097a = context;
    }

    @Override // androidx.compose.ui.text.font.l.b
    @NotNull
    public Typeface load(@NotNull androidx.compose.ui.text.font.l lVar) {
        if (!(lVar instanceof androidx.compose.ui.text.font.o0)) {
            throw new IllegalArgumentException("Unknown font type: " + lVar);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return a1.INSTANCE.create(this.f10097a, ((androidx.compose.ui.text.font.o0) lVar).getResId());
        }
        Typeface font = v4.h.getFont(this.f10097a, ((androidx.compose.ui.text.font.o0) lVar).getResId());
        Intrinsics.checkNotNull(font);
        return font;
    }
}
