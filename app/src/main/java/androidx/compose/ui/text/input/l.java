package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements o {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.text.input.o
    public void applyTo(@NotNull q qVar) {
        qVar.replace$ui_text_release(0, qVar.getLength$ui_text_release(), "");
    }

    public boolean equals(Object obj) {
        return obj instanceof l;
    }

    public int hashCode() {
        return Reflection.getOrCreateKotlinClass(l.class).hashCode();
    }

    @NotNull
    public String toString() {
        return "DeleteAllCommand()";
    }
}
