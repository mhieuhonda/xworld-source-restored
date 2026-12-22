package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.runtime.r3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r3 f10645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f10646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10647c;

    public s(@NotNull r3 r3Var, s sVar) {
        this.f10645a = r3Var;
        this.f10646b = sVar;
        this.f10647c = r3Var.getValue();
    }

    @NotNull
    public final Object getInitial() {
        return this.f10647c;
    }

    @NotNull
    public final Typeface getTypeface() {
        Object obj = this.f10647c;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj;
    }

    public final boolean isStaleResolvedFont() {
        if (this.f10645a.getValue() != this.f10647c) {
            return true;
        }
        s sVar = this.f10646b;
        return sVar != null && sVar.isStaleResolvedFont();
    }

    public /* synthetic */ s(r3 r3Var, s sVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(r3Var, (i10 & 2) != 0 ? null : sVar);
    }
}
