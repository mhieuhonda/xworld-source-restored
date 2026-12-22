package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface o1 extends w0, s1 {
    /* synthetic */ Object component1();

    @NotNull
    /* synthetic */ Function1 component2();

    @Override // androidx.compose.runtime.w0
    int getIntValue();

    @Override // androidx.compose.runtime.w0, androidx.compose.runtime.r3
    @NotNull
    Integer getValue();

    @Override // androidx.compose.runtime.w0, androidx.compose.runtime.r3
    /* bridge */ /* synthetic */ Object getValue();

    void setIntValue(int i10);

    void setValue(int i10);

    /* bridge */ /* synthetic */ void setValue(Object obj);
}
