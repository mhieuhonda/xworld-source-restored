package androidx.compose.foundation.text.selection;

import androidx.compose.ui.graphics.p4;
import androidx.compose.ui.graphics.t1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @NotNull
    public static final d INSTANCE = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static p4 f6350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static t1 f6351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a4.a f6352c;

    public final t1 getCanvas() {
        return f6351b;
    }

    public final a4.a getCanvasDrawScope() {
        return f6352c;
    }

    public final p4 getImageBitmap() {
        return f6350a;
    }

    public final void setCanvas(t1 t1Var) {
        f6351b = t1Var;
    }

    public final void setCanvasDrawScope(a4.a aVar) {
        f6352c = aVar;
    }

    public final void setImageBitmap(p4 p4Var) {
        f6350a = p4Var;
    }
}
