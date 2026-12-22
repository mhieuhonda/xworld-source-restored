package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface k1 extends l0, s1 {
    /* synthetic */ Object component1();

    @NotNull
    /* synthetic */ Function1 component2();

    @Override // androidx.compose.runtime.l0
    double getDoubleValue();

    @Override // androidx.compose.runtime.l0, androidx.compose.runtime.r3
    @NotNull
    Double getValue();

    @Override // androidx.compose.runtime.l0, androidx.compose.runtime.r3
    /* bridge */ /* synthetic */ Object getValue();

    void setDoubleValue(double d10);

    void setValue(double d10);

    /* bridge */ /* synthetic */ void setValue(Object obj);
}
