package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface q1 extends d1, s1 {
    /* synthetic */ Object component1();

    @NotNull
    /* synthetic */ Function1 component2();

    @Override // androidx.compose.runtime.d1
    long getLongValue();

    @Override // androidx.compose.runtime.d1, androidx.compose.runtime.r3
    @NotNull
    Long getValue();

    @Override // androidx.compose.runtime.d1, androidx.compose.runtime.r3
    /* bridge */ /* synthetic */ Object getValue();

    void setLongValue(long j10);

    void setValue(long j10);

    /* bridge */ /* synthetic */ void setValue(Object obj);
}
