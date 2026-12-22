package t5;

import androidx.lifecycle.m1;
import androidx.lifecycle.q1;
import androidx.lifecycle.r1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements q1.c {

    @NotNull
    public static final c INSTANCE = new c();

    @Override // androidx.lifecycle.q1.c
    @NotNull
    public /* bridge */ /* synthetic */ m1 create(@NotNull Class cls) {
        return r1.a(this, cls);
    }

    @Override // androidx.lifecycle.q1.c
    @NotNull
    public /* bridge */ /* synthetic */ m1 create(@NotNull Class cls, @NotNull s5.a aVar) {
        return r1.b(this, cls, aVar);
    }

    @Override // androidx.lifecycle.q1.c
    @NotNull
    public <T extends m1> T create(@NotNull kotlin.reflect.d modelClass, @NotNull s5.a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return (T) d.INSTANCE.createViewModel(tb.a.getJavaClass(modelClass));
    }
}
