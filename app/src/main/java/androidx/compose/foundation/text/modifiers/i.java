package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.layout.s;
import androidx.compose.ui.text.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f6240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f6241b;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f6239c = new i(null, null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final i getEmpty() {
            return i.f6239c;
        }

        public a() {
        }
    }

    public i(s sVar, b0 b0Var) {
        this.f6240a = sVar;
        this.f6241b = b0Var;
    }

    public static /* synthetic */ i copy$default(i iVar, s sVar, b0 b0Var, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i10 & 1) != 0) {
            sVar = iVar.f6240a;
        }
        if ((i10 & 2) != 0) {
            b0Var = iVar.f6241b;
        }
        return iVar.copy(sVar, b0Var);
    }

    @NotNull
    public final i copy(s sVar, b0 b0Var) {
        return new i(sVar, b0Var);
    }

    public final s getLayoutCoordinates() {
        return this.f6240a;
    }

    public c5 getPathForRange(int i10, int i11) {
        b0 b0Var = this.f6241b;
        if (b0Var != null) {
            return b0Var.getPathForRange(i10, i11);
        }
        return null;
    }

    public boolean getShouldClip() {
        b0 b0Var = this.f6241b;
        return (b0Var == null || androidx.compose.ui.text.style.s.m3754equalsimpl0(b0Var.getLayoutInput().m3300getOverflowgIe3tQ8(), androidx.compose.ui.text.style.s.Companion.m3763getVisiblegIe3tQ8()) || !b0Var.getHasVisualOverflow()) ? false : true;
    }

    public final b0 getTextLayoutResult() {
        return this.f6241b;
    }
}
