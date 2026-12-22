package androidx.compose.foundation.text2.input;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f6433a;

    public h(@NotNull Function2<? super CharSequence, ? super CharSequence, ? extends CharSequence> function2) {
        this.f6433a = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ h copy$default(h hVar, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function2 = hVar.f6433a;
        }
        return hVar.copy(function2);
    }

    @NotNull
    public final Function2<CharSequence, CharSequence, CharSequence> component1() {
        return this.f6433a;
    }

    @NotNull
    public final h copy(@NotNull Function2<? super CharSequence, ? super CharSequence, ? extends CharSequence> function2) {
        return new h(function2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.areEqual(this.f6433a, ((h) obj).f6433a);
    }

    @Override // androidx.compose.foundation.text2.input.g
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.k getKeyboardOptions() {
        return f.a(this);
    }

    @NotNull
    public final Function2<CharSequence, CharSequence, CharSequence> getTransformation() {
        return this.f6433a;
    }

    public int hashCode() {
        return this.f6433a.hashCode();
    }

    @NotNull
    public String toString() {
        return "InputTransformation.byValue(transformation=" + this.f6433a + ')';
    }

    @Override // androidx.compose.foundation.text2.input.g
    public void transformInput(@NotNull n nVar, @NotNull l lVar) {
        n nVarM1096toTextFieldCharSequenceOEnZFl4$foundation_release$default = l.m1096toTextFieldCharSequenceOEnZFl4$foundation_release$default(lVar, null, 1, null);
        CharSequence charSequence = (CharSequence) this.f6433a.invoke(nVar, nVarM1096toTextFieldCharSequenceOEnZFl4$foundation_release$default);
        if (charSequence == nVarM1096toTextFieldCharSequenceOEnZFl4$foundation_release$default) {
            return;
        }
        if (charSequence == nVar) {
            lVar.revertAllChanges();
        } else {
            lVar.setTextIfChanged$foundation_release(charSequence);
        }
    }
}
