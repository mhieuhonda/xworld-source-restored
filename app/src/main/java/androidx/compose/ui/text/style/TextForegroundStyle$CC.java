package androidx.compose.ui.text.style;

import androidx.compose.ui.text.style.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.compose.ui.text.style.TextForegroundStyle$-CC, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class TextForegroundStyle$CC {
    public static m a(final m mVar, m mVar2) {
        boolean z10 = mVar2 instanceof c;
        return (z10 && (mVar instanceof c)) ? new c(((c) mVar2).getValue(), l.a(mVar2.getAlpha(), new Function0<Float>() { // from class: androidx.compose.ui.text.style.TextForegroundStyle$merge$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                return Float.valueOf(mVar.getAlpha());
            }
        })) : (!z10 || (mVar instanceof c)) ? (z10 || !(mVar instanceof c)) ? mVar2.takeOrElse(new Function0<m>() { // from class: androidx.compose.ui.text.style.TextForegroundStyle$merge$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final m invoke() {
                return mVar;
            }
        }) : mVar : mVar2;
    }

    public static m b(m mVar, Function0 function0) {
        return !Intrinsics.areEqual(mVar, m.b.INSTANCE) ? mVar : (m) function0.invoke();
    }
}
