package androidx.compose.ui.platform;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a6 implements z5 {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.runtime.s1 f9948b = androidx.compose.runtime.j3.mutableStateOf$default(androidx.compose.ui.input.pointer.l0.m2860boximpl(androidx.compose.ui.input.pointer.t.EmptyPointerKeyboardModifiers()), null, 2, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f9949a = androidx.compose.runtime.j3.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final androidx.compose.runtime.s1 getGlobalKeyboardModifiers$ui_release() {
            return a6.f9948b;
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: getKeyboardModifiers-k7X9c1A$annotations, reason: not valid java name */
    public static /* synthetic */ void m3190getKeyboardModifiersk7X9c1A$annotations() {
    }

    @Override // androidx.compose.ui.platform.z5
    /* JADX INFO: renamed from: getKeyboardModifiers-k7X9c1A, reason: not valid java name */
    public int mo3191getKeyboardModifiersk7X9c1A() {
        return ((androidx.compose.ui.input.pointer.l0) f9948b.getValue()).m2866unboximpl();
    }

    @Override // androidx.compose.ui.platform.z5
    public boolean isWindowFocused() {
        return ((Boolean) this.f9949a.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: setKeyboardModifiers-5xRPYO0, reason: not valid java name */
    public void m3192setKeyboardModifiers5xRPYO0(int i10) {
        f9948b.setValue(androidx.compose.ui.input.pointer.l0.m2860boximpl(i10));
    }

    public void setWindowFocused(boolean z10) {
        this.f9949a.setValue(Boolean.valueOf(z10));
    }
}
