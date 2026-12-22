package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends e2 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f3 f8108b;

    public m0(@NotNull f3 f3Var, @NotNull Function0<Object> function0) {
        super(function0);
        this.f8108b = f3Var;
    }

    @Override // androidx.compose.runtime.e2
    @NotNull
    public f2 defaultProvidedValue$runtime_release(Object obj) {
        return new f2(this, obj, obj == null, this.f8108b, null, null, true);
    }
}
