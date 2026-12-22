package androidx.compose.ui.text.platform;

import android.text.style.URLSpan;
import androidx.compose.ui.text.i0;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap f10653a = new WeakHashMap();

    @NotNull
    public final URLSpan toURLSpan(@NotNull i0 i0Var) {
        WeakHashMap weakHashMap = this.f10653a;
        Object uRLSpan = weakHashMap.get(i0Var);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(i0Var.getUrl());
            weakHashMap.put(i0Var, uRLSpan);
        }
        return (URLSpan) uRLSpan;
    }
}
