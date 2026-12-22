package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t5.e f14222a = new t5.e();

    @NotNull
    public static final CoroutineScope getViewModelScope(@NotNull m1 m1Var) {
        t5.a aVarCreateViewModelScope;
        Intrinsics.checkNotNullParameter(m1Var, "<this>");
        synchronized (f14222a) {
            aVarCreateViewModelScope = (t5.a) m1Var.getCloseable(t5.b.VIEW_MODEL_SCOPE_KEY);
            if (aVarCreateViewModelScope == null) {
                aVarCreateViewModelScope = t5.b.createViewModelScope();
                m1Var.addCloseable(t5.b.VIEW_MODEL_SCOPE_KEY, aVarCreateViewModelScope);
            }
        }
        return aVarCreateViewModelScope;
    }
}
