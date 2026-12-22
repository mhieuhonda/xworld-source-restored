package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface m1 extends p0, s1 {
    /* synthetic */ Object component1();

    @NotNull
    /* synthetic */ Function1 component2();

    @Override // androidx.compose.runtime.p0
    float getFloatValue();

    @Override // androidx.compose.runtime.p0, androidx.compose.runtime.r3
    @NotNull
    Float getValue();

    @Override // androidx.compose.runtime.p0, androidx.compose.runtime.r3
    /* bridge */ /* synthetic */ Object getValue();

    void setFloatValue(float f10);

    void setValue(float f10);

    /* bridge */ /* synthetic */ void setValue(Object obj);
}
