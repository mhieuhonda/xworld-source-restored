package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface s1 extends r3 {
    Object component1();

    @NotNull
    Function1<Object, Unit> component2();

    @Override // androidx.compose.runtime.r3
    Object getValue();

    void setValue(Object obj);
}
