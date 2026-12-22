package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.g3;
import androidx.compose.runtime.s1;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1 f5614a;

    public /* synthetic */ d0(s1 s1Var) {
        this.f5614a = s1Var;
    }

    /* JADX INFO: renamed from: attachToScope-impl, reason: not valid java name */
    public static final void m724attachToScopeimpl(s1 s1Var) {
        s1Var.getValue();
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ d0 m725boximpl(s1 s1Var) {
        return new d0(s1Var);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static s1 m726constructorimpl(@NotNull s1 s1Var) {
        return s1Var;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ s1 m727constructorimpl$default(s1 s1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            s1Var = g3.mutableStateOf(Unit.INSTANCE, g3.neverEqualPolicy());
        }
        return m726constructorimpl(s1Var);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m728equalsimpl(s1 s1Var, Object obj) {
        return (obj instanceof d0) && Intrinsics.areEqual(s1Var, ((d0) obj).m733unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m729equalsimpl0(s1 s1Var, s1 s1Var2) {
        return Intrinsics.areEqual(s1Var, s1Var2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m730hashCodeimpl(s1 s1Var) {
        return s1Var.hashCode();
    }

    /* JADX INFO: renamed from: invalidateScope-impl, reason: not valid java name */
    public static final void m731invalidateScopeimpl(s1 s1Var) {
        s1Var.setValue(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m732toStringimpl(s1 s1Var) {
        return "ObservableScopeInvalidator(state=" + s1Var + ')';
    }

    public boolean equals(Object obj) {
        return m728equalsimpl(this.f5614a, obj);
    }

    public int hashCode() {
        return m730hashCodeimpl(this.f5614a);
    }

    public String toString() {
        return m732toStringimpl(this.f5614a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ s1 m733unboximpl() {
        return this.f5614a;
    }
}
