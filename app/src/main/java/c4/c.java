package c4;

import androidx.compose.runtime.j3;
import androidx.compose.runtime.s1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f16417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s1 f16418b;

    public /* synthetic */ c(int i10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, function1);
    }

    @Override // c4.b
    /* JADX INFO: renamed from: getInputMode-aOaMEAU */
    public int mo3851getInputModeaOaMEAU() {
        return ((a) this.f16418b.getValue()).m3848unboximpl();
    }

    @Override // c4.b
    /* JADX INFO: renamed from: requestInputMode-iuPiT84 */
    public boolean mo3852requestInputModeiuPiT84(int i10) {
        return ((Boolean) this.f16417a.invoke(a.m3842boximpl(i10))).booleanValue();
    }

    /* JADX INFO: renamed from: setInputMode-iuPiT84, reason: not valid java name */
    public void m3853setInputModeiuPiT84(int i10) {
        this.f16418b.setValue(a.m3842boximpl(i10));
    }

    public c(int i10, Function1 function1) {
        this.f16417a = function1;
        this.f16418b = j3.mutableStateOf$default(a.m3842boximpl(i10), null, 2, null);
    }
}
