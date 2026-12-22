package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z1 implements x1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f10101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y1 f10102b;

    public z1(@NotNull Function1<? super y1, Unit> function1) {
        this.f10101a = function1;
    }

    public final y1 a() {
        y1 y1Var = this.f10102b;
        if (y1Var == null) {
            y1Var = new y1();
            this.f10101a.invoke(y1Var);
        }
        this.f10102b = y1Var;
        return y1Var;
    }

    @Override // androidx.compose.ui.platform.x1
    @NotNull
    public Sequence<h5> getInspectableElements() {
        return a().getProperties();
    }

    @Override // androidx.compose.ui.platform.x1
    public String getNameFallback() {
        return a().getName();
    }

    @Override // androidx.compose.ui.platform.x1
    public Object getValueOverride() {
        return a().getValue();
    }
}
