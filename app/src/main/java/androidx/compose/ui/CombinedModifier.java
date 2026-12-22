package androidx.compose.ui;

import androidx.compose.ui.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class CombinedModifier implements m {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f8409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f8410b;

    public CombinedModifier(@NotNull m mVar, @NotNull m mVar2) {
        this.f8409a = mVar;
        this.f8410b = mVar2;
    }

    @Override // androidx.compose.ui.m
    public boolean all(@NotNull Function1<? super m.b, Boolean> function1) {
        return this.f8409a.all(function1) && this.f8410b.all(function1);
    }

    @Override // androidx.compose.ui.m
    public boolean any(@NotNull Function1<? super m.b, Boolean> function1) {
        return this.f8409a.any(function1) || this.f8410b.any(function1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CombinedModifier)) {
            return false;
        }
        CombinedModifier combinedModifier = (CombinedModifier) obj;
        return Intrinsics.areEqual(this.f8409a, combinedModifier.f8409a) && Intrinsics.areEqual(this.f8410b, combinedModifier.f8410b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.m
    public <R> R foldIn(R r10, @NotNull Function2<? super R, ? super m.b, ? extends R> function2) {
        return (R) this.f8410b.foldIn(this.f8409a.foldIn(r10, function2), function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.m
    public <R> R foldOut(R r10, @NotNull Function2<? super m.b, ? super R, ? extends R> function2) {
        return (R) this.f8409a.foldOut(this.f8410b.foldOut(r10, function2), function2);
    }

    @NotNull
    public final m getInner$ui_release() {
        return this.f8410b;
    }

    @NotNull
    public final m getOuter$ui_release() {
        return this.f8409a;
    }

    public int hashCode() {
        return this.f8409a.hashCode() + (this.f8410b.hashCode() * 31);
    }

    @Override // androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ m then(@NotNull m mVar) {
        return l.a(this, mVar);
    }

    @NotNull
    public String toString() {
        return kotlinx.serialization.json.internal.b.BEGIN_LIST + ((String) foldIn("", new Function2<String, m.b, String>() { // from class: androidx.compose.ui.CombinedModifier.toString.1
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final String invoke(@NotNull String str, @NotNull m.b bVar) {
                if (str.length() == 0) {
                    return bVar.toString();
                }
                return str + ", " + bVar;
            }
        })) + kotlinx.serialization.json.internal.b.END_LIST;
    }
}
